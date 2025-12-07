package com.example.android.notepad;

import android.app.ListActivity;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.SearchView;
import android.widget.TextView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TodoList extends ListActivity {

    private static final String[] PROJECTION = {
            NotePad.Todo.Todos._ID,
            NotePad.Todo.Todos.COLUMN_NAME_CONTENT,
            NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE,
            NotePad.Todo.Todos.COLUMN_NAME_COMPLETED
    };

    private String[] dataColumns = {
            NotePad.Todo.Todos.COLUMN_NAME_CONTENT,
            NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE,
            NotePad.Todo.Todos.COLUMN_NAME_COMPLETED
    };
    private int[] viewIDs = {
            android.R.id.text1,
            R.id.itemdate
    };

    private SearchView searchView;
    private Button btn_notes;
    private Button btn_todo;
    private ImageButton btn_add;
    private ListView list;

    private String currentFilter = null; // 当前过滤条件：null=全部，completed=1=已完成，completed=0=未完成

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.todolist_layout);
        setTitle("Todos");
        loadTodoData();
        initView();
        setupSearch();
        getListView().setOnCreateContextMenuListener(this);
    }

    private void loadTodoData() {
        currentFilter = null;
        loadFilteredTodoData();
    }

    /**
     * 判断待办是否过期
     */
    private boolean isOverdue(String dueDateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
            Date dueDate = sdf.parse(dueDateStr);
            Date currentDate = new Date();
            Date now = sdf.parse(sdf.format(currentDate));
            return dueDate.before(now);
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void initView() {
        btn_notes = findViewById(R.id.btn_notes);
        btn_todo = findViewById(R.id.btn_todo);
        btn_add = findViewById(R.id.btn_add);
        list = findViewById(android.R.id.list);

        btn_notes.setOnClickListener(v -> {
            Intent intent = new Intent(this, NotesList.class);
            startActivity(intent);
            finish();
        });

        btn_todo.setOnClickListener(v -> {
            // 当前页面是待办列表，无需操作
        });

        btn_add.setOnClickListener(v -> {
            Intent intent = new Intent(this, TodoEditor.class);
            intent.setAction(Intent.ACTION_INSERT);
            intent.setData(NotePad.Todo.Todos.CONTENT_URI);
            startActivity(intent);
        });
    }

    /**
     * 配置搜索功能（叠加过滤条件）
     */
    private void setupSearch() {
        searchView = findViewById(R.id.search_view);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String newText) {
                Cursor cursor = queryTodosByContent(newText);
                updateAdapter(cursor);
                return true;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {
                Cursor cursor = queryTodosByContent(query);
                updateAdapter(cursor);
                return true;
            }
        });
    }

    /**
     * 查询待办（叠加搜索关键词+过滤条件）
     */
    private Cursor queryTodosByContent(String keyword) {
        String selection = currentFilter; // 基础过滤条件（全部/已完成/未完成）
        String[] selectionArgs = null;

        // 叠加搜索条件
        if (keyword != null && !keyword.trim().isEmpty()) {
            String searchCondition = NotePad.Todo.Todos.COLUMN_NAME_CONTENT + " LIKE ?";
            selectionArgs = new String[]{"%" + keyword.trim() + "%"};
            // 如果已有过滤条件，拼接AND
            if (selection != null) {
                selection = selection + " AND " + searchCondition;
            } else {
                selection = searchCondition;
            }
        }

        // 替换过时的managedQuery，使用ContentResolver查询
        return getContentResolver().query(
                NotePad.Todo.Todos.CONTENT_URI,
                PROJECTION,
                selection,
                selectionArgs,
                NotePad.Todo.Todos.DEFAULT_SORT_ORDER
        );
    }

    /**
     * 更新列表适配器（修复布局和CheckBox查找问题）
     */
    private void updateAdapter(Cursor cursor) {
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.todo_item, // 修正：使用列表项布局而非页面布局
                cursor,
                dataColumns,
                viewIDs
        ) {
            @Override
            public void bindView(View view, Context context, Cursor cursor) {
                super.bindView(view, context, cursor);

                TextView dateText = view.findViewById(R.id.itemdate);
                // 修正：通过view查找当前列表项的CheckBox，避免全局查找空指针
                CheckBox checkBox = view.findViewById(R.id.todo_checkbox);

                int completed = cursor.getInt(cursor.getColumnIndexOrThrow(NotePad.Todo.Todos.COLUMN_NAME_COMPLETED));
                checkBox.setChecked(completed == 1);

                long todoId = cursor.getLong(cursor.getColumnIndexOrThrow(NotePad.Todo.Todos._ID));
                checkBox.setOnClickListener(v -> {
                    int newStatus = checkBox.isChecked() ? 1 : 0;
                    updateTodoStatus(todoId, newStatus);
                });

                String dueDateStr = cursor.getString(cursor.getColumnIndexOrThrow(NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE));
                if (dueDateStr != null && !dueDateStr.isEmpty()) {
                    if (isOverdue(dueDateStr) && completed == 0) {
                        dateText.setText("已过期");
                        dateText.setTextColor(Color.RED);
                    } else if (isOverdue(dueDateStr) && completed == 1) {
                        dateText.setText("已过期");
                        dateText.setTextColor(Color.GRAY);
                    } else {
                        dateText.setText(dueDateStr);
                        dateText.setTextColor(Color.GRAY);
                    }
                } else {
                    dateText.setText("");
                    dateText.setTextColor(Color.GRAY);
                }
            }
        };
        setListAdapter(adapter);
    }

    /**
     * 更新待办完成状态
     */
    private void updateTodoStatus(long todoId, int completed) {
        Uri uri = ContentUris.withAppendedId(NotePad.Todo.Todos.CONTENT_URI, todoId);
        ContentValues values = new ContentValues();
        values.put(NotePad.Todo.Todos.COLUMN_NAME_COMPLETED, completed);
        getContentResolver().update(uri, values, null, null);
        loadFilteredTodoData(); // 保持当前过滤状态刷新列表
    }

    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        Uri uri = ContentUris.withAppendedId(NotePad.Todo.Todos.CONTENT_URI, id);
        Intent intent = new Intent(this, TodoEditor.class);
        intent.setAction(Intent.ACTION_EDIT);
        intent.setData(uri);
        startActivity(intent);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.list_context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Uri uri = Uri.withAppendedPath(NotePad.Todo.Todos.CONTENT_URI, String.valueOf(info.id));
        int id = item.getItemId();

        if (id == R.id.context_open) {
            startActivity(new Intent(Intent.ACTION_EDIT, uri));
            return true;
        } else if (id == R.id.context_delete) {
            getContentResolver().delete(uri, null, null);
            loadTodoData();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTodoData();
    }

    /**
     * 创建选项菜单（包含动态筛选菜单）
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.todo_list_options, menu);
        addDynamicTypeMenu(menu); // 添加动态筛选菜单
        return true;
    }

    /**
     * 完善动态筛选菜单：互斥勾选+正确的勾选状态
     */
    private void addDynamicTypeMenu(Menu menu) {
        // 1. 清除同组旧菜单，避免重复添加
        menu.removeGroup(R.id.todo_group);

        // 2. 设置菜单组为互斥勾选（同一组只能选一个）
        menu.setGroupCheckable(R.id.todo_group, true, true);

        // 3. 定义过滤条件常量，方便匹配
        String completedFilter = NotePad.Todo.Todos.COLUMN_NAME_COMPLETED + " = 1";
        String uncompletedFilter = NotePad.Todo.Todos.COLUMN_NAME_COMPLETED + " = 0";

        // 4. 添加「全部」选项
        MenuItem allItem = menu.add(R.id.todo_group, R.id.all_todos, Menu.NONE, "全部");
        allItem.setCheckable(true);
        allItem.setChecked(currentFilter == null); // 全部=过滤条件为null

        // 5. 添加「已完成」选项
        MenuItem completedItem = menu.add(R.id.todo_group, R.id.completed_todos, Menu.NONE, "已完成");
        completedItem.setCheckable(true);
        completedItem.setChecked(completedFilter.equals(currentFilter)); // 匹配已完成条件

        // 6. 添加「未完成」选项
        MenuItem uncompletedItem = menu.add(R.id.todo_group, R.id.uncompleted_todos, Menu.NONE, "未完成");
        uncompletedItem.setCheckable(true);
        uncompletedItem.setChecked(uncompletedFilter.equals(currentFilter)); // 匹配未完成条件
    }

    /**
     * 处理菜单点击：修正ID匹配+即时刷新勾选状态
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        String completedFilter = NotePad.Todo.Todos.COLUMN_NAME_COMPLETED + " = 1";
        String uncompletedFilter = NotePad.Todo.Todos.COLUMN_NAME_COMPLETED + " = 0";
        if (itemId == R.id.all_todos) {
            // 全部待办
            currentFilter = null;
            loadFilteredTodoData();
            invalidateOptionsMenu(); // 即时刷新菜单勾选状态
            return true;
        } else if (itemId == R.id.completed_todos) {
            // 已完成待办
            currentFilter = completedFilter;
            loadFilteredTodoData();
            invalidateOptionsMenu(); // 即时刷新菜单勾选状态
            return true;
        } else if (itemId == R.id.uncompleted_todos) {
            // 未完成待办
            currentFilter = uncompletedFilter;
            loadFilteredTodoData();
            invalidateOptionsMenu(); // 即时刷新菜单勾选状态
            return true;
        } else {
            // 其他菜单项，交给父类处理
            return super.onOptionsItemSelected(item);
        }
    }

    /**
     * 加载过滤后的待办数据
     */
    private void loadFilteredTodoData() {
        // 替换过时的managedQuery
        Cursor cursor = getContentResolver().query(
                NotePad.Todo.Todos.CONTENT_URI,
                PROJECTION,
                currentFilter,
                null,
                NotePad.Todo.Todos.DEFAULT_SORT_ORDER
        );
        updateAdapter(cursor); // 复用适配器逻辑，保证样式一致
    }
}
package com.example.android.notepad;

import static android.content.ContentValues.TAG;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class TodoEditor extends Activity {
    private static final String[] PROJECTION = {
            NotePad.Todo.Todos._ID,
            NotePad.Todo.Todos.COLUMN_NAME_CONTENT,
            NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE,
            NotePad.Todo.Todos.COLUMN_NAME_COMPLETED
    };

    private static final int COLUMN_INDEX_CONTENT = 1;
    private static final int COLUMN_INDEX_DUE_DATE = 2;
    private static final int COLUMN_INDEX_ID = 0;

    private Uri mUri;
    private Cursor mCursor;
    private EditText mContentEditText;
    private TextView mDateTextView;
    private Calendar mCalendar;
    private int mState;
    private static final int STATE_EDIT = 0;
    private static final int STATE_INSERT = 1;

    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
    private long todoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.todo_editor);

        mContentEditText = findViewById(R.id.et_todo_content);
        mDateTextView = findViewById(R.id.tv_selected_date);
        Button selectDateButton = findViewById(R.id.btn_select_date);
        ImageButton backButton = findViewById(R.id.btn_back);
        ImageButton saveButton = findViewById(R.id.btn_save);

        mCalendar = Calendar.getInstance();
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));

        final DatePickerDialog.OnDateSetListener dateSetListener = (view, year, month, dayOfMonth) -> {
            mCalendar.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            mCalendar.set(Calendar.YEAR, year);
            mCalendar.set(Calendar.MONTH, month);
            mCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            new TimePickerDialog(
                    TodoEditor.this,
                    (timeView, hourOfDay, minute) -> {
                        // 设置选择的小时和分钟
                        mCalendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                        mCalendar.set(Calendar.MINUTE, minute);
                        // 更新显示
                        updateDateDisplay();
                    },
                    // 初始显示当前时间的小时和分钟
                    mCalendar.get(Calendar.HOUR_OF_DAY),
                    mCalendar.get(Calendar.MINUTE),
                    true // 24小时制
            ).show();
            updateDateDisplay();
        };

        selectDateButton.setOnClickListener(v -> new DatePickerDialog(
                TodoEditor.this, dateSetListener,
                mCalendar.get(Calendar.YEAR),
                mCalendar.get(Calendar.MONTH),
                mCalendar.get(Calendar.DAY_OF_MONTH)
        ).show());

        handleIntent();

        backButton.setOnClickListener(v -> finish());
        saveButton.setOnClickListener(v -> {
            try {
                saveTodo();
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void handleIntent() {
        Intent intent = getIntent();
        String action = intent.getAction();

        if (Intent.ACTION_EDIT.equals(action)) {
            mState = STATE_EDIT;
            mUri = intent.getData();
            loadTodoData();
        } else if (Intent.ACTION_INSERT.equals(action)) {
            mState = STATE_INSERT;
        } else {
            finish();
        }
    }

    private void loadTodoData() {
        mCursor = managedQuery(mUri, PROJECTION, null, null, null);
        if (mCursor != null && mCursor.moveToFirst()) {
            todoId = mCursor.getLong(COLUMN_INDEX_ID);
            mContentEditText.setText(mCursor.getString(COLUMN_INDEX_CONTENT));

            // 获取日期字符串
            String dueDateStr = mCursor.getString(COLUMN_INDEX_DUE_DATE);
            if (dueDateStr != null && !dueDateStr.isEmpty()) {
                try {
                    // 将字符串日期解析为Date对象
                    Date dueDate = dateFormat.parse(dueDateStr);
                    if (dueDate != null) {
                        // 设置Calendar的时间
                        mCalendar.setTime(dueDate);
                        updateDateDisplay();
                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                    // 如果解析失败，使用当前时间
                    mCalendar.setTime(new Date());
                    updateDateDisplay();
                }
            }
        }
    }

    private void updateDateDisplay() {
        mDateTextView.setText(dateFormat.format(mCalendar.getTime()));
    }

    private void saveTodo() throws ParseException {
        String content = mContentEditText.getText().toString().trim();
        if (content.isEmpty()) {
            Toast.makeText(this, "请输入待办内容", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        values.put(NotePad.Todo.Todos.COLUMN_NAME_CONTENT, content);

        long timeInMillis = mCalendar.getTimeInMillis();
        String due_date = dateFormat.format(timeInMillis);

        Date currentDate = new Date();
        String format = dateFormat.format(currentDate);
        Date now = dateFormat.parse(format);
        Date dueDate = dateFormat.parse(due_date);
        if (dueDate.before(now)){
            Toast.makeText(this, "时间已过期", Toast.LENGTH_SHORT).show();
            return;
        }
        values.put(NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE, due_date);

        // 使用当前时间作为创建时间
        long currentTime = System.currentTimeMillis();
        String create_date = dateFormat.format(currentTime);
        values.put(NotePad.Todo.Todos.COLUMN_NAME_CREATE_DATE, create_date);
        values.put(NotePad.Todo.Todos.COLUMN_NAME_COMPLETED, 0);

        Uri insertedUri = null;
        if (mState == STATE_EDIT) {
            getContentResolver().update(mUri, values, null, null);
            insertedUri = mUri;
        } else if (mState == STATE_INSERT) {
            // 只有在这里才插入记录
            insertedUri = getContentResolver().insert(
                    NotePad.Todo.Todos.CONTENT_URI,
                    values
            );
            if (insertedUri != null) {
                setResult(RESULT_OK, new Intent().setData(insertedUri));
                // 获取新插入的待办事项ID
            }
        }

        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mCursor != null) {
            mCursor.close();
        }
    }
}
# NotePad-Android应用的介绍文档

## 一.应用的介绍
### 1. 笔记创建与编辑
   新建笔记：主界面点击红色按钮，进入编辑界面
   编辑标题：点击顶部栏编辑标题，支持粗体显示
   编辑内容：点击底部文本框编辑笔记内容，支持多行输入
   保存与删除：界面提供保存 (蓝色) 和删除 (红色) 按钮，支持一键操作
### 2. 笔记列表管理
   主界面以列表形式展示所有笔记，按修改时间倒序排列
   每条笔记显示标题和时间戳，支持点击进入详情编辑
   背景采用白色卡片设计，增加视觉层次感 
### 3. 时间戳显示功能
   创建时间记录：新笔记自动保存创建时间，格式为 "yyyy-MM-dd HH:mm:ss"
   修改时间更新：每次编辑后自动更新时间戳，反映最新修改时间
   列表中每条笔记下方显示时间，便于区分版本和查找最新内容
### 4. 笔记查询功能
   主界面顶部设有搜索框，支持按标题模糊查询
   搜索框为空时显示全部笔记，输入关键词后实时过滤匹配项
   支持中文、英文等多种语言关键词搜索，提高查找效率
   三、UI 美化功能
   卡片式设计：笔记列表项采用圆角矩形卡片 (12dp 圆角)，带 1dp 灰色边框
   搜索框美化：采用白色背景，8dp 圆角，3dp 灰色边框，提升视觉效果
   色彩优化：
   主背景：浅灰色 (#F9F9F9)
   文本：黑色 (#000000) 和深灰色 (#757575)
   强调色：蓝色 (#2196F3) 和红色 (#F44336)
   时间戳：中灰色 (#9E9E9E)
### 5. 笔记分类系统
   分类管理：支持创建、编辑和删除分类，预设 "默认笔记本"
   动态菜单：编辑界面右上角菜单显示 "全部 / 默认 / 其他分类 / 新增分类"
   筛选功能：点击分类菜单可过滤显示对应类别的笔记，便于内容管理
   移动操作：长按笔记可弹出菜单，支持将笔记移动到其他分类
### 6.待办事项功能
   独立待办界面：主界面可切换至代办页面，支持待办事项管理
   待办创建：支持设置内容、截止日期和提醒
   状态管理：
   勾选框标记 "已完成 / 未完成" 状态
   过期未完成事项显示为红色，已完成显示为灰色
   筛选功能：顶部菜单支持 "全部 / 已完成 / 未完成" 三种状态过滤


## 二.应用的功能详情

### 1.新建笔记和编辑笔记

(1)在主界面点击红色矩形所示按钮，新建笔记并进入编辑界面



![基础应用功能1.1.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.1.png)



(2)进入笔记编辑界面后，可进行笔记编辑


![基础应用功能1.2.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.2.png)



### 2.编辑标题


(1)在笔记编辑界面中点击顶部栏可编辑标题


![基础应用功能1.4.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.4.png)



(2)在笔记编辑界面中点击底部文本框可编辑内容


![基础应用功能1.5.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.5.png)



(3)在笔记编辑界面中点击保存可保存笔记



![基础应用功能1.6.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.6.png)



(4)在笔记编辑界面中点击删除可删除笔记


![img.png](运行结果截图/基础应用功能1.10.png)![基础应用功能1.3.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.3.png)


### 3.笔记列表
在进行笔记的新建和编辑后，在主界面中呈现笔记列表。在应用中背景颜色为白色，字体颜色为黑色,按修改时间顺序排序



![基础应用功能1.10.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.10.png)



## 三.拓展基本功能



### （一）.笔记条目增加时间戳显示



#### 1.功能要求

每个新建笔记都会保存新建时间并显示；在修改笔记后更新为修改时间

#### 2.实现思路和技术实现



(1)初始应用的笔记列表`item`只有一个标题，需要再添加一个`TextView`用来显示时间，布局使用 `LinearLayout`

```
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:padding="16dp"
    android:background="@drawable/note_item_bg"
    android:elevation="2dp"
    android:layout_marginHorizontal="4dp">

    <TextView
        android:id="@android:id/text1"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textAppearance="?android:attr/textAppearanceMedium"
        android:textColor="@color/black"
        android:singleLine="true"
        android:ellipsize="end"
        android:textStyle="bold"

        android:layout_marginBottom="8dp"/>
//新增时间戳文本展示
    <TextView
        android:id="@+id/itemdate"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="@color/gray_500"
        android:singleLine="true"/>

</LinearLayout>
```



(2)`PROJECTION`变量用来定义Java文件定义的`Activity`的数据，所以在`PROJECTION`中加入修改时间作为显示在笔记列表的时间

```
private static final String[] PROJECTION = new String[] {
        NotePad.Notes._ID, // 0
        NotePad.Notes.COLUMN_NAME_TITLE, // 1
        NotePad.Notes.COLUMN_NAME_MODIFICATION_DATE
};
```



(3)笔记条目数据通过`SimpleCursorAdapter`装填，其中用到的`dataColumns`，`viewIDs`变量需要添加修改时间

```
  private String[] dataColumns = { NotePad.Notes.COLUMN_NAME_TITLE,NotePad.Notes.COLUMN_NAME_MODIFICATION_DATE } ;
  private int[] viewIDs = { android.R.id.text1,R.id.itemdate };
```



(4)对显示的时间戳（`now`变量）进行转换，在NoteEdit.java中点击保存或更新时采用SimpleDateFormat来确保保存的时间戳格式正确

-`NotePadProvider`中的`insert`方法

```
  private final void updateNote(String text, String title) {
		.....
        // Sets up a map to contain values to be updated in the provider.
        ContentValues values = new ContentValues();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        Date date = new Date(System.currentTimeMillis());
        values.put(NotePad.Notes.COLUMN_NAME_MODIFICATION_DATE, dateFormat.format(date));
        .....
        }
        
  private void saveNote() {
      	....
 		// 创建内容值对象存储数据
        ContentValues values = new ContentValues();
        values.put(NotePad.Notes.COLUMN_NAME_TITLE, title);
        values.put(NotePad.Notes.COLUMN_NAME_NOTE, text);

        // 设置修改时间为当前时间
        long currentTime = System.currentTimeMillis();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        String format = dateFormat.format(currentTime);
        values.put(NotePad.Notes.COLUMN_NAME_MODIFICATION_DATE, format);
        .....
  }

```



#### 3.实现效果界面截图

(1)创建笔记时显示创建时间


![基础应用功能1.8.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.8.png)



(2)修改笔记后显示的时间更新为最新修改的时间


![基础应用功能1.11.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.11.png)


### （二）.笔记查询功能（按标题查询）

#### 1.功能要求

点击搜索框，弹出软键盘，进行文字的输入。当搜索框为空时显示所有笔记，每当搜索框有文字输入时都会触发监听方法进行搜索更新笔记列表

#### 2.实现思路和技术实现



(1)在应用主界面添加一个搜索样式。在`notelist_layout.xml`中添加一个id为search_view的`SearchView`

```
<SearchView
        android:id="@+id/search_view"
        android:showDividers="beginning"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:iconifiedByDefault="false"
        android:queryHint="搜索笔记..."
        android:layout_marginRight="15dp"
        android:layout_weight="1"
        android:background="@drawable/search_bg"
        app:layout_constraintVertical_bias="0" />
```



(2)在NotesList中监听search_view设置setOnQueryTextListener同时定义方法queryNotesByTitle用于查询相应数据

```
private void SearchLinstener(){
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String newText) {
                Cursor cursor = queryNotesByTitle(newText);
                SimpleCursorAdapter adapter
                        = new SimpleCursorAdapter(
                        getApplicationContext(),                             // The Context for the ListView
                        R.layout.notes_item,          // Points to the XML for a list item
                        cursor,                           // The cursor to get items from
                        dataColumns,
                        viewIDs
                );
                setListAdapter(adapter);
                return true;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {
                Cursor cursor = queryNotesByTitle(query);
                SimpleCursorAdapter adapter
                        = new SimpleCursorAdapter(
                        getApplicationContext(),                             // The Context for the ListView
                        R.layout.notes_item,          // Points to the XML for a list item
                        cursor,                           // The cursor to get items from
                        dataColumns,
                        viewIDs
                );
                setListAdapter(adapter);
                return true;
            }
        });
    }

  private Cursor queryNotesByTitle(String keyword) {
        String selection = null;
        String[] selectionArgs = null;

        if (keyword != null && !keyword.trim().isEmpty()) {

            selection = NotePad.Notes.SELECTION_TITLE_LIKE;
            selectionArgs = new String[]{"%" + keyword.trim() + "%"};
        }

        return getContentResolver().query(
                NotePad.Notes.CONTENT_URI,
                PROJECTION,
                selection,
                selectionArgs,
                NotePad.Notes.DEFAULT_SORT_ORDER
        );
    }
```



#### 3.实现效果界面截图

(1)编辑搜索框搜索内容


![基础应用功能1.7.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.7.png)



(2)输入搜索内容，显示符合条件的笔记


![基础应用功能1.12.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.12.png)


(3)回删搜素内容至空时，显示所有的笔记


![基础应用功能1.13.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.13.png)


## 四.拓展附加功能

### （一）.UI美化



#### 1.功能要求

美化笔记列表的样式以及搜索框的样式等主页面元素

#### 2.实现思路和技术实现

(1)美化笔记列表的样式，在note_item.xml中定义android:background="@drawable/note_item_bg"

```
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <!-- 保持白色背景 -->
    <solid android:color="@color/white"/>
    <!-- 增加圆角半径使边角更圆润 -->
    <corners android:radius="12dp"/>
    <!-- 添加细边框增强边缘感 -->
    <stroke
        android:width="1dp"
        android:color="@color/gray_100"/>
    <!-- 添加内边距避免内容紧贴边框 -->
    <padding
        android:left="2dp"
        android:top="1dp"
        android:right="2dp"
        android:bottom="3dp"/>
</shape>
```



(2)美化搜索框的样式，在note_list_layout.xml中的SearchView定义android:background="@drawable/search_bg"

```
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="@color/white"/>
    <corners android:radius="8dp"/>
    <stroke android:width="3dp" android:color="@color/gray_200"/>
</shape>
```



(3)美化主页面样式在note_list_layout.xml中的ConstraintLayout定义android:background="@color/gray_50",在@color中定义多个颜色，以便颜色复用

```
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="gray_50">#F9F9F9</color>
    <color name="gray_200">#EAEAEA</color>
    <color name="gray_500">#9E9E9E</color>
    <color name="gray_600">#757575</color>
    <color name="blue_500">#2196F3</color>
    <color name="white">#FFFFFF</color>
    <color name="black">#000000</color>
    <color name="red_500">#F44336</color>
    <color name="white_alpha_80">#CCFFFFFF</color>
    <color name="gray_100">#E9E4E4</color>
</resources>
```



(4)美化编辑NoteEditor的样式，重新设置note_editor

```
<?xml version="1.0" encoding="utf-8"?>
<android.support.constraint.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    xmlns:tools="http://schemas.android.com/tools"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:fitsSystemWindows="true"
    android:orientation="vertical"
    tools:context=".NoteEditor"
    android:background="@color/gray_50">

    <!-- 顶部操作栏（替代原有简易栏） -->
    <LinearLayout
        android:id="@+id/top_actionbar"
        app:layout_constraintTop_toTopOf="parent"
        android:layout_width="match_parent"
        android:layout_height="56dp"
        android:background="@color/white"
        android:elevation="2dp"
        android:paddingHorizontal="16dp"
        android:gravity="center_vertical">

        <!-- 保存按钮 -->
        <ImageButton
            android:id="@+id/btn_save"
            android:layout_width="36dp"
            android:layout_height="36dp"
            android:src="@drawable/ic_menu_save"
            android:contentDescription="保存笔记"
            android:background="@color/white"
            android:tint="@color/blue_500"/>

        <!-- 标题输入框 -->
        <EditText
            android:id="@+id/et_note_title"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:layout_marginHorizontal="16dp"
            android:hint="笔记标题"
            android:textSize="18sp"
            android:textStyle="bold"
            android:background="@null"
            android:maxLines="1"
            android:ellipsize="end"
            android:textColor="@color/black"/>

        <!-- 删除按钮 -->
        <ImageButton
            android:id="@+id/btn_delete"
            android:layout_width="36dp"
            android:layout_height="36dp"
            android:contentDescription="删除笔记"
            android:background="@color/white"
            android:src="@drawable/ic_menu_delete"
            android:tint="@color/red_500"/>
    </LinearLayout>

    <!-- 内容输入区（带圆角卡片样式） -->
    <LinearLayout
        app:layout_constraintTop_toBottomOf="@+id/top_actionbar"
        app:layout_constraintBottom_toBottomOf="parent"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:padding="16dp">


        <EditText
            android:id="@+id/et_note_content"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:layout_weight="1"
            android:background="@null"
            android:paddingLeft="16sp"
            android:paddingEnd="16dp"
            android:hint="输入内容..."
            android:textColorHint="@android:color/darker_gray"
            android:inputType="textMultiLine"
            android:padding="16dp"
            android:gravity="top"
            android:scrollbars="vertical"
            android:textColor="@color/gray_600"
            android:textSize="20sp"
            />
    </LinearLayout>

</android.support.constraint.ConstraintLayout>
```

#### 3.实现效果界面截图


![基础应用功能1.13.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.13.png)


![基础应用功能1.14.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E5%9F%BA%E7%A1%80%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD1.14.png)


### （二）.笔记分类

#### 1.功能要求

在笔记编辑界面点击右上角的菜单按钮，显示笔记分类，分为全部 默认 其他保存在数据库中的分类，以及最后一项新增，每次点击查询符合的笔记，刷新数据，点击新增可新增笔记分类。长按笔记可移动至已有分类上

#### 2.实现思路和技术实现

(1)在NotePad新增笔记分类

```
   public static final class Type implements BaseColumns {
        // 禁止实例化
        private Type() {}

        /** 表名 */
        public static final String TABLE_NAME = "type";

        /** URI相关定义 */
        private static final String SCHEME = "content://";
        private static final String PATH_TYPES = "/types";
        private static final String PATH_TYPE_ID = "/types/";

        /** 内容URI（整个表） */
        public static final Uri CONTENT_URI = Uri.parse(SCHEME + AUTHORITY + PATH_TYPES);

        /** 单条记录的基础URI（需拼接ID） */
        public static final Uri CONTENT_ID_URI_BASE = Uri.parse(SCHEME + AUTHORITY + PATH_TYPE_ID);

        /** 单条记录的匹配模式 */
        public static final Uri CONTENT_ID_URI_PATTERN = Uri.parse(SCHEME + AUTHORITY + PATH_TYPE_ID + "/#");

        /** MIME类型定义 */
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/vnd.google.type";
        public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/vnd.google.type";

        /** 默认排序规则 */
        public static final String DEFAULT_SORT_ORDER = "created ASC";

        /** 列定义 */
        public static final String COLUMN_NAME_TYPE_NAME = "type_name"; // 类型名称（如"工作"、"生活"）
        public static final String COLUMN_NAME_CREATE_DATE = "created"; // 创建时间
    }
```



(2)在NotePad中Notes表中新增类

```
  public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/vnd.google.note";
```

(3)在notepadprovider类中新增

```
public class NotePadProvider extends ContentProvider implements PipeDataWriter<Cursor> {
	....
    private static HashMap<String,String> sTypeProjectionMap;
    private static final int TYPES = 6;
    private static final int TYPE_ID = 7;
	....
    static {

   		....
        sUriMatcher.addURI(NotePad.AUTHORITY, "types", TYPES);
        sUriMatcher.addURI(NotePad.AUTHORITY, "types/#", TYPE_ID);
      	....
        sNotesProjectionMap.put(NotePad.Notes.COLUMN_NAME_TYPE, NotePad.Notes.COLUMN_NAME_TYPE);

     	....
        sTypeProjectionMap = new HashMap<>();
        sTypeProjectionMap.put(NotePad.Type._ID, NotePad.Type._ID);
        sTypeProjectionMap.put(NotePad.Type.COLUMN_NAME_TYPE_NAME, NotePad.Type.COLUMN_NAME_TYPE_NAME);
        sTypeProjectionMap.put(NotePad.Type.COLUMN_NAME_CREATE_DATE, NotePad.Type.COLUMN_NAME_CREATE_DATE);

    }
   static class DatabaseHelper extends SQLiteOpenHelper {
		....
       @Override
       public void onCreate(SQLiteDatabase db) {

      		....
           db.execSQL("CREATE TABLE " + NotePad.Type.TABLE_NAME + " ("
                   + NotePad.Type._ID + " INTEGER PRIMARY KEY,"
                   + NotePad.Type.COLUMN_NAME_TYPE_NAME + " TEXT NOT NULL," // 类型名称非空
                   + NotePad.Type.COLUMN_NAME_CREATE_DATE + " INTEGER"
                   + ");");

           ContentValues defaultType = new ContentValues();
           defaultType.put(NotePad.Type.COLUMN_NAME_TYPE_NAME, "默认笔记本");
           db.insert(NotePad.Type.TABLE_NAME, null, defaultType);
       }

   @Override
   public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
           String sortOrder) {
       switch (sUriMatcher.match(uri)) {
         ....
           case TYPES:
               qb.setTables(NotePad.Type.TABLE_NAME);
               qb.setProjectionMap(sTypeProjectionMap);
               break;
           case TYPE_ID:
               qb.setTables(NotePad.Type.TABLE_NAME);
               qb.setProjectionMap(sTypeProjectionMap);
               qb.appendWhere(NotePad.Type._ID + "=" + uri.getPathSegments().get(1));
               break;

           default:
               // If the URI doesn't match any of the known patterns, throw an exception.
               throw new IllegalArgumentException("Unknown URI " + uri);
       	}
	}
	//其他代码同query新增type处理
}
```



(4)在NotesList中动态添加菜单

```
@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.list_options_menu, menu);
        // 动态添加菜单项目
        addDynamicTypeMenu(menu);
        return true;

    }
    private void addDynamicTypeMenu(Menu menu) {
        // 清除已有动态菜单，避免重复添加
        menu.removeGroup(R.id.type_group);

        // 1. 添加"全部类型"选项
        menu.add(R.id.type_group, R.id.all_types, Menu.NONE, "全部类型")
                .setCheckable(true)
                .setChecked(currentTypeFilter == null);

        // 2. 添加已保存的类型
        List<String> types = getSavedTypes();
        for (int i = 0; i < types.size(); i++) {
            String type = types.get(i);
            menu.add(R.id.type_group, R.id.type_base + i, Menu.NONE, type)
                    .setCheckable(true)
                    .setChecked(type.equals(currentTypeFilter));
        }

        // 3. 添加"新增类型"选项（最后一项）
        menu.add(R.id.type_group, R.id.add_type, Menu.NONE, "新增类型");
    }
      private List<String> getSavedTypes() {
        List<String> types = new ArrayList<>();
        // 查询Type表的URI
        Uri uri = NotePad.Type.CONTENT_URI;
        // 需要查询的列：类型名称
        String[] projection = {
                NotePad.Type.COLUMN_NAME_TYPE_NAME,};
        // 按创建时间排序（使用默认排序规则）
        String sortOrder = NotePad.Type.DEFAULT_SORT_ORDER;

        // 查询数据库
        Cursor cursor = getContentResolver().query(
                uri,
                projection,
                null, // 无筛选条件
                null,
                sortOrder
        );

        if (cursor != null) {
            try {
                // 遍历游标提取类型名称
                int typeNameIndex = cursor.getColumnIndexOrThrow(NotePad.Type.COLUMN_NAME_TYPE_NAME);
                while (cursor.moveToNext()) {
                    String typeName = cursor.getString(typeNameIndex);
                    types.add(typeName);
                }
            } catch (Exception e) {
                Log.e(TAG, "查询类型列表失败", e);
            } finally {
                // 关闭游标释放资源
                cursor.close();
            }
        }
        return types;
    }

    private void saveNewType(String typeName) {
        if (TextUtils.isEmpty(typeName)) {
            Toast.makeText(this, "类型名称不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        // 检查类型是否已存在（避免重复）
        if (isTypeExists(typeName)) {
            Toast.makeText(this, "该类型已存在", Toast.LENGTH_SHORT).show();
            return;
        }

        // 准备插入的数据
        ContentValues values = new ContentValues();
        values.put(NotePad.Type.COLUMN_NAME_TYPE_NAME, typeName.trim());
        values.put(NotePad.Type.COLUMN_NAME_CREATE_DATE, System.currentTimeMillis()); // 记录创建时间

        // 插入到Type表
        Uri insertedUri = getContentResolver().insert(
                NotePad.Type.CONTENT_URI,
                values
        );

        if (insertedUri != null) {
            Toast.makeText(this, "类型添加成功", Toast.LENGTH_SHORT).show();
            // 刷新菜单显示新类型
            invalidateOptionsMenu();
        } else {
            Toast.makeText(this, "类型添加失败", Toast.LENGTH_SHORT).show();
        }
    }
    private boolean isTypeExists(String typeName) {
        Uri uri = NotePad.Type.CONTENT_URI;
        String selection = NotePad.Type.COLUMN_NAME_TYPE_NAME + " = ?";
        String[] selectionArgs = {typeName.trim()};

        Cursor cursor = getContentResolver().query(
                uri,
                null, // 只需要判断是否存在，无需返回具体列
                selection,
                selectionArgs,
                null
        );

        if (cursor != null) {
            try {
                return cursor.getCount() > 0; // 存在记录则返回true
            } finally {
                cursor.close();
            }
        }
        return false;
    }

```



(5)处理菜单项方法以及查询更新笔记

```
 private void filterByType(String type) {
        currentTypeFilter = type;
        // 构建查询条件（假设数据库中有"type"字段，需自行确保字段存在）
        String selection = null;
        String[] selectionArgs = null;

        if (!TextUtils.isEmpty(type)) {
            selection = NotePad.Notes.COLUMN_NAME_TYPE + " = ?";
            selectionArgs = new String[]{type};
        }

        // 执行查询并更新列表
        Cursor cursor = getContentResolver().query(
                NotePad.Notes.CONTENT_URI,
                PROJECTION,
                selection,
                selectionArgs,
                NotePad.Notes.DEFAULT_SORT_ORDER
        );

        SimpleCursorAdapter adapter
                = new SimpleCursorAdapter(
                this,
                R.layout.notes_item,          // Points to the XML for a list item
                cursor,                           // The cursor to get items from
                dataColumns,
                viewIDs
        );
        setListAdapter(adapter);
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();

        // 处理"全部类型"
        if (itemId == R.id.all_types) {
            invalidateOptionsMenu();
            filterByType(null);

            return true;
        }

        // 处理"新增类型"
        if (itemId == R.id.add_type) {
            showAddTypeDialog();

            return true;
        }

        // 处理具体类型（通过ID偏移量判断）
        List<String> types = getSavedTypes();
        int typeIndex = itemId - R.id.type_base;
        if (typeIndex >= 0 && typeIndex < types.size()) {
            filterByType(types.get(typeIndex));
            invalidateOptionsMenu();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
```



(6)在上下文菜单中新增context_move处理用于移动笔记

```
  @Override
    public boolean onContextItemSelected(MenuItem item) {
        ....
        else if(id ==R.id.context_move){
            Cursor typeCursor = getContentResolver().query(
                    NotePad.Type.CONTENT_URI,
                    new String[]{NotePad.Type.COLUMN_NAME_TYPE_NAME},
                    null,
                    null,
                    NotePad.Type.DEFAULT_SORT_ORDER
            );

            if (typeCursor == null || typeCursor.getCount() == 0) {
                Toast.makeText(this, "没有可用的笔记类型", Toast.LENGTH_SHORT).show();
                return false;
            }

            // 提取类型名称列表
            List<String> typeNames = new ArrayList<>();
            while (typeCursor.moveToNext()) {
                String typeName = typeCursor.getString(
                        typeCursor.getColumnIndexOrThrow(NotePad.Type.COLUMN_NAME_TYPE_NAME)
                );
                typeNames.add(typeName);
            }
            typeCursor.close();

            // 获取当前选中笔记的URI（从上下文菜单信息中提取）

            // 显示类型选择对话框
            new AlertDialog.Builder(this)
                    .setTitle("选择目标类型")
                    .setItems(typeNames.toArray(new String[0]), (dialog, which) -> {
                        String selectedType = typeNames.get(which);

                        // 准备更新数据
                        ContentValues values = new ContentValues();
                        values.put(NotePad.Notes.COLUMN_NAME_TYPE, selectedType); // 存储类型名称
                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        String format = dateFormat.format(System.currentTimeMillis());
                        values.put(NotePad.Notes.COLUMN_NAME_MODIFICATION_DATE, format);

                        // 执行更新操作
                        getContentResolver().update(
                                noteUri,
                                values,
                                null,
                                null
                        );

                        // 刷新列表显示
                        Cursor cursor = managedQuery(
                                getIntent().getData(),
                                PROJECTION,
                                null,
                                null,
                                NotePad.Notes.DEFAULT_SORT_ORDER
                        );
                        ((SimpleCursorAdapter) getListAdapter()).changeCursor(cursor);

                        Toast.makeText(NotesList.this, "已移动到 " + selectedType, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("取消", null)
                    .show();
        }
  	}
```





#### 3.实现效果界面截图

(1)在笔记编辑界面点击右上角的菜单按钮，显示分类


![扩展应用功能2.2.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.2.png)


(2)用户菜单按钮点击分类项时更新显示对应分类笔记


![扩展应用功能2.3.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.3.png)



(3)用户长按笔记列表项可移动笔记至已有分类


![扩展应用功能2.5.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.5.png)


![扩展应用功能2.6.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.6.png)


![扩展应用功能2.8.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.8.png)


(4)在笔记编辑界面点击右上角的菜单按钮，显示分类，点击下方的新增分类新增数据


![扩展应用功能2.9.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.9.png)


![扩展应用功能2.10.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD2.10.png)


### （三）.待办事项

#### 1.功能要求

在应用主界面点击下方待办按钮即可跳转至代办页面，在待办界面点击右上角的菜单按钮，显示分类，分为全部 未完成 和已完成，每次点击查询符合的待办事项，刷新数据。

#### 2.实现思路和技术实现

(1)在NotePad新增todo代办分类

```
  public static final class Todo implements BaseColumns{


        private Todo() {}

        public static final class Todos implements BaseColumns {
            private Todos() {}

            public static final String TABLE_NAME = "todos";

            private static final String SCHEME = "content://";
            private static final String PATH_TODOS = "/todos";
            private static final String PATH_TODO_ID = "/todos/";

            public static final Uri CONTENT_URI = Uri.parse(SCHEME + AUTHORITY + PATH_TODOS);
            public static final Uri CONTENT_ID_URI_BASE = Uri.parse(SCHEME + AUTHORITY + PATH_TODO_ID);
            public static final Uri CONTENT_ID_URI_PATTERN = Uri.parse(SCHEME + AUTHORITY + PATH_TODO_ID + "/#");

            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/vnd.google.todo";
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/vnd.google.todo";

            public static final String DEFAULT_SORT_ORDER = " completed ASC, due_date ASC";

            public static final String COLUMN_NAME_CONTENT = "content";
            public static final String COLUMN_NAME_DUE_DATE = "due_date";
            public static final String COLUMN_NAME_COMPLETED = "completed";
            public static final String COLUMN_NAME_CREATE_DATE = "created";
        }
    }
```



(2)在notepadprovider类中新增

```
public class NotePadProvider extends ContentProvider implements PipeDataWriter<Cursor> {
	....
   private static HashMap<String, String> sTodoProjectionMap;
   private static final int TODOS=4;
   private static final int TODO_ID=5;
	....
    static {

   		....
        sUriMatcher.addURI(NotePad.AUTHORITY, "todos", TODOS);
        sUriMatcher.addURI(NotePad.AUTHORITY, "todos/#", TODO_ID);
      	....

     	....
        sTodoProjectionMap = new HashMap<>();
        sTodoProjectionMap.put(NotePad.Todo.Todos._ID, NotePad.Todo.Todos._ID);
        sTodoProjectionMap.put(NotePad.Todo.Todos.COLUMN_NAME_CONTENT, NotePad.Todo.Todos.COLUMN_NAME_CONTENT);
        sTodoProjectionMap.put(NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE, NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE);
        sTodoProjectionMap.put(NotePad.Todo.Todos.COLUMN_NAME_COMPLETED, NotePad.Todo.Todos.COLUMN_NAME_COMPLETED);
        sTodoProjectionMap.put(NotePad.Todo.Todos.COLUMN_NAME_CREATE_DATE, NotePad.Todo.Todos.COLUMN_NAME_CREATE_DATE);

    }
   static class DatabaseHelper extends SQLiteOpenHelper {
		....
       @Override
       public void onCreate(SQLiteDatabase db) {

      		....
          db.execSQL("CREATE TABLE " + NotePad.Todo.Todos.TABLE_NAME + " ("
                   + NotePad.Todo.Todos._ID + " INTEGER PRIMARY KEY,"
                   + NotePad.Todo.Todos.COLUMN_NAME_CONTENT + " TEXT,"
                   + NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE + " INTEGER,"
                   + NotePad.Todo.Todos.COLUMN_NAME_COMPLETED + " INTEGER DEFAULT 0,"
                   + NotePad.Todo.Todos.COLUMN_NAME_CREATE_DATE + " INTEGER"

         
       }

   @Override
   public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
           String sortOrder) {
       switch (sUriMatcher.match(uri)) {
         ....
            case TODOS:
               qb.setTables(NotePad.Todo.Todos.TABLE_NAME);
               qb.setProjectionMap(sTodoProjectionMap);
               break;

           case TODO_ID:
               qb.setTables(NotePad.Todo.Todos.TABLE_NAME);
               qb.setProjectionMap(sTodoProjectionMap);
               qb.appendWhere(NotePad.Todo.Todos._ID + "=" + uri.getPathSegments().get(1));
               break;

           default:
               // If the URI doesn't match any of the known patterns, throw an exception.
               throw new IllegalArgumentException("Unknown URI " + uri);
       	}
	}
	//其他代码同query新增todo处理
}
```



(3)创建todo_item待办列表项视图，与note_item类似，但新增checkbox用于选择是否完成

```
  <CheckBox
        android:id="@+id/todo_checkbox"
        android:layout_width="wrap_content"
        android:clickable="false"
        android:focusable="false"
        android:layout_height="wrap_content"
        android:layout_marginRight="16dp"
        />
```

(4)创建todolist_layout待办列表主视图，与notelist_layout类似

    <?xml version="1.0" encoding="utf-8"?>
    <android.support.constraint.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
        xmlns:tools="http://schemas.android.com/tools"
        xmlns:app="http://schemas.android.com/apk/res-auto"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:fitsSystemWindows="true"
        android:background="@color/gray_50"
        tools:context=".TodoEditor">
    
       ...
    </android.support.constraint.ConstraintLayout>

(5)创建todo_edit待办编辑视图,与note_edit类似，但是取消了顶部编辑标题可编辑，以及新增选择时间按钮

    <?xml version="1.0" encoding="utf-8"?>
    <android.support.constraint.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
         ....>
    
        <!-- 顶部操作栏 -->
        <LinearLayout
            android:id="@+id/top_actionbar"
            ....>
    
            <!-- 返回按钮 -->
            <ImageButton
                android:id="@+id/btn_back"
                 ..../>
    
            <!-- 标题 -->
            <TextView
                ....
                android:text="编辑待办"
                 ....
               />
    
            <!-- 保存按钮 -->
            <ImageButton
                android:id="@+id/btn_save"
                ..../>
        </LinearLayout>
    
        <!-- 内容输入区 -->
        <LinearLayout
             ....
            android:orientation="vertical">
    
            <EditText
               .....
                android:hint="输入待办内容..."
                ....
               />
    
            <!-- 日期选择区域 -->
            <LinearLayout
            .....
                >
    
                <TextView
                  	....
                    android:text="截止日期:"
                    ....
                   />
    
                <Button
                  	....
                    android:text="选择日期"
                   ...
                   />
    
                <TextView
                    android:id="@+id/tv_selected_date"
                    ....
                    />
            </LinearLayout>
        </LinearLayout>
    
    </android.support.constraint.ConstraintLayout>

(6)创建todolist实现功能，展示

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
    
     .....
    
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
     ....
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

（7）创建TodoEditor，可保存可选择时间

```
public class TodoEditor extends Activity {
    private static final String[] PROJECTION = {
            NotePad.Todo.Todos._ID,
            NotePad.Todo.Todos.COLUMN_NAME_CONTENT,
            NotePad.Todo.Todos.COLUMN_NAME_DUE_DATE,
            NotePad.Todo.Todos.COLUMN_NAME_COMPLETED
    };
    ....

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ....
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

       ....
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

....

    private void updateDateDisplay() {
        mDateTextView.setText(dateFormat.format(mCalendar.getTime()));
    }

    private void saveTodo() throws ParseException {
        String content = mContentEditText.getText().toString().trim();
        if (content.isEmpty()) {
            Toast.makeText(this, "请输入待办内容", Toast.LENGTH_SHORT).show();
            return;
        }

    ....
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

....
}
```

#### 3.实现效果界面截图

(1)待办页面主效果，过期标红，完成变灰


![扩展应用功能3.1.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.1.png)


(2)点击待办页面图中新增按钮进入待办编辑页面


![扩展应用功能3.15.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.15.png)



(3)在待办编辑页面中点击红框中的文本编辑即可编辑待办内容


![扩展应用功能3.3.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.3.png)


(4)在待办编辑页面中点击红框中的选择时间即可编辑截止时间


![扩展应用功能3.4.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.4.png)


![扩展应用功能3.7.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.7.png)


![扩展应用功能3.8.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.8.png)


![扩展应用功能3.9.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.9.png)



(5)在待办编辑页面中点击红框中的保存即可保存待办事项


![扩展应用功能3.6.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.6.png)


![扩展应用功能3.10.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.10.png)


(6)在待办编辑页面中点击红框中的返回即可返回待办主页面


![扩展应用功能3.5.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.5.png)


(7)在待办主页面中点击搜索，输入搜索内容即可查询对应数据


![扩展应用功能3.2.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.2.png)


(8)在待办主页面中点击待办事项左边checkbox即可标记为已完成，再次点击变为未完成，更新数据


![扩展应用功能3.10.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.10.png)


![扩展应用功能3.11.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.11.png)


(9)在待办主页面中点击顶部菜单栏的功能按钮即可选择条件，并按条件筛选数据更新列表


-全部


![扩展应用功能3.12.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.12.png)


-已完成


![扩展应用功能3.13.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.13.png)


-未完成


![扩展应用功能3.14.png](%E8%BF%90%E8%A1%8C%E7%BB%93%E6%9E%9C%E6%88%AA%E5%9B%BE/%E6%89%A9%E5%B1%95%E5%BA%94%E7%94%A8%E5%8A%9F%E8%83%BD3.14.png)
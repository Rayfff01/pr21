package com.example.pr21;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper sqlHelper;
    SQLiteDatabase db;
    Cursor userCursor;
    SimpleCursorAdapter userAdapter;
    ListView userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userList = findViewById(R.id.userList);
        Button addButton = findViewById(R.id.addButton);

        sqlHelper = new DatabaseHelper(this);

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, UserActivity.class);
            startActivity(intent);
        });

        userList.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, UserActivity.class);
            intent.putExtra("id", id);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        db = sqlHelper.getReadableDatabase();

        userCursor = db.query(
                DatabaseHelper.TABLE,
                new String[]{DatabaseHelper.COLUMN_ID, DatabaseHelper.COLUMN_NAME, DatabaseHelper.COLUMN_YEAR},
                null, null, null, null, null
        );

        userAdapter = new SimpleCursorAdapter(
                this,
                android.R.layout.two_line_list_item,
                userCursor,
                new String[]{DatabaseHelper.COLUMN_NAME, DatabaseHelper.COLUMN_YEAR},
                new int[]{android.R.id.text1, android.R.id.text2},
                0
        );
        userList.setAdapter(userAdapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (userCursor != null) userCursor.close();
        if (db != null) db.close();
    }
}
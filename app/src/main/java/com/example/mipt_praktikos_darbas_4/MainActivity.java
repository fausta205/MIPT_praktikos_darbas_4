package com.example.mipt_praktikos_darbas_4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    private Spinner spnStorage;
    private ListView lstNotes;
    private ArrayAdapter<String> listAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d(TAG, "onCreate()");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spnStorage = findViewById(R.id.spnStorage);
        lstNotes   = findViewById(R.id.lstNotes);

        // spinner: 0-Prefs, 1-File
        ArrayAdapter<String> spAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{getString(R.string.storage_prefs), getString(R.string.storage_file)});
        spnStorage.setAdapter(spAdapter);

        listAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, new ArrayList<>());
        lstNotes.setAdapter(listAdapter);

        spnStorage.setOnItemSelectedListener(new SimpleItemSelectedListener(this::refreshList));
    }

    @Override protected void onResume() {
        Log.d(TAG, "onResume()");
        super.onResume();
        refreshList();
    }

    private void refreshList() {
        Log.d(TAG, "refreshList()");
        int mode = StorageUtil.getSelectedMode(spnStorage);
        NoteStorage storage = StorageUtil.getStorage(this, mode);
        List<Note> notes = storage.load(this);

        List<String> names = new ArrayList<>();
        for (Note n : notes) names.add(n.name);

        listAdapter.clear();
        listAdapter.addAll(names);
        listAdapter.notifyDataSetChanged();
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        Log.d(TAG, "onCreateOptionsMenu()");
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override public boolean onOptionsItemSelected(MenuItem item) {
        Log.d(TAG, "onOptionsItemSelected(" + item.getItemId() + ")");
        if (item.getItemId() == R.id.action_create) {
            startActivity(new Intent(this, AddNoteActivity.class));
            return true;
        } else if (item.getItemId() == R.id.action_delete) {
            startActivity(new Intent(this, DeleteNoteActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
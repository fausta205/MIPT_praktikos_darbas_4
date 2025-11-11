package com.example.mipt_praktikos_darbas_4;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DeleteNoteActivity extends AppCompatActivity {
    private static final String TAG = "DeleteNoteActivity";

    private Spinner spnStorage, spnNotes;
    private Button btnDelete;

    @Override protected void onCreate(Bundle savedInstanceState) {
        Log.d(TAG, "onCreate()");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_note);

        spnStorage = findViewById(R.id.spnStorage);
        spnNotes = findViewById(R.id.spnNotes);
        btnDelete = findViewById(R.id.btnDelete);

        spnStorage.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{getString(R.string.storage_prefs), getString(R.string.storage_file)}));

        spnStorage.setOnItemSelectedListener(new SimpleItemSelectedListener(this::loadNames));
        loadNames();

        btnDelete.setOnClickListener(v -> doDelete());
    }

    private void loadNames() {
        Log.d(TAG, "loadNames()");
        int mode = StorageUtil.getSelectedMode(spnStorage);
        NoteStorage storage = StorageUtil.getStorage(this, mode);
        List<Note> notes = storage.load(this);

        List<String> names = new ArrayList<>();
        for (Note n : notes) names.add(n.name);

        spnNotes.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, names));
    }

    private void doDelete() {
        Log.d(TAG, "doDelete()");
        if (spnNotes.getAdapter() == null || spnNotes.getAdapter().isEmpty()) {
            Toast.makeText(this, R.string.msg_not_found, Toast.LENGTH_SHORT).show();
            return;
        }
        String name = (String) spnNotes.getSelectedItem();
        int mode = StorageUtil.getSelectedMode(spnStorage);
        NoteStorage storage = StorageUtil.getStorage(this, mode);
        storage.delete(this, name);
        Toast.makeText(this, R.string.msg_deleted, Toast.LENGTH_SHORT).show();
        loadNames();
    }
}

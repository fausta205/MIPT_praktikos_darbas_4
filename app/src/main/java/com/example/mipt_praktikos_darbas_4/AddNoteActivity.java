package com.example.mipt_praktikos_darbas_4;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {
    private static final String TAG = "AddNoteActivity";

    private Spinner spnStorage;
    private EditText edtName, edtContent;
    private Button btnSave;

    @Override protected void onCreate(Bundle savedInstanceState) {
        Log.d(TAG, "onCreate()");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        spnStorage = findViewById(R.id.spnStorage);
        edtName = findViewById(R.id.edtName);
        edtContent = findViewById(R.id.edtContent);
        btnSave = findViewById(R.id.btnSave);

        spnStorage.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{getString(R.string.storage_prefs), getString(R.string.storage_file)}));

        btnSave.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {
        Log.d(TAG, "saveNote()");
        String name = edtName.getText().toString().trim();
        String content = edtContent.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, R.string.msg_empty_name, Toast.LENGTH_SHORT).show();
            return;
        }
        if (content.isEmpty()) {
            Toast.makeText(this, R.string.msg_empty_content, Toast.LENGTH_SHORT).show();
            return;
        }
        if (name.length() > 50) {
            Toast.makeText(this, "Name too long (max 50)", Toast.LENGTH_SHORT).show();
            return;
        }

        int mode = StorageUtil.getSelectedMode(spnStorage);
        NoteStorage storage = StorageUtil.getStorage(this, mode);
        storage.save(this, new Note(name, content));

        Toast.makeText(this, R.string.msg_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
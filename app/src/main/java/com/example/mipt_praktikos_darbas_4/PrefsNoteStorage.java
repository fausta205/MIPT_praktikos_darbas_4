package com.example.mipt_praktikos_darbas_4;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.*;

public class PrefsNoteStorage implements NoteStorage {
    private static final String TAG = "PrefsNoteStorage";
    private static final String PREFS = "notes_prefs";
    private static final String KEY_SET = "notes_set";

    @Override public List<Note> load(Context ctx) {
        Log.d(TAG, "load()");
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = sp.getStringSet(KEY_SET, new HashSet<>());
        List<Note> list = new ArrayList<>();
        for (String s : set) list.add(Note.fromLine(s));
        return list;
    }

    @Override public void save(Context ctx, Note note) {
        Log.d(TAG, "save(" + note.name + ")");
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>(sp.getStringSet(KEY_SET, new HashSet<>()));
        set.removeIf(s -> Note.fromLine(s).name.equals(note.name));
        set.add(note.toLine());
        sp.edit().putStringSet(KEY_SET, set).apply();
    }

    @Override public void delete(Context ctx, String name) {
        Log.d(TAG, "delete(" + name + ")");
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>(sp.getStringSet(KEY_SET, new HashSet<>()));
        set.removeIf(s -> Note.fromLine(s).name.equals(name));
        sp.edit().putStringSet(KEY_SET, set).apply();
    }
}

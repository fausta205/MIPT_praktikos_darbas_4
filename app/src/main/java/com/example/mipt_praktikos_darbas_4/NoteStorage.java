package com.example.mipt_praktikos_darbas_4;

import android.content.Context;
import java.util.List;

public interface NoteStorage {
    java.util.List<Note> load(Context ctx);
    void save(Context ctx, Note note);
    void delete(Context ctx, String name);
}

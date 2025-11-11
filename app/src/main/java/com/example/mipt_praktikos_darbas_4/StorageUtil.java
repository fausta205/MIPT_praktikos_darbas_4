package com.example.mipt_praktikos_darbas_4;

import android.content.Context;
import android.widget.Spinner;

public class StorageUtil {
    public static final int MODE_PREFS = 0;
    public static final int MODE_FILE = 1;

    public static NoteStorage getStorage(Context ctx, int mode) {
        return (mode == MODE_FILE) ? new FileNoteStorage() : new PrefsNoteStorage();
    }

    public static int getSelectedMode(Spinner spn) {
        // 0 – prefs, 1 – file (pagal adapterio tvarką Main/Add/Delete activity)
        return spn.getSelectedItemPosition() == 1 ? MODE_FILE : MODE_PREFS;
    }
}

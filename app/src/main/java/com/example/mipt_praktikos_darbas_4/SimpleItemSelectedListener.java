package com.example.mipt_praktikos_darbas_4;

import android.view.View;
import android.widget.AdapterView;

public class SimpleItemSelectedListener implements AdapterView.OnItemSelectedListener {
    private final Runnable onChanged;
    public SimpleItemSelectedListener(Runnable onChanged) { this.onChanged = onChanged; }
    @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        if (onChanged != null) onChanged.run();
    }
    @Override public void onNothingSelected(AdapterView<?> parent) { }
}

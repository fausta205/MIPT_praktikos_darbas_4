package com.example.mipt_praktikos_darbas_4;

import android.content.Context;
import android.util.Log;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileNoteStorage implements NoteStorage {
    private static final String TAG = "FileNoteStorage";
    private static final String FILE_NAME = "notes.txt";

    @Override public List<Note> load(Context ctx) {
        Log.d(TAG, "load()");
        List<Note> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                ctx.openFileInput(FILE_NAME)))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) list.add(Note.fromLine(line));
            }
        } catch (FileNotFoundException e) {
            // first run: ok
        } catch (IOException e) {
            Log.e(TAG, "load error", e);
        }
        return list;
    }

    @Override public void save(Context ctx, Note note) {
        Log.d(TAG, "save(" + note.name + ")");
        List<Note> all = load(ctx);
        all.removeIf(n -> n.name.equals(note.name));
        all.add(note);
        writeAll(ctx, all);
    }

    @Override public void delete(Context ctx, String name) {
        Log.d(TAG, "delete(" + name + ")");
        List<Note> all = load(ctx);
        all.removeIf(n -> n.name.equals(name));
        writeAll(ctx, all);
    }

    private void writeAll(Context ctx, List<Note> list) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                ctx.openFileOutput(FILE_NAME, Context.MODE_PRIVATE)))) {
            for (Note n : list) {
                bw.write(n.toLine());
                bw.newLine();
            }
        } catch (IOException e) {
            Log.e(TAG, "writeAll error", e);
        }
    }
}

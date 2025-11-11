package com.example.mipt_praktikos_darbas_4;

public class Note {
    public String name;
    public String content;

    public Note(String name, String content) {
        this.name = name;
        this.content = content;
    }

    public String toLine() { return name + "|" + content.replace("\n", "\\n"); }

    public static Note fromLine(String line) {
        String[] parts = line.split("\\|", 2);
        String n = parts.length > 0 ? parts[0] : "";
        String c = parts.length > 1 ? parts[1].replace("\\n", "\n") : "";
        return new Note(n, c);
    }
}

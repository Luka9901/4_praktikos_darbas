package com.example.a4_praktikos_darbas;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
public class StorageManager {
    private static final String PREF_NAME = "NotesPref";
    private static final String KEY_NOTES = "notes_json";
    private static final String FILE_NAME = "notes.json";
    private static boolean useSharedPrefs = true;
    public static void setUseSharedPrefs(boolean value) {
        Log.d("StorageManager", "setUseSharedPrefs: " + value);
        useSharedPrefs = value;
    }
    public static boolean isUsingSharedPrefs() {
        return useSharedPrefs;
    }
    public static void saveNotes(Context context, ArrayList<Note> notes) {
        Log.d("StorageManager", "saveNotes called, count: " + notes.size());
        String json = toJson(notes);
        if (useSharedPrefs) {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            prefs.edit().putString(KEY_NOTES, json).apply();
        } else {
            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE)))) {
                writer.write(json);
            } catch (Exception e) {
                Log.e("StorageManager", "Error saving to file", e);
            }
        }
    }
    public static ArrayList<Note> loadNotes(Context context) {
        Log.d("StorageManager", "loadNotes called");
        ArrayList<Note> notes = new ArrayList<>();
        String json = "";
        try {
            if (useSharedPrefs) {
                SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
                json = prefs.getString(KEY_NOTES, "[]");
            } else {
                StringBuilder sb = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(context.openFileInput(FILE_NAME)))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    json = sb.toString();
                } catch (Exception e) {
                    Log.e("StorageManager", "File not found or empty");
                    json = "[]";
                }
            }

            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                notes.add(new Note(obj.getString("name"), obj.getString("content")));
            }
        } catch (JSONException e) {
            Log.e("StorageManager", "JSON error", e);
        }
        return notes;
    }
    private static String toJson(ArrayList<Note> notes) {
        JSONArray array = new JSONArray();
        for (Note note : notes) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("name", note.getName());
                obj.put("content", note.getContent());
                array.put(obj);
            } catch (JSONException e) {
                Log.e("StorageManager", "Error converting note to JSON", e);
            }
        }
        return array.toString();
    }
}

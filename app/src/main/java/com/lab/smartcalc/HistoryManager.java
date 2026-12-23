package com.lab.smartcalc;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;


public class HistoryManager {
    private static final String KEY_DARK_MODE = "dark_mode_enabled";
    private static final String KEY_HISTORY = "calc_history";
    private static final String PREF_NAME = "smartcalc_prefs";
    private final SharedPreferences prefs;

    public HistoryManager(Context context) {
        this.prefs = context.getSharedPreferences(PREF_NAME, 0);
    }

    public List<HistoryItem> getHistory() {
        List<HistoryItem> list = new ArrayList<>();
        String jsonStr = this.prefs.getString(KEY_HISTORY, "[]");
        try {
            JSONArray arr = new JSONArray(jsonStr);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                list.add(new HistoryItem(obj.getString("expression"), obj.getString("result"), obj.getLong("timestamp")));
            }
        } catch (Exception e) {
        }
        return list;
    }

    public void addHistoryItem(String expression, String result) {
        List<HistoryItem> current = getHistory();
        current.add(0, new HistoryItem(expression, result, System.currentTimeMillis()));
        if (current.size() > 30) {
            current = current.subList(0, 30);
        }
        saveList(current);
    }

    public void clearHistory() {
        this.prefs.edit().remove(KEY_HISTORY).apply();
    }

    private void saveList(List<HistoryItem> list) {
        try {
            JSONArray arr = new JSONArray();
            for (HistoryItem item : list) {
                JSONObject obj = new JSONObject();
                obj.put("expression", item.getExpression());
                obj.put("result", item.getResult());
                obj.put("timestamp", item.getTimestamp());
                arr.put(obj);
            }
            this.prefs.edit().putString(KEY_HISTORY, arr.toString()).apply();
        } catch (Exception e) {
        }
    }

    public boolean isDarkMode() {
        return this.prefs.getBoolean(KEY_DARK_MODE, false);
    }

    public void setDarkMode(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }
}

package com.example.artwallsapp;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.artwallsapp.models.WallpaperModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class FavDB {

    private static final String PREF_NAME = "ArtWallsFavs";
    private static final String KEY_FAVS = "FavoriteList";

    public static ArrayList<WallpaperModel> getFavList(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_FAVS, null);

        ArrayList<WallpaperModel> list;
        if (json == null) {
            list = new ArrayList<>();
        } else {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<WallpaperModel>>() {}.getType();
            list = gson.fromJson(json, type);
        }
        return list;
    }

    public static void addFav(Context context, WallpaperModel model) {
        ArrayList<WallpaperModel> list = getFavList(context);

        // Cek agar tidak duplikat
        for (WallpaperModel m : list) {
            // PERBAIKAN: Gunakan getLinkUrl() bukan getImage()
            if (m.getLinkUrl().equals(model.getLinkUrl())) {
                return;
            }
        }

        list.add(model);
        saveList(context, list);
    }

    public static void removeFav(Context context, String imageUrl) {
        ArrayList<WallpaperModel> list = getFavList(context);

        for (int i = 0; i < list.size(); i++) {
            // PERBAIKAN: Gunakan getLinkUrl()
            if (list.get(i).getLinkUrl().equals(imageUrl)) {
                list.remove(i);
                break;
            }
        }
        saveList(context, list);
    }

    public static boolean isFav(Context context, String imageUrl) {
        ArrayList<WallpaperModel> list = getFavList(context);
        for (WallpaperModel m : list) {
            // PERBAIKAN: Gunakan getLinkUrl()
            if (m.getLinkUrl().equals(imageUrl)) {
                return true;
            }
        }
        return false;
    }

    private static void saveList(Context context, ArrayList<WallpaperModel> list) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(list);
        editor.putString(KEY_FAVS, json);
        editor.apply();
    }
}
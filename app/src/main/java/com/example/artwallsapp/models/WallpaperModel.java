package com.example.artwallsapp.models;

import com.google.firebase.database.PropertyName;
import com.google.gson.annotations.SerializedName; // 1. WAJIB IMPORT INI
import java.io.Serializable;

public class WallpaperModel implements Serializable {

    String title, category, key;

    // 2. TAMBAHKAN DUA ANNOTATION INI
    // @PropertyName -> Untuk Firebase (Internet)
    // @SerializedName -> Untuk FavDB/GSON (Simpan di HP)
    @PropertyName("image")
    @SerializedName("image")
    String linkUrl;

    public WallpaperModel() { }

    public WallpaperModel(String title, String category, String linkUrl) {
        this.title = title;
        this.category = category;
        this.linkUrl = linkUrl;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @PropertyName("image")
    public String getLinkUrl() { return linkUrl; }

    @PropertyName("image")
    public void setLinkUrl(String linkUrl) { this.linkUrl = linkUrl; }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
}
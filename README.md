# ArtWalls - Wallpaper App 

ArtWalls adalah aplikasi Android native yang menyediakan koleksi wallpaper berkualitas tinggi dengan berbagai fitur modern. Aplikasi ini dibangun menggunakan **Java** dan terintegrasi dengan **Firebase Realtime Database** untuk pengelolaan konten yang dinamis.

## Fitur Utama

* **Online Gallery:** Mengambil dan menampilkan data wallpaper secara realtime dari Firebase.
* **Dual Theme Support:** Mendukung **Dark Mode** (Mode Gelap) dan Light Mode yang dapat diatur secara manual.
* **Wallpaper & Icons:** Mendukung kategori Wallpaper dan Icon packs (Coming Soon).
* **Search & Filter:** Fitur pencarian berdasarkan judul dan filter kategori (Natural, Aesthetic, Black, dll) yang responsif.
* **Set Wallpaper:** Mengatur gambar langsung ke Home Screen, Lock Screen, atau keduanya dengan pratinjau.
* **Favorites:** Menyimpan wallpaper kesukaan menggunakan penyimpanan lokal (SharedPreferences & Gson).
* **Deep Link Sharing:** Membagikan konten ke aplikasi lain dengan tautan unik yang langsung membuka halaman detail gambar.
* **Performance Optimization:** Fitur "Clear Cache" di pengaturan untuk membersihkan memori aplikasi.
* **Internet Check:** Deteksi otomatis status koneksi internet pengguna.

## Teknologi yang Digunakan

* **Bahasa:** Java (Native Android)
* **UI Komponen:** RecyclerView, CardView, BottomNavigationView, Material Design Components.
* **Backend:** Firebase Realtime Database.
* **Image Loading:** Glide Library.
* **Local Storage:** SharedPreferences & Gson (JSON Serialization).
* **Arsitektur:** MVC Pattern.
  
## Screenshots
![Artwalls1](https://github.com/user-attachments/assets/ac2a5d41-3f69-4a38-9f96-56383f10aa3c)
![Artwalls3](https://github.com/user-attachments/assets/79a569cc-2a24-4791-9d6a-911343c58e84)
![Artwalls5](https://github.com/user-attachments/assets/38dc2c19-54b7-48ee-87c3-02aff91792d5)

## Cara Menjalankan Project

1.  **Clone repository ini:**
    ```bash
    git clone [https://github.com/Albertus-surya/ArtwallsApp.git](https://github.com/Albertus-surya/ArtwallsApp.git)
    ```
2.  **Buka di Android Studio.**
3.  **Setup Firebase:**
    * Buat project baru di [Firebase Console](https://console.firebase.google.com/).
    * Tambahkan aplikasi Android dengan package name `com.example.artwallsapp`.
    * Download file `google-services.json` dan letakkan di dalam folder `app/` di project Android Studio.
    * Aktifkan **Realtime Database** dan atur rules menjadi `read: true, write: false`.
4.  **Run Aplikasi** di Emulator atau Perangkat Fisik.

## Struktur Database (Firebase)

Pastikan struktur JSON di Firebase Realtime Database mengikuti format berikut agar aplikasi dapat membaca data dengan benar:

```json
{
  "Wallpapers": {
    "id_unik_01": {
      "title": "Natural Bridge",
      "category": "Natural",
      "linkUrl": "[https://link-gambar-anda.com/image1.jpg](https://link-gambar-anda.com/image1.jpg)"
    },
    "id_unik_02": {
      "title": "Dark Aesthetic",
      "category": "Black",
      "linkUrl": "[https://link-gambar-anda.com/image2.jpg](https://link-gambar-anda.com/image2.jpg)"
    }
  },
  "Icons": {
     ...
  }
}

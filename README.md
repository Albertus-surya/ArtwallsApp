# ArtWalls - Premium Wallpaper App 

ArtWalls adalah aplikasi Android native yang menyediakan koleksi wallpaper berkualitas tinggi dengan berbagai fitur. Aplikasi ini dibangun menggunakan **Java** dan terintegrasi dengan **Firebase Realtime Database**.

## Fitur 

* **Online Gallery:** Mengambil data wallpaper secara realtime dari Firebase.
* **Wallpaper & Icons:** Mendukung kategori Wallpaper dan Icon packs (Coming Soon).
* **Search & Filter:** Pencarian pintar dan filter kategori (Natural, Aesthetic, Black, dll) yang aman dari crash.
* **Set Wallpaper:** Mengatur gambar langsung ke Home Screen, Lock Screen, atau keduanya.
* **Favorites:** Menyimpan wallpaper kesukaan ke database lokal (SQLite) agar mudah diakses.
* **Deep Link Sharing:** Bagikan wallpaper ke teman via WhatsApp, dan link akan langsung membuka aplikasi ArtWalls di halaman detail gambar tersebut (menggunakan Custom Scheme `artwalls://`).
* **Internet Check:** Deteksi otomatis jika koneksi internet mati.
* **Splash Screen:** Tampilan pembuka yang elegan.

## Teknologi yang Digunakan

* **Bahasa:** Java
* **UI Komponen:** RecyclerView, CardView, BottomNavigationView, ConstraintLayout.
* **Backend:** Firebase Realtime Database.
* **Image Loading:** Glide Library.
* **Local Storage:** SQLite (untuk fitur Favorit).
* **Arsitektur:** MVC Pattern sederhana.


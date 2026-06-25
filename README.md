# FINAL PROJECT GRAFIKA KOMPUTER

## Implementasi Algoritma Midpoint, Translasi, dan Liang-Barsky Menggunakan Java

### Anggota Kelompok

* Putri Nurnikmatus Suharnani (202410370110292)
* Nama 2
* Nama 3

---

## Deskripsi Program

Program ini dibuat untuk memenuhi tugas Final Project Mata Kuliah Grafika Komputer Semester Genap 2025/2026.

Program mengimplementasikan 3 materi yang telah dipelajari, yaitu:

1. Midpoint Line Algorithm (Linear)
2. Translasi (Transformasi)
3. Liang-Barsky (Clipping)

Program dibuat menggunakan bahasa pemrograman Java tanpa menggunakan library algoritma grafika sehingga seluruh perhitungan dilakukan secara manual sesuai teori yang dipelajari.

---

## Struktur Program

### 1. Midpoint Line Algorithm

#### Input

* Titik awal (x1, y1)
* Titik akhir (x2, y2)

#### Proses

* Menghitung koordinat titik-titik garis menggunakan algoritma Midpoint.

#### Output

* Koordinat yang menghubungkan titik awal dan titik akhir.

---

### 2. Translasi

#### Input

* Koordinat objek (x, y)
* Nilai translasi (Tx, Ty)

#### Proses

* Menghitung posisi baru objek menggunakan:

  x' = x + Tx

  y' = y + Ty

#### Output

* Koordinat baru setelah translasi.

---

### 3. Liang-Barsky Clipping

#### Input

* Window clipping (xmin, ymin, xmax, ymax)
* Titik awal garis (x1, y1)
* Titik akhir garis (x2, y2)

#### Proses

* Menghitung titik potong garis terhadap window menggunakan algoritma Liang-Barsky.

#### Output

* Titik clipping hasil pemotongan garis.

---

## Cara Menjalankan Program

1. Buka IDE Java (NetBeans, IntelliJ IDEA, atau Eclipse).
2. Buat project Java baru.
3. Tambahkan file `FinalProjectGrafika.java`.
4. Salin source code ke dalam file tersebut.
5. Jalankan program.

---

## Menu Program

### Menu 1 : Midpoint

Menghitung titik-titik garis berdasarkan titik awal dan titik akhir.

### Menu 2 : Translasi

Menghitung koordinat baru setelah objek ditranslasikan.

### Menu 3 : Liang-Barsky

Menghitung titik clipping garis terhadap window clipping.

### Menu 0 : Keluar

Mengakhiri program.

---

## Contoh Penggunaan

### Midpoint

Input:

x1 = 2

y1 = 2

x2 = 8

y2 = 5

Output:

Koordinat garis hasil algoritma midpoint.

---

### Translasi

Input:

x = 5

y = 4

Tx = 3

Ty = 2

Output:

(8, 6)

---

### Liang-Barsky

Input:

xmin = 0

ymin = 0

xmax = 10

ymax = 10

x1 = -5

y1 = 3

x2 = 15

y2 = 9

Output:

Titik clipping hasil perhitungan algoritma Liang-Barsky.

---

## Kesimpulan

Program berhasil mengimplementasikan tiga algoritma grafika komputer yaitu Midpoint, Translasi, dan Liang-Barsky. Setiap algoritma menerima input dari pengguna, melakukan proses perhitungan sesuai teori, dan menghasilkan output yang dapat digunakan untuk memahami konsep dasar grafika komputer.

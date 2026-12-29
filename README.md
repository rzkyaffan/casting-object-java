<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,50:203a43,100:2c5364&height=200&section=header&text=Java%20Object%20Casting&fontSize=42&fontColor=ffffff&fontAlignY=38&desc=Panduan%20Lengkap%20Upcasting,%20Downcasting,%20dan%20instanceof&descAlignY=60&descSize=16" alt="Java Object Casting Banner" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Badge" />
  <img src="https://img.shields.io/badge/Paradigm-OOP-blue?style=for-the-badge" alt="OOP Badge" />
  <img src="https://img.shields.io/badge/Topic-Type%20Casting-success?style=for-the-badge" alt="Topic Badge" />
</p>

---

## Daftar Isi

1. [Pengertian Object Casting](#1-pengertian-object-casting)
2. [Hierarki Class untuk Contoh](#2-hierarki-class-untuk-contoh)
3. [Upcasting](#3-upcasting)
4. [Downcasting](#4-downcasting)
5. [Risiko ClassCastException](#5-risiko-classcastexception)
6. [Validasi Aman dengan instanceof](#6-validasi-aman-dengan-instanceof)
7. [Pattern Matching untuk instanceof (Java 16+)](#7-pattern-matching-untuk-instanceof-java-16)
8. [Perbandingan Upcasting vs Downcasting](#8-perbandingan-upcasting-vs-downcasting)
9. [Program Lengkap](#9-program-lengkap)
10. [Best Practices](#10-best-practices)

---

## 1. Pengertian Object Casting

**Object Casting** (Reference Type Casting) adalah proses mengubah tipe referensi dari suatu objek menjadi tipe referensi lain yang masih berada dalam satu hierarki pewarisan (*inheritance*) atau implementasi *interface*.

Hal yang perlu dipahami:
* Casting **tidak mengubah objek asli** di dalam memori (heap).
* Casting hanya mengubah **sudut pandang (tipe referensi)** yang digunakan untuk mengakses objek tersebut.
* Casting hanya dapat dilakukan antar class yang memiliki hubungan *is-a* (parent dan child).

---

## 2. Hierarki Class untuk Contoh

Untuk mempermudah pemahaman, seluruh contoh dalam dokumentasi ini menggunakan struktur pewarisan berikut:

```java
class Hewan {
    public void makan() {
        System.out.println("Hewan sedang makan.");
    }
}

class Kucing extends Hewan {
    @Override
    public void makan() {
        System.out.println("Kucing sedang makan ikan.");
    }

    public void mengeong() {
        System.out.println("Meong!");
    }
}

class Anjing extends Hewan {
    @Override
    public void makan() {
        System.out.println("Anjing sedang makan tulang.");
    }

    public void menggonggong() {
        System.out.println("Guk guk!");
    }
}
```

---

## 3. Upcasting

**Upcasting** adalah proses mengonversi referensi dari tipe *subclass* (anak) ke tipe *superclass* (induk).

Karakteristik:
* Bersifat **implisit** (otomatis dilakukan oleh compiler Java tanpa perlu menuliskan operator casting).
* **Selalu aman** dan tidak pernah menyebabkan `ClassCastException`.
* Objek hanya dapat mengakses method dan properti yang didefinisikan pada *superclass*, tetapi jika method tersebut di-*override*, versi milik *subclass* yang akan dijalankan saat runtime (*polymorphism*).

Contoh:

```java
public class MainUpcasting {
    public static void main(String[] args) {
        // Upcasting secara implisit
        Hewan hewan = new Kucing();

        hewan.makan(); // Output: Kucing sedang makan ikan.

        // Baris di bawah akan error saat kompilasi karena referensi bertipe Hewan
        // hewan.mengeong();
    }
}
```

---

## 4. Downcasting

**Downcasting** adalah proses mengonversi referensi dari tipe *superclass* (induk) kembali ke tipe *subclass* (anak).

Karakteristik:
* Bersifat **eksplisit** (wajib menuliskan tipe target di dalam tanda kurung `()`).
* Digunakan ketika kita perlu mengakses method atau properti spesifik yang hanya ada di *subclass*.
* **Berisiko gagal** saat runtime jika objek asli di memori ternyata bukan instance dari *subclass* tujuan.

Contoh:

```java
public class MainDowncasting {
    public static void main(String[] args) {
        Hewan hewan = new Kucing(); // Upcasting terlebih dahulu

        // Downcasting secara eksplisit
        Kucing kucing = (Kucing) hewan;

        kucing.makan();    // Output: Kucing sedang makan ikan.
        kucing.mengeong(); // Output: Meong!
    }
}
```

---

## 5. Risiko ClassCastException

Jika downcasting dilakukan pada objek yang sebenarnya tidak sesuai dengan tipe target, kode tetap dapat dikompilasi tetapi akan menghasilkan error **`java.lang.ClassCastException`** saat program dijalankan.

Contoh kasus gagal:

```java
public class MainError {
    public static void main(String[] args) {
        // Objek asli di memori adalah Anjing
        Hewan hewan = new Anjing();

        // Kompilasi berhasil, tetapi ERROR saat runtime!
        // Exception in thread "main" java.lang.ClassCastException
        Kucing kucing = (Kucing) hewan;
        kucing.mengeong();
    }
}
```

---

## 6. Validasi Aman dengan instanceof

Untuk mencegah `ClassCastException`, selalu lakukan pengecekan tipe objek asli menggunakan operator **`instanceof`** sebelum melakukan downcasting.

Contoh:

```java
public class MainInstanceof {
    public static void main(String[] args) {
        Hewan hewan = new Anjing();

        if (hewan instanceof Kucing) {
            Kucing kucing = (Kucing) hewan;
            kucing.mengeong();
        } else if (hewan instanceof Anjing) {
            Anjing anjing = (Anjing) hewan;
            anjing.menggonggong(); // Output: Guk guk!
        }
    }
}
```

---

## 7. Pattern Matching untuk instanceof (Java 16+)

Sejak Java 16 (JEP 394), fitur *Pattern Matching for instanceof* memungkinkan pengecekan tipe sekaligus pendeklarasian variabel hasil casting dalam satu baris yang lebih ringkas.

Contoh:

```java
public class MainPatternMatching {
    public static void main(String[] args) {
        Hewan hewan = new Kucing();

        if (hewan instanceof Kucing kucing) {
            // Variabel 'kucing' langsung siap digunakan di dalam blok if
            kucing.mengeong(); // Output: Meong!
        } else if (hewan instanceof Anjing anjing) {
            anjing.menggonggong();
        }
    }
}
```

---

## 8. Perbandingan Upcasting vs Downcasting

| Aspek | Upcasting | Downcasting |
| :--- | :--- | :--- |
| **Arah Konversi** | Subclass ke Superclass | Superclass ke Subclass |
| **Penulisan** | Implisit (Otomatis) | Eksplisit (Manual dengan `(Tipe)`) |
| **Keamanan** | Selalu aman | Berisiko `ClassCastException` |
| **Akses Member** | Terbatas pada milik Superclass | Bisa mengakses member spesifik Subclass |
| **Kebutuhan `instanceof`** | Tidak perlu | Sangat disarankan |

---

## 9. Program Lengkap

Berikut adalah contoh program utuh yang dapat langsung disimpan sebagai `DemoCasting.java` dan dijalankan:

```java
class Hewan {
    public void makan() {
        System.out.println("Hewan sedang makan.");
    }
}

class Kucing extends Hewan {
    @Override
    public void makan() {
        System.out.println("Kucing sedang makan ikan.");
    }

    public void mengeong() {
        System.out.println("Meong!");
    }
}

class Anjing extends Hewan {
    @Override
    public void makan() {
        System.out.println("Anjing sedang makan tulang.");
    }

    public void menggonggong() {
        System.out.println("Guk guk!");
    }
}

public class DemoCasting {
    public static void suaraSpesifik(Hewan hewan) {
        if (hewan instanceof Kucing kucing) {
            kucing.mengeong();
        } else if (hewan instanceof Anjing anjing) {
            anjing.menggonggong();
        } else {
            System.out.println("Jenis hewan tidak memiliki suara spesifik.");
        }
    }

    public static void main(String[] args) {
        // 1. Upcasting
        Hewan h1 = new Kucing();
        Hewan h2 = new Anjing();

        h1.makan();
        h2.makan();

        // 2. Downcasting yang aman melalui method
        suaraSpesifik(h1);
        suaraSpesifik(h2);
    }
}
```

Output program:

```text
Kucing sedang makan ikan.
Anjing sedang makan tulang.
Meong!
Guk guk!
```

---

## 10. Best Practices

1. **Prioritaskan Polymorphism daripada Downcasting**: Jika suatu perilaku dimiliki oleh semua *subclass*, definisikan method tersebut di *superclass* atau *interface* lalu lakukan *override*. Terlalu sering melakukan downcasting biasanya menandakan desain OOP yang kurang optimal.
2. **Selalu Gunakan `instanceof`**: Jangan pernah melakukan downcasting secara langsung tanpa memvalidasi tipe objek asli terlebih dahulu.
3. **Gunakan Pattern Matching (Java 16+)**: Memanfaatkan `if (obj instanceof Tipe variabel)` membuat kode lebih bersih dan mengurangi risiko kesalahan ketik saat casting.
4. **Manfaatkan Koleksi Generics**: Saat menggunakan `ArrayList` atau `HashMap`, selalu tentukan tipe data secara eksplisit (misalnya `List<Hewan>`) untuk menghindari kebutuhan casting dari tipe `Object`.

---

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:2c5364,50:203a43,100:0f2027&height=100&section=footer" alt="Footer Banner" />
</p>
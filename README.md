# Assignment Day 3 – API Automation Testing dengan Katalon Studio

## 📌 Deskripsi

Project ini merupakan **assignment API Automation Testing** yang dibuat menggunakan **Katalon Studio** dengan memanfaatkan **Swagger Petstore API** ([https://petstore.swagger.io/](https://petstore.swagger.io/)).

Tujuan dari assignment ini adalah untuk melatih kemampuan peserta dalam melakukan pengujian API secara otomatis, khususnya pada proses **CRUD (Create, Read, Update, Delete)** data Pet, serta memastikan setiap endpoint berfungsi sesuai dengan yang diharapkan melalui validasi dan assertion.

---

## 🛠 Tools & Teknologi

* Katalon Studio
* Swagger Petstore API
* Groovy
* Git & GitHub

---

## 📋 Skenario Pengujian

### 1️⃣ Create Pet

* **Endpoint:** `POST /pet`
* Digunakan untuk menambahkan data pet baru ke dalam sistem
* Validasi:

  * Status code response
  * Response body (`id`, `category`, `name`, `tags`, `status`)
  * Data berhasil dibuat sesuai request

---

### 2️⃣ Get Pet by ID

* **Endpoint:** `GET /pet/{petId}`
* Digunakan untuk mengambil data pet berdasarkan ID yang telah dibuat
* Validasi:

  * Status code response
  * Data response sesuai dengan data hasil Create Pet
  * Tidak ada perbedaan antara request dan response

---

### 3️⃣ Update Pet

* **Endpoint:** `PUT /pet`
* Digunakan untuk memperbarui data pet yang sudah ada
* Validasi:

  * Status code response
  * Perubahan data (nama dan/atau status) berhasil diterapkan
  * Perubahan tercermin pada response body

---

### 4️⃣ Delete Pet

* **Endpoint:** `DELETE /pet/{petId}`
* Digunakan untuk menghapus data pet berdasarkan ID
* Validasi:

  * Status code response
  * Data pet berhasil dihapus
  * Data tidak dapat diakses kembali setelah proses delete

---

## ✅ Assertion

Setiap test case dilengkapi dengan assertion untuk memvalidasi:

* HTTP status code
* Response body sesuai dengan ekspektasi

---

## 📂 Struktur Project

* **Test Cases** – Berisi skenario pengujian API
* **Object Repository** – Berisi definisi request API
* **Test Suites** – Digunakan untuk menjalankan test case secara terstruktur

---

## 🚀 Version Control

Seluruh project dikelola menggunakan **Git** dan di-upload ke **GitHub** sebagai bagian dari proses submission assignment.

---

## 🧠 Kesimpulan

Melalui assignment ini, pengujian API berhasil dilakukan secara otomatis menggunakan Katalon Studio dengan pendekatan CRUD, validasi response yang lengkap, serta pengelolaan source code menggunakan GitHub.


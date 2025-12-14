Assignment Day 3 – API Automation Testing with Katalon Studio
📌 Overview

This project is an API automation testing assignment created using Katalon Studio.
The automation tests are implemented against the Swagger Petstore API (https://petstore.swagger.io/
) to validate CRUD (Create, Read, Update, Delete) operations on Pet data.

The purpose of this assignment is to practice building a complete API automation workflow, including request validation, response verification, and proper assertion handling.

🛠 Tools & Technology

Katalon Studio

Swagger Petstore API

Groovy

Git & GitHub

📋 Test Scenarios Covered
1️⃣ Create Pet

Endpoint: POST /pet

Create a new pet with predefined request body

Validate:

HTTP status code

Response body fields (id, category, name, tags, status)

2️⃣ Get Pet by ID

Endpoint: GET /pet/{petId}

Retrieve pet data using the ID created previously

Validate:

HTTP status code

Response data matches the created pet

No mismatch between request and response data

3️⃣ Update Pet

Endpoint: PUT /pet

Update existing pet information (name and/or status)

Validate:

HTTP status code

Updated fields reflected correctly in response

4️⃣ Delete Pet

Endpoint: DELETE /pet/{petId}

Delete pet data by ID

Validate:

HTTP status code

Pet data is no longer accessible after deletion

✅ Assertions

Each test case includes assertions to validate:

HTTP response status code

Response body content to ensure correctness of API behavior

📂 Project Structure

Test Cases – API test scenarios

Object Repository – API request definitions

Test Suites – Test execution grouping

🚀 Version Control

The entire Katalon project is managed using Git and uploaded to GitHub as part of the assignment submission.

🧠 Conclusion

This project demonstrates a complete API automation testing flow using Katalon Studio, covering CRUD operations with proper validation and assertions, and managed using GitHub for version control.

Kalau mau, aku bisa:

✔ Buatin versi lebih singkat

✔ Ubah ke bahasa Indonesia

✔ Tambahin cara menjalankan project

Tinggal bilang 👍

bahasa indonesia aja

Siap 👍
Ini README.md versi Bahasa Indonesia, rapi, formal, dan siap langsung di-upload ke GitHub.

Assignment Day 3 – API Automation Testing dengan Katalon Studio
📌 Deskripsi

Project ini merupakan assignment API Automation Testing yang dibuat menggunakan Katalon Studio dengan memanfaatkan Swagger Petstore API (https://petstore.swagger.io/
).

Tujuan dari assignment ini adalah untuk melatih kemampuan peserta dalam melakukan pengujian API secara otomatis, khususnya pada proses CRUD (Create, Read, Update, Delete) data Pet, serta memastikan setiap endpoint berfungsi sesuai dengan yang diharapkan melalui validasi dan assertion.

🛠 Tools & Teknologi

Katalon Studio

Swagger Petstore API

Groovy

Git & GitHub

📋 Skenario Pengujian
1️⃣ Create Pet

Endpoint: POST /pet

Digunakan untuk menambahkan data pet baru ke dalam sistem

Validasi:

Status code response

Response body (id, category, name, tags, status)

Data berhasil dibuat sesuai request

2️⃣ Get Pet by ID

Endpoint: GET /pet/{petId}

Digunakan untuk mengambil data pet berdasarkan ID yang telah dibuat

Validasi:

Status code response

Data response sesuai dengan data hasil Create Pet

Tidak ada perbedaan antara request dan response

3️⃣ Update Pet

Endpoint: PUT /pet

Digunakan untuk memperbarui data pet yang sudah ada

Validasi:

Status code response

Perubahan data (nama dan/atau status) berhasil diterapkan

Perubahan tercermin pada response body

4️⃣ Delete Pet

Endpoint: DELETE /pet/{petId}

Digunakan untuk menghapus data pet berdasarkan ID

Validasi:

Status code response

Data pet berhasil dihapus

Data tidak dapat diakses kembali setelah proses delete

✅ Assertion

Setiap test case dilengkapi dengan assertion untuk memvalidasi:

HTTP status code

Response body sesuai dengan ekspektasi

📂 Struktur Project

Test Cases – Berisi skenario pengujian API

Object Repository – Berisi definisi request API

Test Suites – Digunakan untuk menjalankan test case secara terstruktur

🚀 Version Control

Seluruh project dikelola menggunakan Git dan di-upload ke GitHub sebagai bagian dari proses submission assignment.

🧠 Kesimpulan

Melalui assignment ini, pengujian API berhasil dilakukan secara otomatis menggunakan Katalon Studio dengan pendekatan CRUD, validasi response yang lengkap, serta pengelolaan source code menggunakan GitHub.

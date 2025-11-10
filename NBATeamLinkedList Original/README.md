📝 Analisis Hasil Sorting dan Searching (Final Draft)

![alt text](image.png)

++Perbandingan Algoritma Sorting++

Berdasarkan tabel di atas, duel antara Merge Sort dan Quick Sort menghasilkan pemenang yang jelas, yaitu Merge Sort. Meskipun secara teori kompleksitas keduanya sama-sama $O(n \log n)$ dan sama-sama cepet, data uji coba menunjukkan Merge Sort konsisten mengalahkan Quick Sort di setiap level data (100, 200, dan 300).Misalnya, pada $N=300$, Merge Sort cuma butuh 2.8841 msec, sementara Quick Sort nyaris mencapai 4 msec (3.7801 msec). Kenapa Quick Sort kalah? Ini karena implementasi sorting dilakukan pada Linked List. Quick Sort sangat sensitif terhadap akses data secara acak (random access) untuk memilih pivot dan memindahkan elemen (swapping). Karena Linked List itu struktur data yang harus diakses secara sekuensial, overhead dan biaya operasi Quick Sort jadi membengkak. Sebaliknya, Merge Sort yang kerjanya cuma membagi dan menggabungkan (split dan merge) secara sekuensial, jadi lebih efektif dan efisien dalam lingkungan Linked List ini.

++Perbandingan Algoritma Searching++

Berdasarkan Tabel di atas, algoritma searching yang paling efektif dan efisien sangat bergantung pada kasus penggunaan. Secara angka murni, Binary Search jelas paling efisien secara operasional ($O(\log n)$), hanya butuh 0.0111 msec pada $N=300$ setelah data terurut. Namun, jika data awalnya acak, cost waktu untuk sorting (sekitar 2.88 msec) harus ditambahkan, membuat total waktu pencarian tunggal menjadi sangat mahal. Oleh karena itu, untuk satu kali pencarian, Linear Search lebih efektif karena total waktunya (sekitar 0.079 msec) jauh lebih murah, sebab tidak perlu membayar biaya pra-pemrosesan. Binary Search baru menjadi pilihan paling efisien jika diperlukan pencarian berulang kali pada dataset yang sama, karena biaya sorting yang tinggi hanya dibayar sekali dan akan teramortisir dengan cepat oleh kecepatan searching $O(\log n)$ berikutnya.
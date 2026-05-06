# Disk Access Scheduling Simulator

## 📝 Opis projektu
Aplikacja symulująca i wizualizująca działanie algorytmów planowania dostępu do dysku twardego (Disk Scheduling). Projekt powstał w ramach kursu Systemy Operacyjne na **Politechnice Wrocławskiej**.

Głównym celem programu jest analiza wydajności różnych strategii obsługi żądań wejścia/wyjścia (I/O) poprzez obliczanie całkowitego dystansu pokonywanego przez głowicę dysku.

## ✨ Zaimplementowane algorytmy
Aplikacja pozwala na przetestowanie i porównanie następujących algorytmów:
* **FCFS (First-Come, First-Served):** Podstawowa, prosta kolejka obsługująca żądania w kolejności ich nadejścia.
* **SSTF (Shortest Seek Time First):** Algorytm zachłanny, wybierający zawsze żądanie znajdujące się najbliżej aktualnego położenia głowicy.
* **SCAN (Algorytm windy):** Głowica porusza się w jednym kierunku do samego końca dysku, po czym odwraca kierunek, obsługując żądania po drodze.
* **C-SCAN (Circular SCAN):** Podobny do SCAN, z tą różnicą, że po dotarciu na koniec dysku głowica natychmiast wraca na początek, nie obsługując żądań w drodze powrotnej (zapewnia bardziej jednolity czas oczekiwania).

**Algorytmy systemów czasu rzeczywistego (Real-Time Scheduling):**
* **EDF (Earliest Deadline First):** Priorytetyzuje żądania na podstawie najkrótszego czasu do upłynięcia ich terminu wykonania (deadline). Minimalizuje ryzyko opóźnień procesów krytycznych czasowo.
* **FD-SCAN (Feasible Deadline SCAN):** Zaawansowany algorytm hybrydowy. Kieruje głowicę w stronę żądania z najwcześniejszym, możliwym do spełnienia terminem (feasible deadline), jednocześnie po drodze obsługując inne żądania w danym kierunku, o ile nie narusza to rygorystycznych ograniczeń czasowych.

## 🛠 Technologie i paradygmaty
* **Język:** Java
* **Struktury danych:** Użycie tablic, list (np. `ArrayList`) oraz odpowiednie sortowanie danych wejściowych w celu symulacji położenia cylindrów na dysku.
* **Paradygmaty:** Programowanie Obiektowe (OOP) – elastyczna struktura pozwalająca na łatwe dodawanie nowych algorytmów (wzorzec Strategii lub odpowiednie dziedziczenie).

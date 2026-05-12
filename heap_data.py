import pandas as pd

class Data:
    def __init__(self, id_data, nama):
        self.id = id_data
        self.nama = nama

    def __repr__(self):
        return f"({self.id}, {self.nama})"


min_heap = []

max_heap = []


def print_section(title):
    print(f"\n=== {title} ===")


# ================= MIN HEAP FUNCTIONS =================
def insert_min(heap, data):
    heap.append(data)
    index = len(heap) - 1

    # heapify-up
    while index > 0 and heap[(index - 1) // 2].id > heap[index].id:
        heap[index], heap[(index - 1) // 2] = \
            heap[(index - 1) // 2], heap[index]

        index = (index - 1) // 2


def delete_min(heap):
    if not heap:
        return None

    root = heap[0]

    # pindahkan elemen terakhir ke root
    heap[0] = heap[-1]
    heap.pop()

    # heapify-down
    index = 0

    while True:
        left = 2 * index + 1
        right = 2 * index + 2
        smallest = index

        if left < len(heap) and heap[left].id < heap[smallest].id:
            smallest = left

        if right < len(heap) and heap[right].id < heap[smallest].id:
            smallest = right

        if smallest != index:
            heap[index], heap[smallest] = \
                heap[smallest], heap[index]

            index = smallest
        else:
            break

    return root


# ================= MAX HEAP FUNCTIONS =================
def insert_max(heap, data):
    heap.append(data)
    index = len(heap) - 1

    # heapify-up
    while index > 0 and heap[(index - 1) // 2].id < heap[index].id:
        heap[index], heap[(index - 1) // 2] = \
            heap[(index - 1) // 2], heap[index]

        index = (index - 1) // 2


def delete_max(heap):
    if not heap:
        return None

    root = heap[0]

    heap[0] = heap[-1]
    heap.pop()

    index = 0

    while True:
        left = 2 * index + 1
        right = 2 * index + 2
        largest = index

        if left < len(heap) and heap[left].id > heap[largest].id:
            largest = left

        if right < len(heap) and heap[right].id > heap[largest].id:
            largest = right

        if largest != index:
            heap[index], heap[largest] = \
                heap[largest], heap[index]

            index = largest
        else:
            break

    return root


# ================= DISPLAY ASCENDING =================
def display_ascending(heap):
    print_section("ASCENDING DATA (MIN HEAP)")

    if not heap:
        print("Heap kosong!")
        return

    temp = heap.copy()

    while temp:
        data = delete_min(temp)
        print(f"ID: {data.id} | Nama: {data.nama}")


# ================= DISPLAY DESCENDING =================
def display_descending(heap):
    print_section("DESCENDING DATA (MAX HEAP)")

    if not heap:
        print("Heap kosong!")
        return

    temp = heap.copy()

    while temp:
        data = delete_max(temp)
        print(f"ID: {data.id} | Nama: {data.nama}")


# ================= LOAD EXCEL =================
def load_excel(filename):
    try:
        df = pd.read_excel(filename)

        for _, row in df.iterrows():
            id_data = int(row['id'])
            nama = row['nama']

            data = Data(id_data, nama)

            insert_min(min_heap, data)
            insert_max(max_heap, data)

        print_section("LOAD DATA")
        print("Data berhasil dimasukkan dari Excel!")

    except:
        print("Error membaca file Excel!")


# ================= INSERT DATA =================
def insert_data():
    id_data = int(input("Masukkan ID   : "))
    nama = input("Masukkan Nama : ")

    data = Data(id_data, nama)

    insert_min(min_heap, data)
    insert_max(max_heap, data)

    print_section("INSERT RESULT")
    print(f"Inserted Data : ({data.id}, {data.nama})")


# ================= DELETE MIN =================
def remove_min():
    data = delete_min(min_heap)

    print_section("DELETE MIN")

    if data:
        print(f"Deleted Data : ID {data.id} | Nama {data.nama}")
    else:
        print("Heap kosong!")


# ================= DELETE MAX =================
def remove_max():
    data = delete_max(max_heap)

    print_section("DELETE MAX")

    if data:
        print(f"Deleted Data : ID {data.id} | Nama {data.nama}")
    else:
        print("Heap kosong!")


# ================= MAIN PROGRAM =================
while True:
    print("\n=== MENU HEAP ===")
    print("1. Tambah Data")
    print("2. Tampilkan Ascending")
    print("3. Tampilkan Descending")
    print("4. Hapus Data Min Heap")
    print("5. Hapus Data Max Heap")
    print("6. Input Data dari Excel")
    print("7. Keluar")

    choice = input("Pilih menu: ")

    if choice == '1':
        insert_data()

    elif choice == '2':
        display_ascending(min_heap)

    elif choice == '3':
        display_descending(max_heap)

    elif choice == '4':
        remove_min()

    elif choice == '5':
        remove_max()

    elif choice == '6':
        filename = input("Masukkan nama file Excel: ")
        load_excel(filename)

    elif choice == '7':
        print("\nProgram selesai.")
        break

    else:
        print("Pilihan tidak valid!")
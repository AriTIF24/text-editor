//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Stack;
import java.util.Scanner;


class TextEditor {
    private String content;
    private final Stack<String> undoStack;
    private final Stack<String> redoStack;

    public TextEditor() {

        this.content = "";
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }


    public void write(String newText) {
        // Simpan state saat ini sebelum modifikasi
        undoStack.push(this.content);

        // Tambahkan teks baru (append)
        this.content += newText;

        // Setelah operasi penulisan baru, riwayat redo harus dikosongkan
        redoStack.clear();

        System.out.println("-> Teks berhasil ditambahkan.");
    }


    public void undo() {
        if (!undoStack.isEmpty()) {
            // Simpan state saat ini ke redoStack (sebelum di-undo)
            redoStack.push(this.content);

            // Ambil state sebelumnya dari undoStack
            this.content = undoStack.pop();

            System.out.println("-> Undo berhasil dilakukan. Konten kembali ke state sebelumnya.");
        } else {
            System.out.println("-> Tidak ada operasi yang dapat di-undo.");
        }
    }


    public void redo() {
        if (!redoStack.isEmpty()) {
            // Simpan state saat ini ke undoStack (sebelum di-redo)
            undoStack.push(this.content);

            // Ambil state yang dibatalkan dari redoStack
            this.content = redoStack.pop();

            System.out.println("-> Redo berhasil dilakukan. Konten kembali ke state terbaru yang dibatalkan.");
        } else {
            System.out.println("-> Tidak ada operasi yang dapat di-redo.");
        }
    }


    public void show() {
        System.out.println("\n--- ISI EDITOR TEKS SAAT INI ---");
        if (this.content.isEmpty()) {
            System.out.println("[Kosong]");
        } else {
            // Teks ditampilkan dalam tanda kutip untuk kejelasan
            System.out.println("\"" + this.content + "\"");
        }
        System.out.println("--------------------------------\n");
    }
}


public class TextEditorSimulation {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        System.out.println("==========================================");
        System.out.println("  SELAMAT DATANG DI SIMULASI EDITOR TEKS  ");
        System.out.println("==========================================");
        System.out.println("Gunakan perintah berikut:");
        System.out.println("  1. write [teks]  -> Menambahkan teks (Contoh: write Halo dunia)");
        System.out.println("  2. show          -> Menampilkan konten saat ini");
        System.out.println("  3. undo          -> Mengembalikan konten ke state sebelumnya");
        System.out.println("  4. redo          -> Memulihkan konten yang telah di-undo");
        System.out.println("  5. exit          -> Menghentikan simulasi");
        System.out.println("------------------------------------------");

        String input;
        boolean running = true;

        while (running) {
            System.out.print("Perintah > ");
            input = scanner.nextLine().trim();

            // Memisahkan perintah utama dari argumen (teks untuk 'write')
            String[] parts = input.split(" ", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "write":
                    if (parts.length > 1 && !parts[1].trim().isEmpty()) {
                        editor.write(parts[1]);
                    } else {
                        System.out.println("! Error: Perintah 'write' membutuhkan teks. Contoh: write Ini teks baru");
                    }
                    break;
                case "show":
                    editor.show();
                    break;
                case "undo":
                    editor.undo();
                    break;
                case "redo":
                    editor.redo();
                    break;
                case "exit":
                    running = false;
                    System.out.println("Simulasi Editor Teks dihentikan. Terima kasih!");
                    break;
                default:
                    System.out.println("! Error: Perintah tidak dikenal. Silakan coba lagi.");
            }
        }

        scanner.close();
    }
}

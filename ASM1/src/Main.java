
import exception.DuplicateCodeException;
import model.Copy;
import model.CopyStatus;
import model.Document;
import service.LibraryService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final LibraryService service = new LibraryService("data/library.dat");

    public static void main(String[] args) {

        int choice;

        do {

            showMenu();

            choice = readInt("Chon chuc nang: ");

            try {

                switch (choice) {

                    case 1:
                        addDocument();
                        break;

                    case 2:
                        updateDocument();
                        break;

                    case 3:
                        deleteDocument();
                        break;

                    case 4:
                        showDocuments(
                                new ArrayList<>(service.getAllDocuments()));
                        break;

                    case 5:
                        addCopy();
                        break;

                    case 6:
                        updateCopy();
                        break;

                    case 7:
                        deleteCopy();
                        break;

                    case 8:
                        showCopies();
                        break;

                    case 9:
                        searchDocuments();
                        break;

                    case 10:
                        showSortedDocuments();
                        break;

                    case 11:
                        showPagedDocuments();
                        break;

                    case 0:
                        service.saveToFile();
                        System.out.println("Da luu du lieu. Tam biet!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (DuplicateCodeException
                    | IllegalArgumentException e) {

                System.out.println("Thong bao: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Co loi xay ra: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void showMenu() {

        System.out.println("\n========== QUAN LY THU VIEN ==========");
        System.out.println("1. Them tai lieu");
        System.out.println("2. Sua tai lieu");
        System.out.println("3. Xoa tai lieu");
        System.out.println("4. Xem danh sach tai lieu");

        System.out.println("--------------------------------------");

        System.out.println("5. Them ban sao");
        System.out.println("6. Sua ban sao");
        System.out.println("7. Xoa ban sao");
        System.out.println("8. Xem ban sao theo tai lieu");

        System.out.println("--------------------------------------");

        System.out.println("9. Tim kiem tai lieu");
        System.out.println("10. Sap xep tai lieu theo ten");
        System.out.println("11. Phan trang tai lieu");

        System.out.println("0. Luu va thoat");
        System.out.println("======================================");
    }

    private static void addDocument()
            throws DuplicateCodeException {

        System.out.println("\n--- THEM TAI LIEU ---");

        String id = readText("Ma tai lieu: ");
        String title = readText("Ten tai lieu: ");
        String author = readText("Tac gia: ");
        String category = readText("The loai: ");

        Document document = new Document(
                id, title, author, category);

        service.addDocument(document);

        System.out.println("Them tai lieu thanh cong!");
    }

    private static void updateDocument() {

        System.out.println("\n--- SUA TAI LIEU ---");

        String id = readText("Nhap ma tai lieu can sua: ");
        String title = readText("Ten moi: ");
        String author = readText("Tac gia moi: ");
        String category = readText("The loai moi: ");

        service.updateDocument(
                id, title, author, category);

        System.out.println("Cap nhat thanh cong!");
    }

    private static void deleteDocument() {

        String id = readText("Nhap ma tai lieu can xoa: ");

        service.deleteDocument(id);

        System.out.println("Xoa tai lieu thanh cong!");
    }

    private static void addCopy()
            throws DuplicateCodeException {

        System.out.println("\n--- THEM BAN SAO ---");

        String documentId = readText("Ma tai lieu: ");
        String copyId = readText("Ma ban sao: ");

        CopyStatus status = readStatus();

        String note = readText("Ghi chu: ");

        Copy copy = new Copy(copyId, status, note);

        service.addCopy(documentId, copy);

        System.out.println("Them ban sao thanh cong!");
    }

    private static void updateCopy() {

        System.out.println("\n--- SUA BAN SAO ---");

        String documentId = readText("Ma tai lieu: ");
        String copyId = readText("Ma ban sao can sua: ");

        CopyStatus status = readStatus();

        String note = readText("Ghi chu moi: ");

        service.updateCopy(
                documentId, copyId, status, note);

        System.out.println("Cap nhat ban sao thanh cong!");
    }

    private static void deleteCopy() {

        String documentId = readText("Ma tai lieu: ");
        String copyId = readText("Ma ban sao can xoa: ");

        service.deleteCopy(documentId, copyId);

        System.out.println("Xoa ban sao thanh cong!");
    }

    private static void showCopies() {

        String documentId = readText("Nhap ma tai lieu: ");

        List<Copy> copies = service.getCopies(documentId);

        System.out.println("\nMA BAN SAO   | TRANG THAI   | GHI CHU");
        System.out.println("-----------------------------------------------");

        if (copies.isEmpty()) {

            System.out.println("Tai lieu chua co ban sao.");

        } else {

            for (Copy copy : copies) {
                System.out.println(copy);
            }
        }
    }

    private static void searchDocuments() {

        String keyword = readText(
                "Nhap ma, ten hoac tac gia can tim: ");

        List<Document> result = service.searchDocuments(keyword);

        showDocuments(result);
    }

    private static void showSortedDocuments() {

        List<Document> result = service.sortByTitle();

        showDocuments(result);
    }

    private static void showPagedDocuments() {

        List<Document> all = new ArrayList<>(
                service.getAllDocuments());

        int pageSize = 3;

        if (all.isEmpty()) {

            System.out.println("Chua co tai lieu.");

            return;
        }

        int totalPages = (int) Math.ceil(
                (double) all.size() / pageSize);

        int page = readInt(
                "Nhap trang (1-" + totalPages + "): ");

        if (page < 1 || page > totalPages) {

            System.out.println("So trang khong hop le!");

            return;
        }

        int fromIndex = (page - 1) * pageSize;

        int toIndex = Math.min(
                fromIndex + pageSize,
                all.size());

        System.out.println(
                "Trang " + page + "/" + totalPages);

        showDocuments(all.subList(fromIndex, toIndex));
    }

    private static void showDocuments(
            List<Document> documents) {

        System.out.println(
                "\nMA TAI LIEU  | TEN TAI LIEU             | TAC GIA              | THE LOAI        | SO BAN SAO");

        System.out.println(
                "-----------------------------------------------------------------------------------------------");

        if (documents.isEmpty()) {

            System.out.println("Khong co du lieu.");

            return;
        }

        for (Document document : documents) {

            System.out.println(document);
        }
    }

    private static CopyStatus readStatus() {

        System.out.println("Trang thai ban sao:");
        System.out.println("1. Con tot");
        System.out.println("2. Hu hong");
        System.out.println("3. Mat");

        int choice = readInt("Chon trang thai: ");

        switch (choice) {

            case 1:
                return CopyStatus.GOOD;

            case 2:
                return CopyStatus.DAMAGED;

            case 3:
                return CopyStatus.LOST;

            default:
                throw new IllegalArgumentException(
                        "Trang thai khong hop le!");
        }
    }

    private static String readText(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {

                return value;
            }

            System.out.println(
                    "Khong duoc de trong. Vui long nhap lai!");
        }
    }

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            try {

                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Vui long nhap mot so nguyen!");
            }
        }
    }
}

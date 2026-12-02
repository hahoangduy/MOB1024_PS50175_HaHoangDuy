package Lab4.bai4.service;

import Lab4.bai4.exception.EmptyListException;
import java.util.ArrayList;
import java.util.List;

public class GenericManager<T> {
    private List<T> list = new ArrayList<>();

    public void add(T item) {
        list.add(item);
    }

    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (T item : list) {
            System.out.println(item);
        }
    }

    public T getFirst() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("Loi: Danh sach dang rong, khong the lay phan tu dau tien!");
        }
        return list.get(0);
    }

    public T getLast() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("Loi: Danh sach dang rong, khong the lay phan tu cuoi cung!");
        }
        return list.get(list.size() - 1);
    }
}

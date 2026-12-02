package Lab4.bai3.service;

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

    public int size() {
        return list.size();
    }
}

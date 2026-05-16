package main.utils;

import java.util.ArrayList;
import java.util.List;

public class DataManager<T> {
    private List<T> data;

    public DataManager() {
        this.data = new ArrayList<>();
    }

    public void add(T item) { data.add(item); }
    public void remove(T item) { data.remove(item); }
    public List<T> getAll() { return new ArrayList<>(data); }
}

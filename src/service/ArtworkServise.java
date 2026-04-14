package service;
import model.*;
import java.util.ArrayList;

public class ArtworkServise {

    private ArrayList<Artwork> list = service.FileStorage.load();

    public void add(Artwork a) {
        list.add(a);
        service.FileStorage.save(list);
    }

    public ArrayList<Artwork> getAll() {
        return list;
    }

    public void delete(int id) {
        list.removeIf(a -> a.getId() == id);
        service.FileStorage.save(list);
    }

    public Artwork find(int id) {
        for (Artwork a : list) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    public void update(int id, String t, String ar, String d, String l) {
        Artwork a = find(id);
        if (a != null) {
            a.setTitle(t);
            a.setArtist(ar);
            a.setDate(d);
            a.setLocation(l);
            service.FileStorage.save(list);
        }
    }

    public void exportData() {
        service.FileStorage.exportCSV(list);
    }

    public void importData() {
        list = service.FileStorage.importCSV();
        service.FileStorage.save(list);
    }
}
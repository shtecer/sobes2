import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}

public static List<List<String>>distributeBooks(List<String>books){
    Collections.sort(books);

    List<List<String>>shelves = new ArrayList<>();

    int shelvesCount = 5;
    int totalBooks = books.size();
    int booksPerShelf = totalBooks / shelvesCount;
    int extraBooks = totalBooks % shelvesCount;
    int index = 0;

    for (int i = 0; i < shelvesCount; i++) {
        int currentShelfSize = booksPerShelf;
        if (i < extraBooks){
            currentShelfSize++;
        }
        List<String>shelf = new ArrayList<>();

        for (int j = 0; j < currentShelfSize; j++) {
            shelf.add(books.get(index));
            index++;
            }
        shelves.add(shelf);
    }
    return shelves;
}
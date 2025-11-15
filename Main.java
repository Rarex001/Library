package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            File file = new File("src/main/resources/book.json");

            // READ JSON FILE → Library object
            Library library = mapper.readValue(file, Library.class);

            // ADD a new book

            library.addBook(new Book("Dune", "Frank Herbert", 1965));
            library.removeBookByTitle("Dune");

            library.setBookcount(library.getBookcount());
            // library.listBooks();
            library.printBooksByTitle("dune");
            // WRITE entire library to JSON file once
            mapper.writeValue(file, library);

            System.out.println("Library updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

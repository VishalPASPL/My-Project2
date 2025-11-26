package com.tempdata;

import com.grpc.Author;
import com.grpc.Book;
import java.util.ArrayList;
import java.util.List;

public class TempDB {

    public static List<Author> getAuthorsFromTempDb() {
        return new ArrayList<Author>() {
            {
                add(Author.newBuilder().setAuthorId(1).setBookId(1).setFirstName("Vishal").setLastName("Patil").setGender("male").build());
                add(Author.newBuilder().setAuthorId(2).setFirstName("Chetan").setLastName("Yerpude").setGender("male").build());
                add(Author.newBuilder().setAuthorId(3).setFirstName("Shubham").setLastName("Diddi").setGender("male").build());
                add(Author.newBuilder().setAuthorId(4).setFirstName("Bhaskar").setLastName("Chauhan").setGender("male").build());
            }
        };
    }

    public static List<Book> getBooksFromTempDb() {
        return new ArrayList<Book>() {
            {
                add(Book.newBuilder().setBookId(1).setAuthorId(1).setTitle("Wings of Fire").setPrice(123.3f).setPages(100).build());
                add(Book.newBuilder().setBookId(2).setAuthorId(1).setTitle("Ignited Minds").setPrice(223.3f).setPages(150).build());
                add(Book.newBuilder().setBookId(3).setAuthorId(2).setTitle("Hamlet").setPrice(723.3f).setPages(250).build());
                add(Book.newBuilder().setBookId(4).setAuthorId(3).setTitle("Learning How to Fly").setPrice(423.3f).setPages(350).build());
                add(Book.newBuilder().setBookId(5).setAuthorId(3).setTitle("Malgudi Days").setPrice(523.3f).setPages(450).build());
                add(Book.newBuilder().setBookId(6).setAuthorId(4).setTitle("Mahabharata").setPrice(623.3f).setPages(550).build());
            }
        };
    }
}

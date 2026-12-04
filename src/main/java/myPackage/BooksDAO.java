
package myPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BooksDAO {
    List<Books> booksList = new ArrayList<>();

    public List<Books> getAllBooks() throws Exception {
        booksList.clear();

        String query = "SELECT * FROM `books`";

        Connection conn = ConnectionDB.connectDB();
        Statement statement = conn.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String author = resultSet.getString("author");
            String name = resultSet.getString("name");
            int year = resultSet.getInt("year");
            String newOrNo = resultSet.getString("neworno");
            String genre = resultSet.getString("genre");
            int price =resultSet.getInt("price");

            Books book = new Books(id, author, name, year, newOrNo,genre,price);
            booksList.add(book);
        }

        resultSet.close();
        statement.close();

        return booksList;
    }

    public String print() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < booksList.size(); i++) {
            Books book = booksList.get(i);
            sb.append(book.toString()).append("\n");
        }
        return sb.toString();
    }
}
package model;

/**
 * Lightweight helper class kept in the `model` package to avoid servlet API
 * dependencies in this exercise. If you plan to deploy this as a real
 * servlet, restore the javax.servlet.* imports, extend HttpServlet and add
 * the @WebServlet annotation, and place the file in the proper servlet
 * package/path.
 */
public class LibraryServlet {
    /**
     * Minimal replacement for servlet behaviour used in demos/tests.
     * Returns a confirmation string for the given book title.
     */
    public String addBook(String title) {
        if (title == null) title = "(no title)";
        return "Book added: " + title;
    }
}


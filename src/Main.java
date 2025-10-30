public class Main {
    public static void main(String[] args) {

        Author author1 = new Author("Sergey", "Sergeev");
        Author author2 = new Author("Ivan", "Ivanov");

        Book book1 = new Book("Name1", author1, 1111);
        Book book2 = new Book("Name2", author2, 2222);

        book1.setYear(1112);

    }
}
package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   INICIO DE PRUEBA DE SISTEMA: BIBLIOTECA");
        System.out.println("===========================================\n");

        System.out.println("--- 1. Creación de la Biblioteca y Libros ---");
        Librery myLibrary = new Librery();

        Book b1 = new Book("El Quijote", "ISBN-001", "Cervantes", 1605);
        Book b2 = new Book("Harry Potter", "ISBN-002", "J.K. Rowling", 1997);
        Book b3 = new Book("Clean Code", "ISBN-003", "Robert C. Martin", 2008);
        Book b4 = new Book("Java A fondo", "ISBN-004", "Pablo A. Sznajdleder", 2018);

        myLibrary.addBook(b1);
        myLibrary.addBook(b2);
        myLibrary.addBook(b3);
        myLibrary.addBook(b4);

        myLibrary.getStatistics(); 

        System.out.println("\n--- 2. Pruebas de Búsqueda ---");
        
        System.out.println(">> Buscando ISBN-003:");
        Book encontrado = myLibrary.findBookByIsbn("ISBN-003");
        if (encontrado != null) System.out.println("   Encontrado: " + encontrado.getTitle());
        else System.out.println("   No encontrado.");

        System.out.println(">> Buscando autor 'Rowling':");
        Book[] resultadosAutor = myLibrary.findBooksByAuthor("Rowling");
        printSearchResults(resultadosAutor);

        System.out.println("\n--- 3. Préstamos y Validaciones ---");
        
        System.out.println(">> Prestando 'El Quijote' a Juan:");
        // Ahora pasamos los parámetros requeridos
        b1.lend("Juan Pérez", "27/10/2023");
        
        System.out.println(">> Intentando prestar 'El Quijote' otra vez (debe fallar):");
        b1.lend("Maria Garcia", "28/10/2023"); 

        System.out.println("\n--- 4. Prueba de Deshacer (Undo/Stack) ---");
        
        System.out.println(">> Prestando 'Harry Potter' a la persona equivocada:");
        b2.lend("Usuario Incorrecto", "29/10/2023");
        b2.showLastLoanInfo();

        System.out.println(">> ¡Ups! Error detectado. Deshaciendo...");
        b2.undoLastLoan();
        
        System.out.println(">> Estado de 'Harry Potter' tras deshacer (true=disp): " + b2.isAvailable());

        System.out.println(">> Prestando al usuario correcto:");
        b2.lend("Usuario Correcto", "30/10/2023");

        System.out.println("\n--- 5. Eliminación de Libros ---");
        
        System.out.println(">> Eliminando 'Clean Code' (ISBN-003)...");
        myLibrary.removeBook("ISBN-003");

        System.out.println(">> Intentando buscar 'Clean Code' ahora:");
        Book borrado = myLibrary.findBookByIsbn("ISBN-003");
        if (borrado == null) System.out.println("   Confirmado: El libro ya no existe.");

        System.out.println("\n--- 6. Resumen Final del Sistema ---");
        myLibrary.getStatistics(); 
        

        System.out.println("\n===========================================");
        System.out.println("       FIN DE LA PRUEBA DE SISTEMA");
        System.out.println("===========================================");
    }

    private static void printSearchResults(Book[] books) {
        if (books == null || books.length == 0) {
            System.out.println("   [!] No se encontraron resultados.");
        } else {
            for (Book b : books) {
                if (b != null) {
                    System.out.println("   -> " + b.getTitle() + " (" + b.getAuthor() + ")");
                }
            }
        }
    }
}
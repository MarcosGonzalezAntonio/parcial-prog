package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   INICIO DE PRUEBA DE SISTEMA: BIBLIOTECA");
        System.out.println("===========================================\n");

        // ---------------------------------------------------------------
        // CASO 1: CREACIÓN E INICIALIZACIÓN
        // ---------------------------------------------------------------
        System.out.println("--- 1. Creación de la Biblioteca y Libros ---");
        // Usamos 'myLibrary' para mantener la consistencia en inglés
        Librery myLibrary = new Librery();

        Book b1 = new Book("El Quijote", "ISBN-001", "Cervantes", 1605);
        Book b2 = new Book("Harry Potter", "ISBN-002", "J.K. Rowling", 1997);
        Book b3 = new Book("Clean Code", "ISBN-003", "Robert C. Martin", 2008);
        Book b4 = new Book("Java A fondo", "ISBN-004", "Pablo A. Sznajdleder", 2018);

        // Agregamos los libros
        myLibrary.addBook(b1);
        myLibrary.addBook(b2);
        myLibrary.addBook(b3);
        myLibrary.addBook(b4);

        // Verificamos estadísticas iniciales
        myLibrary.getStatistics(); 


        // ---------------------------------------------------------------
        // CASO 2: BÚSQUEDAS
        // ---------------------------------------------------------------
        System.out.println("\n--- 2. Pruebas de Búsqueda ---");
        
        // 2.1 Búsqueda por ISBN
        System.out.println(">> Buscando ISBN-003:");
        Book encontrado = myLibrary.findBookByIsbn("ISBN-003");
        if (encontrado != null) System.out.println("   Encontrado: " + encontrado.getTitle());
        else System.out.println("   No encontrado.");

        // 2.2 Búsqueda por Autor
        System.out.println(">> Buscando autor 'Rowling':");
        Book[] resultadosAutor = myLibrary.findBooksByAuthor("Rowling");
        printSearchResults(resultadosAutor);


        // ---------------------------------------------------------------
        // CASO 3: PRÉSTAMOS
        // ---------------------------------------------------------------
        System.out.println("\n--- 3. Préstamos y Validaciones ---");
        
        System.out.println(">> Prestando 'El Quijote' a Juan:");
        b1.lend();
        
        System.out.println(">> Intentando prestar 'El Quijote' otra vez (debe fallar):");
        b1.lend(); 


        // ---------------------------------------------------------------
        // CASO 4: USO DE LA PILA (STACK) - DESHACER
        // ---------------------------------------------------------------
        System.out.println("\n--- 4. Prueba de Deshacer (Undo/Stack) ---");
        
        System.out.println(">> Prestando 'Harry Potter' a la persona equivocada:");
        b2.lend();
        b2.showLastLoanInfo();

        System.out.println(">> ¡Ups! Error detectado. Deshaciendo...");
        b2.undoLastLoan();
        
        System.out.println(">> Estado de 'Harry Potter' tras deshacer (true=disp): " + b2.isAvailable());

        System.out.println(">> Prestando al usuario correcto:");
        b2.lend();


        // ---------------------------------------------------------------
        // CASO 5: ELIMINACIÓN DE LIBROS
        // ---------------------------------------------------------------
        System.out.println("\n--- 5. Eliminación de Libros ---");
        
        System.out.println(">> Eliminando 'Clean Code' (ISBN-003)...");
        myLibrary.removeBook("ISBN-003");

        System.out.println(">> Intentando buscar 'Clean Code' ahora:");
        Book borrado = myLibrary.findBookByIsbn("ISBN-003");
        if (borrado == null) System.out.println("   Confirmado: El libro ya no existe.");


       
        System.out.println("\n--- 6. Resumen Final del Sistema ---");
        myLibrary.getStatistics(); 
        myLibrary.getLoanedBooks();

        System.out.println("\n===========================================");
        System.out.println("       FIN DE LA PRUEBA DE SISTEMA");
        System.out.println("===========================================");
    }

    private static void printSearchResults(Book[] resultadosAutor) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'printSearchResults'");
    }
}

 

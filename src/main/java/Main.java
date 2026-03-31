public class Main {
    public static void main(String[] args){
        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        Directory images = new Directory("images");
        Directory notes = new Directory("notes");
        Directory privateDocs = new Directory("private_docs");

        root.add(docs);
        root.add(images);
        root.add(notes);
        docs.add(privateDocs);

        docs.add(new File("document.txt", 1));
        docs.add(new File("assignment.docx", 2));

        images.add(new File("cat.png", 3));
        images.add(new File("dog.jpg", 4));

        notes.add(new File("Note1.txt", 1));
        notes.add(new File("Note2.txt",1));

        privateDocs.add(new File("document2.txt",1));

        System.out.println(" ");
        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.println("Total size: " + sizeVisitor.getTotalSize() + " MB");

        System.out.println(" ");
        SearchVisitor searchVisitor = new SearchVisitor(".txt");
        root.accept(searchVisitor);
        System.out.println("Found: \n" + searchVisitor.getResult());
    }
}

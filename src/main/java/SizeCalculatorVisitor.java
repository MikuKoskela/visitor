public class SizeCalculatorVisitor implements FileSystemVisitor {
    private int totalSize;

    public int getTotalSize(){
        return totalSize;
    }

    public void addToSize(int size){
        totalSize += size;
    }

    @Override
    public void visit(File file){
        totalSize += file.getSize();
    }

    @Override
    public void visit(Directory dir){
        for (FileSystemElement e : dir.getChildren()) {
            e.accept(this);
        }

    }
}

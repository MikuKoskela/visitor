public class File implements FileSystemElement{
    private String name;
    private int size;

    public File(String name, int size){
        this.name = name;
        this.size= size;
    }

    @Override
    public void accept(SizeCalculatorVisitor visitor){
        visitor.visit(this);
    }
    @Override
    public void accept(SearchVisitor visitor){
        visitor.visit(this);
    }
    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }
}

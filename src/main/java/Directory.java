import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemElement {
    private String name;
    private List<FileSystemElement> storage = new ArrayList<>();

    public Directory(String name){
        this.name = name;
    }

    public void add(FileSystemElement e){
        storage.add(e);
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

    public List<FileSystemElement> getChildren(){
        return storage;
    }
}

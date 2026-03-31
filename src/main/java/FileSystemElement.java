public interface FileSystemElement {

    public void accept(SizeCalculatorVisitor visitor);
    public void accept(SearchVisitor visitor);
}

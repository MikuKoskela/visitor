public class SearchVisitor implements FileSystemVisitor{
    public String result = "";
    public String searchCrit;
    private int depth = 0;
    public SearchVisitor(String searchCrit){
        this.searchCrit = searchCrit;
    }

    public String getResult(){
        return result;
    }

    private String indent() {
        return "    ".repeat(depth);
    }

    @Override
    public void visit(File file){
        if(file.getName().contains(searchCrit)){
            result += indent() + file.getName() + "\n";
        }
    };

    @Override
    public void visit(Directory dir) {

        if (directoryContainsMatches(dir)) {
            result += indent() + dir.getName() + "\n";
        }
        depth++;
        // Visit all children recursively
            for (FileSystemElement element : dir.getChildren()) {
                element.accept(this);
            };
            depth--;
        }

    private boolean directoryContainsMatches(Directory dir){
        // Check Children
        for (FileSystemElement element : dir.getChildren()){
           // if a file
            if (element instanceof File file){
                // if matches search
                if (file.getName().contains(searchCrit)){
                    return true;
                }
            } // if a directory
            if (element instanceof Directory subDir){
                // search inside the subdirectory
                if (directoryContainsMatches(subDir)){
                    return true;
                }
            }
        }
        return false;
    }


}

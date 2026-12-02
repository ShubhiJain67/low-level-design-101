package projects.filesystem.models;

public class File extends  IFileSystemComponent {
    private String content;

    public File(String name, IFileSystemComponent parent){
        super(name, parent);
        this.content = "";
    }

    public String getContent(){
        return this.content;
    }

    public void setContent(String newContent){
        this.content = newContent;
    }

    public boolean hasContent(){
        return !this.content.isEmpty();
    }

    @Override
    public boolean addSubComponent(IFileSystemComponent component){
        throw new UnsupportedOperationException("File cannot add any other compoent in it");
    }

    @Override
    public void view(int level){
        System.err.println(" ".repeat(level) + "-> " + this.getName() + " : " + this.content);
    }

    @Override
    public boolean canSupportSubComponents(){
        return false;
    }
}

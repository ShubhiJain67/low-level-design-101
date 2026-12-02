package projects.filesystem.models;

public abstract class IFileSystemComponent {
    private String name;
    private IFileSystemComponent parent;

    public IFileSystemComponent(String name, IFileSystemComponent parent){
        this.name = name;
        this.parent = parent;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String newName) {
        this.name = newName;
    }

    public void setParent(IFileSystemComponent newParent) {
        this.parent = newParent;
    }
    public IFileSystemComponent getParent() {
        return this.parent;
    }

    abstract public void view(int level);
    abstract public boolean addSubComponent(IFileSystemComponent component);
    abstract public boolean canSupportSubComponents();
}

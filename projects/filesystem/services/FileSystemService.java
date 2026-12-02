package projects.filesystem.services;

import projects.filesystem.models.*;

public class FileSystemService {
    private final Folder ROOT;

    public FileSystemService() {
        this.ROOT = new Folder("root", null);
    }

    public void addFolder(String path, String name){
        IFileSystemComponent parent = this.getComponent(path);
        if(parent == null || !parent.canSupportSubComponents()){
            System.err.println("Can only add a folder within a component which supports sub components");
            return;
        }
        Folder newFolder = new Folder(name, parent);
        parent.addSubComponent(newFolder);
    }

    public void addFile(String path, String name){
        IFileSystemComponent parent = this.getComponent(path);
        if(parent == null || !parent.canSupportSubComponents()){
            System.err.println("Can only add a folder within a folder");
            return;
        }
        File newFile = new File(name, parent);
        parent.addSubComponent(newFile);
    }

    public void rename(String componentPath, String newName){
        IFileSystemComponent component = this.getComponent(componentPath);
        if(component == null){
            System.err.println("No component found at this path");
            return;
        }
        if(component == this.ROOT){
            System.err.println("Cannot rename the root folder");
            return;
        }
        IFileSystemComponent parent = component.getParent();
        if(parent == null){
            System.err.println("[INVALID HIERARCHY] Component has no parent folder.");
            return;
        }
        if(!parent.canSupportSubComponents()){
            System.err.println("[INVALID HIERARCHY] Parent of teh component cannot support sub components.");
            return;
        }
        Folder parentFolder = (Folder)parent;
        if(parentFolder.hasSubComponent(newName)){
            System.err.println("Path already has a sub component with name "+ newName + " so cannot be renamed to it");
            return;
        }
        parentFolder.removeSubComponent(component.getName());
        component.setName(newName);
        parentFolder.addSubComponent(component);
    }

    public void delete(String componentPath){
        IFileSystemComponent component = this.getComponent(componentPath);
        if(component == null){
            System.err.println("No component found at this path");
            return;
        }
        if(component == this.ROOT){
            System.err.println("Cannot delete the root folder");
            return;
        }
        IFileSystemComponent parent = component.getParent();
        if(parent == null){
            System.err.println("[INVALID HIERARCHY] Component has no parent folder.");
            return;
        }
        if(!parent.canSupportSubComponents()){
            System.err.println("[INVALID HIERARCHY] Parent of teh component cannot support sub components.");
            return;
        }
        Folder parentFolder = (Folder)parent;
        parentFolder.removeSubComponent(component.getName());
    }

    public void view(String path){
        IFileSystemComponent component = this.getComponent(path);
        if(component == null){
            System.err.println("No component found at this path");
            return;
        }
        component.view(0);
    }

    public void updateFile(String path, String newContent){
        IFileSystemComponent component = this.getComponent(path);
        if(component == null){
            System.err.println("No component found at this path");
            return;
        }
        if(!(component instanceof File)){
            System.err.println("This component is not a file");
            return;
        }
        File componentFile = (File)component;
        componentFile.setContent(newContent);
    }

    private IFileSystemComponent getComponent(String path){
        String[] parts = path.split("/");
        IFileSystemComponent current = this.ROOT;
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if(part.isEmpty()){
                continue;
            }
            if(!current.canSupportSubComponents() && i != parts.length - 1){
                System.err.println("A non sub component supported cannot be in middle of path");
                return null;
            }
            Folder currentFolder = (Folder)current;
            current = currentFolder.getSubComponent(part);
        }
        return current;
    }
}

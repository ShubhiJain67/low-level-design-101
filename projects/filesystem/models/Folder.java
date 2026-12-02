package projects.filesystem.models;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Folder extends IFileSystemComponent {
    private final Map<String, IFileSystemComponent> subComponents;

    public Folder(String name, IFileSystemComponent parent){
        super(name, parent);
        this.subComponents = new HashMap<>();
    }

    public List<IFileSystemComponent> getSubComponents(){
        List<IFileSystemComponent> subComponentsList = (List<IFileSystemComponent>)this.subComponents.values();
        return Collections.unmodifiableList(subComponentsList);
    }


    public boolean hasSubComponents(){
        return !this.subComponents.isEmpty();
    }

    public boolean hasSubComponent(String componentName){
        return !this.subComponents.containsKey(componentName);
    }

    public boolean canAddSubComponent(String name){
        return !this.subComponents.containsKey(name);
    }

    public IFileSystemComponent getSubComponent(String name){
        return this.subComponents.getOrDefault(name, null);
    }

    public IFileSystemComponent removeSubComponent(String componentName){
        if(this.subComponents.containsKey(componentName)){
            IFileSystemComponent component = this.subComponents.get(componentName);
            this.subComponents.remove(componentName);
            return component;
        }
        return null;
    }

    @Override
    public boolean addSubComponent(IFileSystemComponent component){
        if(!this.canAddSubComponent(component.getName())){
            return false;
        }
        this.subComponents.put(component.getName(), component);
        return true;
    }

    @Override
    public void view(int level){
        System.err.println(" ".repeat(level) + "-> " + this.getName() + " : ");
        for (IFileSystemComponent elem : this.subComponents.values()) {
            elem.view(level+1);
        }
    }

    @Override
    public boolean canSupportSubComponents(){
        return true;
    }
}

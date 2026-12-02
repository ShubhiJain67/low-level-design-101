package projects.filesystem;

import projects.filesystem.services.FileSystemService;

public class Main {
    public static void main(String[] args) {
        FileSystemService service = new FileSystemService();
        service.addFolder("/", "Folder1");
        service.addFile("/", "File1");
        service.addFile("/Folder1", "File11");
        service.addFile("/File1", "File12");
        service.view("/");
    }
}

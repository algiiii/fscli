package business.fileSystemStructure;

public class File extends FSObject implements FileInterface {
    //estensione

    private String extension;


    public File(String name, Directory parent, String extension) {
        super(name, parent);
        this.extension = extension;

    }


    @Override
    public String getFileName() {
        return super.getName();
    }

    @Override
    public void setFileName(String newName) {
        super.setName(newName);
    }

    @Override
    public void setExtension(String newExtension) {
        this.extension = newExtension;
    }

    @Override
    public String getExtension() {
        return this.extension;
    }
}

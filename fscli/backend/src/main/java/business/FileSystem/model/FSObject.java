package business.FileSystem.model;
/*
 *oggetto astratto che uso per mettere in relazione un Inode e il nome della directory/file.
 *
 */


public abstract class FSObject {
    private String name;

    public FSObject(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract <T> T accept(FsVisitor<T> visitor);

}


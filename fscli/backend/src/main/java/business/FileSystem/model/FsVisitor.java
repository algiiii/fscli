package business.FileSystem.model;

public interface FsVisitor<T> {
    T visit(File file);

    T visit(Directory directory);

    T visit(SoftLink softLink);
}

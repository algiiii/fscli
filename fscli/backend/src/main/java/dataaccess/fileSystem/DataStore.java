package dataaccess.fileSystem;

import business.FileSystem.model.FSObject;
import com.google.inject.Inject;
import jakarta.inject.Singleton;

import java.util.Collections;
import java.util.Map;

@Singleton
public class DataStore implements DataStoreInterface {
    private final Map<Integer, FSObject> datastore;

    @Inject
    public DataStore(Map<Integer, FSObject> datastore) {
        this.datastore = datastore;
    }

    @Override
    public void add(int inodeId, FSObject obj) {
        datastore.put(inodeId, obj);
    }

    @Override
    public FSObject get(int inodeId) {
        return datastore.get(inodeId);
    }

    @Override
    public void remove(int inodeId) {
        datastore.remove(inodeId);
    }

    @Override
    public String getNameByInodeId(int inode) {
        FSObject object = datastore.get(inode);
        return object.getName();
    }

    @Override
    public Map<Integer, FSObject> getAll() {
        return Collections.unmodifiableMap(datastore);
    }

    @Override
    public void clear() {
        datastore.clear();
    }
}

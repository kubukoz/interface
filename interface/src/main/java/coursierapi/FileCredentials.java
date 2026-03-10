package coursierapi;

import java.io.Serializable;

public final class FileCredentials implements CredentialSource, Serializable {

    private final String path;
    private final boolean optional;

    private FileCredentials(String path, boolean optional) {
        this.path = path;
        this.optional = optional;
    }

    public static FileCredentials of(String path) {
        return new FileCredentials(path, true);
    }

    public static FileCredentials of(String path, boolean optional) {
        return new FileCredentials(path, optional);
    }

    public String getPath() {
        return path;
    }

    public boolean isOptional() {
        return optional;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj instanceof FileCredentials) {
            FileCredentials other = (FileCredentials) obj;
            return this.path.equals(other.path) && this.optional == other.optional;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return 37 * (17 + path.hashCode()) + Boolean.hashCode(optional);
    }

    @Override
    public String toString() {
        return "FileCredentials(path=" + path + ", optional=" + optional + ")";
    }
}

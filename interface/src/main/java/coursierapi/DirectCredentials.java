package coursierapi;

import java.io.Serializable;
import java.util.Objects;

public final class DirectCredentials implements CredentialSource, Serializable {

    private String host;
    private String username;
    private String password;
    private String realm;
    private boolean optional;
    private boolean matchHost;
    private boolean httpsOnly;
    private boolean passOnRedirect;

    private DirectCredentials() {
        this.host = "";
        this.username = null;
        this.password = null;
        this.realm = null;
        this.optional = true;
        this.matchHost = true;
        this.httpsOnly = false;
        this.passOnRedirect = false;
    }

    private DirectCredentials(String host, String username, String password) {
        this.host = host;
        this.username = username;
        this.password = password;
        this.realm = null;
        this.optional = true;
        this.matchHost = true;
        this.httpsOnly = false;
        this.passOnRedirect = false;
    }

    public static DirectCredentials of() {
        return new DirectCredentials();
    }

    public static DirectCredentials of(String host, String username, String password) {
        return new DirectCredentials(host, username, password);
    }

    public DirectCredentials withHost(String host) {
        this.host = host;
        return this;
    }

    public DirectCredentials withUsername(String username) {
        this.username = username;
        return this;
    }

    public DirectCredentials withPassword(String password) {
        this.password = password;
        return this;
    }

    public DirectCredentials withRealm(String realm) {
        this.realm = realm;
        return this;
    }

    public DirectCredentials withOptional(boolean optional) {
        this.optional = optional;
        return this;
    }

    public DirectCredentials withMatchHost(boolean matchHost) {
        this.matchHost = matchHost;
        return this;
    }

    public DirectCredentials withHttpsOnly(boolean httpsOnly) {
        this.httpsOnly = httpsOnly;
        return this;
    }

    public DirectCredentials withPassOnRedirect(boolean passOnRedirect) {
        this.passOnRedirect = passOnRedirect;
        return this;
    }

    public String getHost() {
        return host;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRealm() {
        return realm;
    }

    public boolean isOptional() {
        return optional;
    }

    public boolean isMatchHost() {
        return matchHost;
    }

    public boolean isHttpsOnly() {
        return httpsOnly;
    }

    public boolean isPassOnRedirect() {
        return passOnRedirect;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj instanceof DirectCredentials) {
            DirectCredentials other = (DirectCredentials) obj;
            return this.host.equals(other.host) &&
                    Objects.equals(this.username, other.username) &&
                    Objects.equals(this.password, other.password) &&
                    Objects.equals(this.realm, other.realm) &&
                    this.optional == other.optional &&
                    this.matchHost == other.matchHost &&
                    this.httpsOnly == other.httpsOnly &&
                    this.passOnRedirect == other.passOnRedirect;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int h = 17;
        h = 37 * h + host.hashCode();
        h = 37 * h + Objects.hashCode(username);
        h = 37 * h + Objects.hashCode(password);
        h = 37 * h + Objects.hashCode(realm);
        h = 37 * h + Boolean.hashCode(optional);
        h = 37 * h + Boolean.hashCode(matchHost);
        h = 37 * h + Boolean.hashCode(httpsOnly);
        h = 37 * h + Boolean.hashCode(passOnRedirect);
        return h;
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder("DirectCredentials(host=");
        b.append(host);
        if (username != null) {
            b.append(", username=");
            b.append(username);
        }
        if (password != null) {
            b.append(", password=****");
        }
        if (realm != null) {
            b.append(", realm=");
            b.append(realm);
        }
        b.append(", optional=");
        b.append(optional);
        b.append(", matchHost=");
        b.append(matchHost);
        b.append(", httpsOnly=");
        b.append(httpsOnly);
        b.append(", passOnRedirect=");
        b.append(passOnRedirect);
        b.append(")");
        return b.toString();
    }
}

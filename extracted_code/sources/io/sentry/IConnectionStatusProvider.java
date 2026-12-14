package io.sentry;

import java.io.Closeable;

/* loaded from: classes.dex */
public interface IConnectionStatusProvider extends Closeable {

    public enum ConnectionStatus {
        UNKNOWN,
        CONNECTED,
        DISCONNECTED,
        NO_PERMISSION
    }

    boolean N1(A a2);

    String O();

    void Y1(A a2);

    ConnectionStatus v0();
}

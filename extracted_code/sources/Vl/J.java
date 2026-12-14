package Vl;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class J extends C1015f {
    public final Socket m;

    public J(Socket socket) {
        this.m = socket;
    }

    @Override // Vl.C1015f
    public final void k() {
        Socket socket = this.m;
        try {
            socket.close();
        } catch (AssertionError e10) {
            if (!AbstractC1011b.f(e10)) {
                throw e10;
            }
            y.f17196a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        } catch (Exception e11) {
            y.f17196a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e11);
        }
    }

    public final IOException l(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}

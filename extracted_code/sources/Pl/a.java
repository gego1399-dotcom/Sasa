package Pl;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes.dex */
public final class a implements m {
    @Override // Pl.m
    public final boolean a(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // Pl.m
    public final boolean b() {
        Ol.n nVar = Ol.n.f11589a;
        return C5200d.k() && Build.VERSION.SDK_INT >= 29;
    }

    @Override // Pl.m
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : Intrinsics.areEqual(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // Pl.m
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Intrinsics.d(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            Ol.n nVar = Ol.n.f11589a;
            sSLParameters.setApplicationProtocols((String[]) C5200d.a(protocols).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e10) {
            throw new IOException("Android internal error", e10);
        }
    }
}

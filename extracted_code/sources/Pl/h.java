package Pl;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import xe.C5200d;

/* loaded from: classes.dex */
public final class h implements m {

    /* renamed from: a, reason: collision with root package name */
    public static final g f12519a = new g();

    @Override // Pl.m
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // Pl.m
    public final boolean b() {
        boolean z5 = Ol.e.f11573d;
        return Ol.d.E();
    }

    @Override // Pl.m
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : Intrinsics.areEqual(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // Pl.m
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Intrinsics.d(protocols, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            Ol.n nVar = Ol.n.f11589a;
            parameters.setApplicationProtocols((String[]) C5200d.a(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}

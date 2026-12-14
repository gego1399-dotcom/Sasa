package Pl;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.Conscrypt;
import xe.C5200d;

/* loaded from: classes.dex */
public final class j implements m {

    /* renamed from: a, reason: collision with root package name */
    public static final i f12520a = new i();

    @Override // Pl.m
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // Pl.m
    public final boolean b() {
        boolean z5 = Ol.h.f11576d;
        return Ol.f.c();
    }

    @Override // Pl.m
    public final String c(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // Pl.m
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Intrinsics.d(protocols, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Ol.n nVar = Ol.n.f11589a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C5200d.a(protocols).toArray(new String[0]));
        }
    }
}

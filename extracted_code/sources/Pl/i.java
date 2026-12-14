package Pl;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* loaded from: classes.dex */
public final class i implements k {
    @Override // Pl.k
    public final boolean a(SSLSocket sSLSocket) {
        boolean z5 = Ol.h.f11576d;
        return Ol.f.c() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // Pl.k
    public final m b(SSLSocket sSLSocket) {
        return new j();
    }
}

package Pl;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    public final k f12521a;

    /* renamed from: b, reason: collision with root package name */
    public m f12522b;

    public l(k kVar) {
        this.f12521a = kVar;
    }

    @Override // Pl.m
    public final boolean a(SSLSocket sSLSocket) {
        return this.f12521a.a(sSLSocket);
    }

    @Override // Pl.m
    public final boolean b() {
        return true;
    }

    @Override // Pl.m
    public final String c(SSLSocket sSLSocket) {
        m e10 = e(sSLSocket);
        if (e10 != null) {
            return e10.c(sSLSocket);
        }
        return null;
    }

    @Override // Pl.m
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Intrinsics.d(protocols, "protocols");
        m e10 = e(sSLSocket);
        if (e10 != null) {
            e10.d(sSLSocket, str, protocols);
        }
    }

    public final synchronized m e(SSLSocket sSLSocket) {
        try {
            if (this.f12522b == null && this.f12521a.a(sSLSocket)) {
                this.f12522b = this.f12521a.b(sSLSocket);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f12522b;
    }
}

package Ol;

import Rd.A0;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes.dex */
public final class a extends n {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f11565d;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f11566c;

    static {
        f11565d = C5200d.k() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List Y10 = CollectionsKt.Y((!C5200d.k() || Build.VERSION.SDK_INT < 29) ? null : new Pl.a(), new Pl.l(Pl.f.f12513f), new Pl.l(Pl.j.f12520a), new Pl.l(Pl.h.f12519a));
        ArrayList arrayList = new ArrayList();
        for (Object obj : Y10) {
            if (((Pl.m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.f11566c = arrayList;
    }

    @Override // Ol.n
    public final A0 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        Pl.b bVar = x509TrustManagerExtensions != null ? new Pl.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : new Sl.a(c(x509TrustManager));
    }

    @Override // Ol.n
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Object obj;
        Intrinsics.d(protocols, "protocols");
        Iterator it = this.f11566c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Pl.m) obj).a(sSLSocket)) {
                    break;
                }
            }
        }
        Pl.m mVar = (Pl.m) obj;
        if (mVar != null) {
            mVar.d(sSLSocket, str, protocols);
        }
    }

    @Override // Ol.n
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f11566c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Pl.m) obj).a(sSLSocket)) {
                break;
            }
        }
        Pl.m mVar = (Pl.m) obj;
        if (mVar != null) {
            return mVar.c(sSLSocket);
        }
        return null;
    }

    @Override // Ol.n
    public final boolean h(String hostname) {
        Intrinsics.d(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}

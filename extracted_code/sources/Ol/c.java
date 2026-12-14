package Ol;

import Rd.A0;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes4.dex */
public final class c extends n {

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f11569e;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f11570c;

    /* renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f11571d;

    static {
        boolean z5 = false;
        if (C5200d.k() && Build.VERSION.SDK_INT < 30) {
            z5 = true;
        }
        f11569e = z5;
    }

    public c() {
        Pl.n nVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            nVar = new Pl.n(cls);
        } catch (Exception e10) {
            n.f11589a.getClass();
            n.i("unable to load android socket classes", e10, 5);
            nVar = null;
        }
        List Y10 = CollectionsKt.Y(nVar, new Pl.l(Pl.f.f12513f), new Pl.l(Pl.j.f12520a), new Pl.l(Pl.h.f12519a));
        ArrayList arrayList = new ArrayList();
        for (Object obj : Y10) {
            if (((Pl.m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.f11570c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f11571d = new com.google.android.gms.auth.api.signin.internal.i(method3, method2, method, 11);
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
    public final Sl.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // Ol.n
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Object obj;
        Intrinsics.d(protocols, "protocols");
        Iterator it = this.f11570c.iterator();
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
    public final void e(Socket socket, InetSocketAddress address, int i10) {
        Intrinsics.d(address, "address");
        try {
            socket.connect(address, i10);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e10;
            }
            throw new IOException("Exception in connect", e10);
        }
    }

    @Override // Ol.n
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f11570c.iterator();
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
    public final Object g() {
        com.google.android.gms.auth.api.signin.internal.i iVar = this.f11571d;
        iVar.getClass();
        Method method = (Method) iVar.f28677b;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                Method method2 = (Method) iVar.f28678c;
                Intrinsics.checkNotNull(method2);
                method2.invoke(invoke, "response.body().close()");
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // Ol.n
    public final boolean h(String hostname) {
        Intrinsics.d(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // Ol.n
    public final void k(Object obj, String message) {
        Intrinsics.d(message, "message");
        com.google.android.gms.auth.api.signin.internal.i iVar = this.f11571d;
        iVar.getClass();
        if (obj != null) {
            try {
                Method method = (Method) iVar.f28679d;
                Intrinsics.checkNotNull(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        n.j(this, message, 4);
    }
}

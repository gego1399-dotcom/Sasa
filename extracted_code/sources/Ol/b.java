package Ol;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements Sl.d {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f11567a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f11568b;

    public b(X509TrustManager x509TrustManager, Method method) {
        this.f11567a = x509TrustManager;
        this.f11568b = method;
    }

    @Override // Sl.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f11568b.invoke(this.f11567a, x509Certificate);
            Intrinsics.b(invoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e10) {
            throw new AssertionError("unable to get issues and signature", e10);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f11567a, bVar.f11567a) && Intrinsics.areEqual(this.f11568b, bVar.f11568b);
    }

    public final int hashCode() {
        return this.f11568b.hashCode() + (this.f11567a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f11567a + ", findByIssuerAndSignatureMethod=" + this.f11568b + ')';
    }
}

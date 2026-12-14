package Pl;

import Rd.A0;
import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b extends A0 {

    /* renamed from: b, reason: collision with root package name */
    public final X509TrustManager f12508b;

    /* renamed from: c, reason: collision with root package name */
    public final X509TrustManagerExtensions f12509c;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f12508b = x509TrustManager;
        this.f12509c = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f12508b == this.f12508b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f12508b);
    }

    @Override // Rd.A0
    public final List m(String hostname, List chain) {
        Intrinsics.d(chain, "chain");
        Intrinsics.d(hostname, "hostname");
        try {
            List<X509Certificate> checkServerTrusted = this.f12509c.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), "RSA", hostname);
            Intrinsics.c(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e10) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e10.getMessage());
            sSLPeerUnverifiedException.initCause(e10);
            throw sSLPeerUnverifiedException;
        }
    }
}

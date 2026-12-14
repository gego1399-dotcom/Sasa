package mi;

import android.net.http.SslCertificate;
import android.os.Build;
import java.security.cert.X509Certificate;

/* loaded from: classes.dex */
public final class C0 extends Z {
    @Override // mi.Z
    public final X509Certificate a(SslCertificate sslCertificate) {
        this.f51982a.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            return sslCertificate.getX509Certificate();
        }
        return null;
    }
}

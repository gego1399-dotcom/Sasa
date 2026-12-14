package Gf;

import com.google.android.gms.internal.auth.AbstractC2093y;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes4.dex */
public final class a implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            x509Certificate.getSubjectDN().getName();
            AbstractC2093y.h("");
            c.a(x509Certificate, str);
            Hf.b.a();
            return true;
        } catch (SSLException e10) {
            AbstractC2093y.k("", "SSLException : " + e10.getMessage());
            return false;
        }
    }
}

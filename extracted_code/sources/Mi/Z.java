package mi;

import android.net.http.SslCertificate;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f51982a;

    public Z(Gl.C pigeonRegistrar) {
        Intrinsics.d(pigeonRegistrar, "pigeonRegistrar");
        this.f51982a = pigeonRegistrar;
    }

    public abstract X509Certificate a(SslCertificate sslCertificate);
}

package com.google.android.gms.common;

import V2.r;
import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import ci.y0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.signatureverification.SignatureVerificationConfigurationProvider;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes3.dex */
public class PackageSignatureVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static y0 f28696a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile r f28697b;

    public static synchronized void a(Context context) {
        synchronized (PackageSignatureVerifier.class) {
            if (f28696a == null) {
                y0 y0Var = new y0(9);
                o.a(context);
                f28696a = y0Var;
            }
        }
    }

    public d queryPackageSignatureVerified(Context context, String str) {
        boolean honorsDebugCertificates = GooglePlayServicesUtilLight.honorsDebugCertificates(context);
        a(context);
        j jVar = o.f29147a;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                o.b();
                if (((Ib.n) o.f29153g).Q0()) {
                    SignatureVerificationConfigurationProvider.f29218a.getClass();
                    String concat = String.valueOf(str).concat(true != honorsDebugCertificates ? "-0" : "-1");
                    if (f28697b != null && ((String) f28697b.f16520b).equals(concat)) {
                        return (d) f28697b.f16521c;
                    }
                    str.getClass();
                    a(context);
                    q c2 = o.c(new N1.b(str, honorsDebugCertificates, false));
                    if (c2.f29159a) {
                        d dVar = new d(null, null, true);
                        f28697b = new r(16, concat, dVar);
                        return dVar;
                    }
                    String str2 = c2.f29160b;
                    Preconditions.checkNotNull(str2);
                    return new d(str2, c2.f29161c, false);
                }
            } finally {
                StrictMode.setThreadPolicy(allowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.LoadingException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
        }
        throw new i();
    }

    public d queryPackageSignatureVerifiedWithRetry(Context context, String str) {
        try {
            d queryPackageSignatureVerified = queryPackageSignatureVerified(context, str);
            if (queryPackageSignatureVerified.f28935a) {
                return queryPackageSignatureVerified;
            }
            String str2 = queryPackageSignatureVerified.f28936b;
            Throwable th2 = queryPackageSignatureVerified.f28937c;
            String concat = "PackageVerificationRslt: ".concat(String.valueOf(str2));
            if (th2 != null) {
                throw new SecurityException(concat, th2);
            }
            throw new SecurityException(concat);
        } catch (SecurityException e10) {
            d queryPackageSignatureVerified2 = queryPackageSignatureVerified(context, str);
            if (queryPackageSignatureVerified2.f28935a) {
                Log.e("PkgSignatureVerifier", "Got flaky result during package signature verification", e10);
            }
            return queryPackageSignatureVerified2;
        }
    }
}

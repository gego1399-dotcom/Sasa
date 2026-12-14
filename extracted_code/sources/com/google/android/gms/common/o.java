package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final j f29147a;

    /* renamed from: b, reason: collision with root package name */
    public static final j f29148b;

    /* renamed from: c, reason: collision with root package name */
    public static final j f29149c;

    /* renamed from: d, reason: collision with root package name */
    public static final j f29150d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f29151e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f29152f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile Ib.p f29153g;

    /* renamed from: h, reason: collision with root package name */
    public static final Object f29154h;

    /* renamed from: i, reason: collision with root package name */
    public static Context f29155i;

    static {
        Charset charset = StandardCharsets.ISO_8859_1;
        f29147a = new j(0, "0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±".getBytes(charset));
        f29148b = new j(1, "0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<".getBytes(charset));
        f29149c = new j(2, "0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí".getBytes(charset));
        f29150d = new j(3, "0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì".getBytes(charset));
        f29151e = new j(4, "0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0".getBytes(charset));
        f29152f = new j(5, "0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0".getBytes(charset));
        f29154h = new Object();
    }

    public static synchronized void a(Context context) {
        synchronized (o.class) {
            if (f29155i != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                f29155i = context.getApplicationContext();
            }
        }
    }

    public static void b() {
        if (f29153g != null) {
            return;
        }
        Preconditions.checkNotNull(f29155i);
        synchronized (f29154h) {
            try {
                if (f29153g == null) {
                    f29153g = Ib.o.G0(DynamiteModule.load(f29155i, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates").instantiate("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static q c(N1.b bVar) {
        q c2;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            Preconditions.checkNotNull(f29155i);
            try {
                b();
                Preconditions.checkNotNull(f29155i);
                zzp e10 = bVar.e(f29155i);
                try {
                    zzr O02 = bVar.d() ? ((Ib.n) f29153g).O0(e10) : ((Ib.n) f29153g).P0(e10);
                    if (O02.f()) {
                        c2 = q.e(O02.x0());
                    } else {
                        String R5 = O02.R();
                        PackageManager.NameNotFoundException nameNotFoundException = O02.c0() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (R5 == null) {
                            R5 = "error checking package certificate";
                        }
                        int x02 = O02.x0();
                        O02.c0();
                        c2 = q.f(x02, R5, nameNotFoundException);
                    }
                } catch (RemoteException e11) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                    c2 = q.c("module call", e11);
                }
            } catch (DynamiteModule.LoadingException e12) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
                c2 = q.c("module init: ".concat(String.valueOf(e12.getMessage())), e12);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return c2;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th2;
        }
    }

    public static q d(String str, l lVar, boolean z5, boolean z6) {
        try {
            b();
            Preconditions.checkNotNull(f29155i);
            try {
                return ((Ib.n) f29153g).N0(new zzt(str, lVar, z5, z6), ObjectWrapper.wrap(f29155i.getPackageManager())) ? q.f29158d : new p(new m(z5, str, lVar));
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return q.c("module call", e10);
            }
        } catch (DynamiteModule.LoadingException e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return q.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}

package Yd;

import A.B;
import Rh.C;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import de.C2954e;
import de.C2957h;
import de.RunnableC2962m;
import de.p;
import de.q;
import de.r;
import io.sentry.SentryOptions;
import io.sentry.android.core.C3806b0;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final q f18727a;

    /* renamed from: b, reason: collision with root package name */
    public final C2954e f18728b;

    /* renamed from: c, reason: collision with root package name */
    public C3806b0 f18729c;

    /* renamed from: d, reason: collision with root package name */
    public p f18730d;

    public h(C2954e c2954e, q qVar) {
        this.f18727a = qVar;
        this.f18728b = c2954e;
    }

    public static h c(FirebaseApp firebaseApp) {
        firebaseApp.a();
        FirebaseOptions firebaseOptions = firebaseApp.f32992c;
        String str = firebaseOptions.f33002c;
        String str2 = firebaseOptions.f33006g;
        if (str == null) {
            firebaseApp.a();
            if (str2 == null) {
                throw new d("Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration.");
            }
            StringBuilder sb2 = new StringBuilder("https://");
            firebaseApp.a();
            sb2.append(str2);
            sb2.append("-default-rtdb.firebaseio.com");
            str = sb2.toString();
        }
        return d(firebaseApp, str);
    }

    public static synchronized h d(FirebaseApp firebaseApp, String str) {
        h a2;
        synchronized (h.class) {
            if (TextUtils.isEmpty(str)) {
                throw new d("Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call.");
            }
            Preconditions.checkNotNull(firebaseApp, "Provided FirebaseApp must not be null.");
            i iVar = (i) firebaseApp.get(i.class);
            Preconditions.checkNotNull(iVar, "Firebase Database component is not present.");
            ge.f d7 = ge.k.d(str);
            if (!d7.f45326b.isEmpty()) {
                throw new d("Specified Database URL '" + str + "' is invalid. It should point to the root of a Firebase Database but it includes a path: " + d7.f45326b.toString());
            }
            a2 = iVar.a(d7.f45325a);
        }
        return a2;
    }

    public final void a(String str) {
        if (this.f18730d != null) {
            throw new d(B.m("Calls to ", str, "() must be made before any other usage of FirebaseDatabase instance."));
        }
    }

    public final synchronized void b() {
        if (this.f18730d == null) {
            this.f18727a.a(this.f18729c);
            this.f18730d = r.a(this.f18728b, this.f18727a);
        }
    }

    public final f e() {
        b();
        return new f(this.f18730d, C2957h.f42393d);
    }

    public final f f(String str) {
        b();
        if (str == null) {
            throw new NullPointerException("Can't pass null for argument 'pathString' in FirebaseDatabase.getReference()");
        }
        ge.l.d(str);
        return new f(this.f18730d, new C2957h(str));
    }

    public final f g(String str) {
        b();
        ge.f d7 = ge.k.d(str);
        d7.f45325a.a(this.f18729c);
        if (d7.f45325a.f42441a.equals(this.f18730d.f42427a.f42441a)) {
            return new f(this.f18730d, d7.f45326b);
        }
        StringBuilder v10 = C.v("Invalid URL (", str, ") passed to getReference().  URL was expected to match configured Database URL: ");
        v10.append(e());
        throw new d(v10.toString());
    }

    public final void h() {
        b();
        p pVar = this.f18730d;
        r rVar = r.f42444b;
        pVar.q(new RunnableC2962m(pVar, 1));
    }

    public final void i() {
        b();
        p pVar = this.f18730d;
        r rVar = r.f42444b;
        pVar.q(new RunnableC2962m(pVar, 2));
    }

    public final void j() {
        b();
        this.f18730d.q(new Dc.f(10, this));
    }

    public final synchronized void k(int i10) {
        a("setLogLevel");
        this.f18728b.h(i10);
    }

    public final synchronized void l(long j10) {
        a("setPersistenceCacheSizeBytes");
        C2954e c2954e = this.f18728b;
        synchronized (c2954e) {
            c2954e.a();
            if (j10 < SentryOptions.MAX_EVENT_SIZE_BYTES) {
                throw new d("The minimum cache size must be at least 1MB");
            }
            if (j10 > 104857600) {
                throw new d("Firebase Database currently doesn't support a cache size larger than 100MB");
            }
            c2954e.f42387j = j10;
        }
    }

    public final synchronized void m(boolean z5) {
        a("setPersistenceEnabled");
        C2954e c2954e = this.f18728b;
        synchronized (c2954e) {
            c2954e.a();
            c2954e.f42386i = z5;
        }
    }

    public final void n(int i10, String str) {
        if (this.f18730d != null) {
            throw new IllegalStateException("Cannot call useEmulator() after instance has already been initialized.");
        }
        this.f18729c = new C3806b0(str, i10);
    }
}

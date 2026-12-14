package de;

import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.huawei.hms.flutter.map.constants.Param;
import dc.C2914i0;
import g0.AbstractC3328c;
import io.sentry.O;
import io.sentry.SentryReplayEvent;
import vi.C5066c;

/* renamed from: de.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2954e {

    /* renamed from: a, reason: collision with root package name */
    public O f42378a;

    /* renamed from: b, reason: collision with root package name */
    public W2.o f42379b;

    /* renamed from: c, reason: collision with root package name */
    public H f42380c;

    /* renamed from: d, reason: collision with root package name */
    public H f42381d;

    /* renamed from: e, reason: collision with root package name */
    public C5066c f42382e;

    /* renamed from: f, reason: collision with root package name */
    public String f42383f;

    /* renamed from: g, reason: collision with root package name */
    public String f42384g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f42386i;

    /* renamed from: k, reason: collision with root package name */
    public FirebaseApp f42388k;
    public Zd.d m;

    /* renamed from: h, reason: collision with root package name */
    public int f42385h = 2;

    /* renamed from: j, reason: collision with root package name */
    public long f42387j = SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE;

    /* renamed from: l, reason: collision with root package name */
    public boolean f42389l = false;

    public final void a() {
        if (this.f42389l) {
            throw new Yd.d("Modifications to DatabaseConfig objects must occur before they are in use");
        }
    }

    public final C2914i0 b(String str) {
        return new C2914i0(10, this.f42378a, (Object) null, str);
    }

    public final Zd.d c() {
        if (this.m == null) {
            synchronized (this) {
                this.m = new Zd.d(this.f42388k);
            }
        }
        return this.m;
    }

    public final void d() {
        if (this.f42378a == null) {
            Zd.d c2 = c();
            int i10 = this.f42385h;
            c2.getClass();
            this.f42378a = new O(i10, 1);
        }
        c();
        if (this.f42384g == null) {
            c().getClass();
            this.f42384g = Rh.C.p("Firebase/5/22.0.1/", Rh.C.k(Build.VERSION.SDK_INT, "/Android", new StringBuilder()));
        }
        if (this.f42379b == null) {
            c().getClass();
            this.f42379b = new W2.o(6);
        }
        if (this.f42382e == null) {
            Zd.d dVar = this.m;
            dVar.getClass();
            this.f42382e = new C5066c(dVar, b("RunLoop"));
        }
        if (this.f42383f == null) {
            this.f42383f = "default";
        }
        Preconditions.checkNotNull(this.f42380c, "You must register an authTokenProvider before initializing Context.");
        Preconditions.checkNotNull(this.f42381d, "You must register an appCheckTokenProvider before initializing Context.");
    }

    public final void e(V2.r rVar) {
        this.f42381d = rVar;
    }

    public final void f(Ve.a aVar) {
        this.f42380c = aVar;
    }

    public final synchronized void g(FirebaseApp firebaseApp) {
        this.f42388k = firebaseApp;
    }

    public final synchronized void h(int i10) {
        try {
            a();
            int d7 = AbstractC3328c.d(i10);
            if (d7 == 0) {
                this.f42385h = 1;
            } else if (d7 == 1) {
                this.f42385h = 2;
            } else if (d7 == 2) {
                this.f42385h = 3;
            } else if (d7 == 3) {
                this.f42385h = 4;
            } else {
                if (d7 != 4) {
                    throw new IllegalArgumentException("Unknown log level: ".concat(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "NONE" : Param.ERROR : "WARN" : "INFO" : "DEBUG"));
                }
                this.f42385h = 5;
            }
        } finally {
        }
    }

    public final synchronized void i(String str) {
        a();
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Session identifier is not allowed to be empty or null!");
        }
        this.f42383f = str;
    }
}

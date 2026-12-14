package com.google.android.recaptcha.internal;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.CronetEngine;
import org.chromium.net.impl.JavaCronetProvider;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class I3 {
    public static B9.g a(Application application) {
        CronetEngine build;
        Zc.d dVar;
        E3 e32 = new E3();
        C2446i0 c2446i0 = new C2446i0(15);
        try {
            build = new CronetEngine.Builder(application).build();
            Intrinsics.checkNotNull(build);
        } catch (IllegalStateException unused) {
            build = new JavaCronetProvider(application).createBuilder().build();
            Intrinsics.checkNotNull(build);
        } catch (UnsatisfiedLinkError unused2) {
            build = new JavaCronetProvider(application).createBuilder().build();
            Intrinsics.checkNotNull(build);
        }
        G4 g42 = new G4(c2446i0, build, Executors.newCachedThreadPool(new F3("rC", null)));
        C2602z4 c2602z4 = new C2602z4(g42);
        C2602z4 c2602z42 = new C2602z4(g42);
        D3 d32 = new D3(0);
        C2446i0 c2446i02 = new C2446i0(new V2.r(24, d32, g42));
        C2602z4 c2602z43 = new C2602z4(g42);
        com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(c2446i02, e32, new C2446i0(application, 13));
        C2446i0 c2446i03 = new C2446i0(application, 10);
        C2477l4 c2477l4 = new C2477l4(iVar, new C2468k4(application, c2446i03), new D2());
        P p10 = new P(26);
        C2446i0 c2446i04 = new C2446i0(new C2446i0(application, 18));
        C5066c c5066c = new C5066c(application);
        C2574w3 c2574w3 = new C2574w3(c2602z43, c5066c, e32);
        synchronized (Zc.k.class) {
            try {
                if (Zc.k.f19257a == null) {
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = application;
                    }
                    Zc.k.f19257a = new Zc.d(applicationContext, 3);
                }
                dVar = Zc.k.f19257a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Zc.l lVar = (Zc.l) dVar.f19241b.a();
        C2446i0 c2446i05 = new C2446i0(new Dc.c(10));
        C2446i0 c2446i06 = new C2446i0(16);
        Qf.c cVar = new Qf.c(application, GoogleApiAvailabilityLight.getInstance());
        com.google.android.gms.auth.api.signin.internal.i iVar2 = new com.google.android.gms.auth.api.signin.internal.i(new K4(c5066c, c2446i06, 0), new J4(c2446i04, c2446i06, "exkbkpfn", 58, 56, 60, 71, C2501o1.C()), new K4(c5066c, c2446i06, 1), 27);
        H3 h32 = new H3(application, cVar, iVar2);
        Intrinsics.checkNotNull(lVar);
        int i10 = 26;
        B9.g gVar = new B9.g(application, c2574w3, e32, lVar, c2446i05, iVar2, cVar, new C5066c(new Ve.a(i10, d32, g42, false), c2446i03, e32, i10), new V2.r(23, application, cVar));
        L6 l62 = new L6(c2602z42, d32, iVar2, e32, c2446i03);
        D3 d33 = new D3();
        d33.f31585a = d32;
        d33.f31586b = c2602z4;
        d33.f31587c = c2446i03;
        d33.f31588d = e32;
        return new B9.g(application, e32, gVar, new P(25), c2477l4, p10, c2574w3, iVar2, l62, d33, h32);
    }
}

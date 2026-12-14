package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.z5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2369z5 {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f30519j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicReference f30520k = new AtomicReference();

    /* renamed from: l, reason: collision with root package name */
    public static volatile C2369z5 f30521l = null;
    public static final gd.s m = Vb.c.K(D5.f29626a);

    /* renamed from: a, reason: collision with root package name */
    public final Bd.o f30522a = new Bd.o(15);

    /* renamed from: b, reason: collision with root package name */
    public final Context f30523b;

    /* renamed from: c, reason: collision with root package name */
    public final gd.s f30524c;

    /* renamed from: d, reason: collision with root package name */
    public final gd.s f30525d;

    /* renamed from: e, reason: collision with root package name */
    public final gd.s f30526e;

    /* renamed from: f, reason: collision with root package name */
    public final gd.s f30527f;

    /* renamed from: g, reason: collision with root package name */
    public final C2212j7 f30528g;

    /* renamed from: h, reason: collision with root package name */
    public final gd.s f30529h;

    /* renamed from: i, reason: collision with root package name */
    public final S6 f30530i;

    public C2369z5(Context context, gd.s sVar, gd.s sVar2, gd.s sVar3, gd.s sVar4, gd.s sVar5) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        sVar.getClass();
        sVar2.getClass();
        sVar3.getClass();
        sVar4.getClass();
        sVar5.getClass();
        gd.s K5 = Vb.c.K(sVar);
        gd.s K9 = Vb.c.K(sVar2);
        gd.s K10 = Vb.c.K(new E5(sVar3, 0));
        gd.s K11 = Vb.c.K(sVar4);
        gd.s K12 = Vb.c.K(sVar5);
        this.f30523b = applicationContext;
        this.f30524c = K5;
        this.f30525d = K9;
        this.f30526e = K10;
        this.f30527f = K11;
        this.f30528g = new C2212j7(applicationContext, K5, K11, K9);
        this.f30529h = K12;
        this.f30530i = new S6(applicationContext, K5, K10, K9);
    }

    public static void b() {
        synchronized (AbstractC2184h.f30219a) {
        }
        if (f30520k.get() == null && AbstractC2184h.f30220b == null) {
            AbstractC2184h.f30220b = new F5();
        }
    }

    public final md.U a() {
        return (md.U) this.f30524c.get();
    }
}

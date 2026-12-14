package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import md.InterfaceC4223A;

/* renamed from: com.google.android.gms.internal.measurement.j7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2212j7 {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f30270j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final Object f30271k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Context f30272a;

    /* renamed from: b, reason: collision with root package name */
    public final gd.s f30273b;

    /* renamed from: c, reason: collision with root package name */
    public final gd.s f30274c;

    /* renamed from: d, reason: collision with root package name */
    public final gd.s f30275d;

    /* renamed from: e, reason: collision with root package name */
    public final gd.s f30276e;

    /* renamed from: f, reason: collision with root package name */
    public final gd.s f30277f;

    /* renamed from: g, reason: collision with root package name */
    public final Uri f30278g;

    /* renamed from: h, reason: collision with root package name */
    public volatile C2171f6 f30279h;

    /* renamed from: i, reason: collision with root package name */
    public final Uri f30280i;

    public C2212j7(Context context, gd.s sVar, gd.s sVar2, gd.s sVar3) {
        this.f30272a = context;
        this.f30274c = sVar;
        this.f30273b = sVar3;
        this.f30275d = sVar2;
        Pattern pattern = AbstractC2321u7.f30451a;
        vd.l lVar = new vd.l(context);
        lVar.r("phenotype_storage_info");
        lVar.s("storage-info.pb");
        this.f30278g = lVar.t();
        vd.l lVar2 = new vd.l(context);
        lVar2.r("phenotype_storage_info");
        lVar2.s("device-encrypted-storage-info.pb");
        Set set = AbstractC2321u7.f30454d;
        AbstractC2280q5.b(set.contains("directboot-files"), "The only supported locations are %s: %s", set, "directboot-files");
        lVar2.f56807b = "directboot-files";
        this.f30280i = lVar2.t();
        int i10 = 1;
        this.f30276e = Vb.c.K(new B5(i10, this));
        this.f30277f = Vb.c.K(new E5(sVar, i10));
    }

    public final void a() {
        if (AbstractC2280q5.f(this.f30272a)) {
            if (TimeUnit.HOURS.toMillis(24L) + c().w() < System.currentTimeMillis()) {
                md.U u = (md.U) this.f30274c.get();
                u.getClass();
                ListenableFuture c2 = md.M.c((ListenableFuture) this.f30277f.get());
                int i10 = md.H.f51795h;
                md.M.e(c2 instanceof md.H ? (md.H) c2 : new md.I(c2), new InterfaceC4223A() { // from class: com.google.android.gms.internal.measurement.h7
                    @Override // md.InterfaceC4223A
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return md.M.c((ListenableFuture) C2212j7.this.f30276e.get());
                    }
                }, u);
                return;
            }
        }
        md.P p10 = md.P.f51802b;
    }

    public final Y6 b() {
        C2171f6 c2 = c();
        return new Y6(c2.u(), hd.J.D(c2.z()), c2.t(), c2.v(), (c2.A() && c2.B().t() == ((long) Build.VERSION.SDK_INT)) ? c2.B().s() : "", hd.J.D(c2.x()), hd.J.D(c2.y()), c2.s(), c2.D(), c2.C(), c2.E());
    }

    public final C2171f6 c() {
        C2171f6 c2171f6;
        C2171f6 c2171f62 = this.f30279h;
        if (c2171f62 != null) {
            return c2171f62;
        }
        synchronized (f30270j) {
            c2171f6 = this.f30279h;
            if (c2171f6 == null) {
                c2171f6 = C2171f6.G();
                if (AbstractC2280q5.f(this.f30272a)) {
                    O0 o02 = (O0) c2171f6.r(7);
                    C2155e0 c2155e0 = C2155e0.f30189a;
                    int i10 = O.f29847a;
                    C2155e0 c2155e02 = C2155e0.f30190b;
                    StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                    try {
                        InputStream d7 = AbstractC2339w5.d(((C2282q7) this.f30275d.get()).b(this.f30278g));
                        try {
                            AbstractC2245n0 a2 = ((C2235m0) o02).a(d7, c2155e02);
                            if (d7 != null) {
                                d7.close();
                            }
                            c2171f6 = (C2171f6) a2;
                        } catch (Throwable th2) {
                            if (d7 != null) {
                                try {
                                    d7.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    } catch (IOException unused) {
                    } finally {
                        StrictMode.setThreadPolicy(threadPolicy);
                    }
                    this.f30279h = c2171f6;
                }
            }
        }
        return c2171f6;
    }
}

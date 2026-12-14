package com.google.android.gms.internal.measurement;

import S0.C0871h0;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import md.AbstractC4242s;
import md.C4243t;
import md.C4244u;

/* loaded from: classes3.dex */
public final class K7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29786a;

    /* renamed from: b, reason: collision with root package name */
    public final C4243t f29787b;

    /* renamed from: c, reason: collision with root package name */
    public final C0871h0 f29788c;

    /* renamed from: d, reason: collision with root package name */
    public final com.google.android.recaptcha.internal.I7 f29789d;

    /* renamed from: e, reason: collision with root package name */
    public final A8.a f29790e;

    /* renamed from: f, reason: collision with root package name */
    public final A8.a f29791f = new A8.a(new M2(this));

    /* renamed from: g, reason: collision with root package name */
    public final Object f29792g;

    /* renamed from: h, reason: collision with root package name */
    public final L7 f29793h;

    /* renamed from: i, reason: collision with root package name */
    public List f29794i;

    public K7(C0871h0 c0871h0, C4243t c4243t) {
        Object obj = new Object();
        this.f29792g = obj;
        this.f29794i = new ArrayList();
        this.f29788c = c0871h0;
        this.f29787b = c4243t;
        this.f29786a = (String) c0871h0.f14815b;
        this.f29790e = new A8.a(new O7(c0871h0, 1));
        this.f29789d = new com.google.android.recaptcha.internal.I7(26);
        this.f29793h = new L7();
        A6 a62 = new A6(3, this);
        synchronized (obj) {
            this.f29794i.add(a62);
        }
    }

    public final C4244u a(D6 d62, md.U u) {
        AbstractC4242s Y10;
        com.google.android.recaptcha.internal.I7 i72;
        md.D d7;
        A6 a62 = new A6(2, d62);
        int i10 = AbstractC2332v8.f30472a;
        P6 p62 = new P6(4, AbstractC2173f8.a(), a62);
        Qb.a aVar = AbstractC2352x8.f30501a;
        P4.y.s(aVar, RemoteMessageConst.Notification.TICKER);
        aVar.y();
        String concat = "Update ".concat(String.valueOf(this.f29786a));
        this.f29793h.getClass();
        RunnableC2243m8 a2 = L7.a(concat);
        try {
            Y10 = this.f29791f.Y();
            i72 = this.f29789d;
            V2 v22 = new V2(7, Y10);
            d7 = md.D.f51784a;
            i72.L(v22, d7);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ListenableFuture L10 = i72.L(AbstractC2332v8.a(new B.V0(this, Y10, p62, u, 29)), d7);
            md.M.propagateCancellation(L10, Y10);
            md.M.c(this.f29787b);
            C4244u d8 = md.M.d(L10, new gd.f(), d7);
            a2.a(d8);
            a2.close();
            return d8;
        } catch (Throwable th3) {
            th = th3;
            Throwable th4 = th;
            try {
                a2.close();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }
}

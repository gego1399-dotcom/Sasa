package dc;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.identity.C2111q;

/* renamed from: dc.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2910g0 {

    /* renamed from: l, reason: collision with root package name */
    public static final Object f42097l = new Object();
    public static C2910g0 m;

    /* renamed from: a, reason: collision with root package name */
    public Context f42098a;

    /* renamed from: b, reason: collision with root package name */
    public C2897a0 f42099b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Q f42100c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f42101d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f42102e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f42103f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f42104g;

    /* renamed from: h, reason: collision with root package name */
    public C2111q f42105h;

    /* renamed from: i, reason: collision with root package name */
    public C2912h0 f42106i;

    /* renamed from: j, reason: collision with root package name */
    public Y2.a f42107j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f42108k;

    public static C2910g0 d() {
        if (m == null) {
            C2910g0 c2910g0 = new C2910g0();
            c2910g0.f42101d = true;
            c2910g0.f42102e = false;
            c2910g0.f42103f = false;
            c2910g0.f42104g = true;
            c2910g0.f42105h = new C2111q(7, c2910g0);
            c2910g0.f42108k = false;
            m = c2910g0;
        }
        return m;
    }

    public final synchronized void a() {
        if (!this.f42102e) {
            AbstractC2931r0.c(2);
            this.f42101d = true;
            return;
        }
        if (!this.f42103f) {
            this.f42103f = true;
            Q q5 = this.f42100c;
            ((S) q5).f41987a.add(new Dc.f(24, this));
        }
    }

    public final boolean b() {
        return this.f42108k || !this.f42104g;
    }

    public final synchronized void c(boolean z5, boolean z6) {
        boolean b7 = b();
        this.f42108k = z5;
        this.f42104g = z6;
        if (b() == b7) {
            return;
        }
        if (b()) {
            ((HandlerC2887F) this.f42106i.f42119b).removeMessages(1, f42097l);
            AbstractC2931r0.c(2);
            return;
        }
        C2912h0 c2912h0 = this.f42106i;
        long j10 = Constants.THIRTY_MINUTES;
        HandlerC2887F handlerC2887F = (HandlerC2887F) c2912h0.f42119b;
        Object obj = f42097l;
        handlerC2887F.removeMessages(1, obj);
        handlerC2887F.sendMessageDelayed(handlerC2887F.obtainMessage(1, obj), j10);
        AbstractC2931r0.c(2);
    }
}

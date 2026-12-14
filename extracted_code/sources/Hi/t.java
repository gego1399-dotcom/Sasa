package hi;

import C2.P;
import Fi.N;
import I2.C0490h;
import I2.C0494l;
import I2.C0497o;
import I2.I;
import K2.D;
import L6.E;
import P2.c;
import P2.l;
import P4.y;
import R2.s;
import Y.i;
import a4.C1123a;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import c3.InterfaceC1549B;
import com.google.android.gms.internal.identity.C2111q;
import com.google.firebase.messaging.ServiceStarter;
import io.sentry.util.g;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import x5.f;
import z2.C5379e;
import z2.C5398y;
import z2.H;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final I f46427a;

    /* renamed from: b, reason: collision with root package name */
    public final Surface f46428b;

    /* renamed from: c, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.g f46429c;

    /* renamed from: d, reason: collision with root package name */
    public final C2111q f46430d;

    public t(Context context, C0497o c0497o, C2111q c2111q, io.flutter.embedding.engine.renderer.g gVar, s sVar, Eh.c cVar) {
        this.f46430d = c2111q;
        this.f46429c = gVar;
        Long l10 = (Long) cVar.f4288c;
        if (l10 != null) {
            int intValue = l10.intValue();
            HashMap hashMap = new HashMap();
            hashMap.put(J2.i.f8196d.f8197a, 144179200);
            int i10 = intValue * 1000;
            C0490h.a(ServiceStarter.ERROR_UNKNOWN, "bufferForPlaybackMs", 0, "0");
            C0490h.a(1000, "bufferForPlaybackAfterRebufferMs", 0, "0");
            C0490h.a(1000, "minBufferMs", ServiceStarter.ERROR_UNKNOWN, "bufferForPlaybackMs");
            C0490h.a(1000, "minBufferMs", 1000, "bufferForPlaybackAfterRebufferMs");
            C0490h.a(i10, "maxBufferMs", 1000, "minBufferMs");
            C0490h c0490h = new C0490h(new g3.e(), 1000, 1000, i10, i10, ServiceStarter.ERROR_UNKNOWN, ServiceStarter.ERROR_UNKNOWN, 1000, 1000, false, 0, false, hashMap);
            y.x(!c0497o.f7325z);
            c0497o.f7308f = new C0494l(c0490h);
        }
        I a2 = c0497o.a();
        Boolean bool = (Boolean) cVar.f4289d;
        if (bool == null || !bool.booleanValue()) {
            a2.z(sVar.d());
        } else {
            C3602b c2 = C3602b.c(context);
            String str = sVar.f46426a;
            c2.getClass();
            P2.l c4 = P.I(Uri.parse(str)) == 2 ? new InterfaceC1549B(c2.f46390a) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory

                /* renamed from: a, reason: collision with root package name */
                public final N f21828a;

                /* renamed from: b, reason: collision with root package name */
                public c f21829b;

                /* renamed from: c, reason: collision with root package name */
                public g f21830c;

                /* renamed from: h, reason: collision with root package name */
                public Je.c f21835h = new Je.c();

                /* renamed from: e, reason: collision with root package name */
                public final E f21832e = new E(17);

                /* renamed from: f, reason: collision with root package name */
                public final D f21833f = R2.c.f13246o;

                /* renamed from: i, reason: collision with root package name */
                public final f f21836i = new f(12);

                /* renamed from: g, reason: collision with root package name */
                public final C1123a f21834g = new C1123a(13);

                /* renamed from: k, reason: collision with root package name */
                public final int f21838k = 1;

                /* renamed from: l, reason: collision with root package name */
                public final long f21839l = -9223372036854775807L;

                /* renamed from: j, reason: collision with root package name */
                public final boolean f21837j = true;

                /* renamed from: d, reason: collision with root package name */
                public boolean f21831d = true;

                {
                    this.f21828a = new N(27, r3);
                }

                @Override // c3.InterfaceC1549B
                public final void a(g gVar2) {
                    this.f21830c = gVar2;
                }

                @Override // c3.InterfaceC1549B
                public final void b() {
                }

                @Override // c3.InterfaceC1549B
                public final void d(boolean z5) {
                    this.f21831d = z5;
                }

                @Override // c3.InterfaceC1549B
                public final InterfaceC1549B e(Je.c cVar2) {
                    y.s(cVar2, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
                    this.f21835h = cVar2;
                    return this;
                }

                @Override // c3.InterfaceC1549B
                /* renamed from: f, reason: merged with bridge method [inline-methods] */
                public final l c(C5398y c5398y) {
                    c5398y.f58972b.getClass();
                    if (this.f21829b == null) {
                        c cVar2 = new c();
                        cVar2.f12038a = new g(2);
                        this.f21829b = cVar2;
                    }
                    g gVar2 = this.f21830c;
                    if (gVar2 != null) {
                        this.f21829b.f12038a = gVar2;
                    }
                    c cVar3 = this.f21829b;
                    cVar3.f12039b = this.f21831d;
                    cVar3.getClass();
                    List list = c5398y.f58972b.f58966c;
                    boolean isEmpty = list.isEmpty();
                    s sVar2 = this.f21832e;
                    if (!isEmpty) {
                        sVar2 = new i(sVar2, list, false);
                    }
                    O2.i c10 = this.f21835h.c(c5398y);
                    this.f21833f.getClass();
                    N n = this.f21828a;
                    f fVar = this.f21836i;
                    return new l(c5398y, n, cVar3, this.f21834g, c10, fVar, new R2.c(n, fVar, sVar2), this.f21839l, this.f21837j, this.f21838k);
                }
            }.c(C5398y.b(Uri.parse(str))) : null;
            if (c4 != null) {
                a2.m0();
                List singletonList = Collections.singletonList(c4);
                a2.m0();
                a2.Y(singletonList);
            } else {
                a2.z(sVar.d());
            }
        }
        a2.S();
        this.f46427a = a2;
        Surface surface = new Surface(gVar.f47298b.surfaceTexture());
        this.f46428b = surface;
        a2.d0(surface);
        a2.X(new C5379e(3), !cVar.f4287b);
        a2.n.a(new C3601a(a2, c2111q));
    }

    public static t a(Context context, C2111q c2111q, io.flutter.embedding.engine.renderer.g gVar, s sVar, Eh.c cVar) {
        C0497o c0497o = new C0497o(context);
        c0497o.b(sVar.e(context));
        return new t(context, c0497o, c2111q, gVar, sVar, cVar);
    }

    public final void b() {
        this.f46429c.release();
        Surface surface = this.f46428b;
        if (surface != null) {
            surface.release();
        }
        I i10 = this.f46427a;
        if (i10 != null) {
            i10.T();
        }
    }

    public final long c() {
        return this.f46427a.getCurrentPosition();
    }

    public final void d() {
        I i10 = this.f46427a;
        i10.m0();
        i10.j0(1, false);
    }

    public final void e() {
        I i10 = this.f46427a;
        i10.m0();
        i10.j0(1, true);
    }

    public final void f(int i10) {
        this.f46427a.w(5, i10);
    }

    public final void g() {
        this.f46430d.t(this.f46427a.F());
    }

    public final void h(boolean z5) {
        this.f46427a.a0(z5 ? 2 : 0);
    }

    public final void i(double d7) {
        this.f46427a.Z(new H((float) d7));
    }

    public final void j(double d7) {
        this.f46427a.g0((float) Math.max(0.0d, Math.min(1.0d, d7)));
    }
}

package I2;

import android.content.Context;
import android.os.Looper;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.exoplayer.ExoPlayer;
import c3.InterfaceC1549B;
import z2.C5379e;

/* renamed from: I2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0497o {

    /* renamed from: A, reason: collision with root package name */
    public final String f7301A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f7302B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f7303a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.I f7304b;

    /* renamed from: c, reason: collision with root package name */
    public final A2.f f7305c;

    /* renamed from: d, reason: collision with root package name */
    public gd.s f7306d;

    /* renamed from: e, reason: collision with root package name */
    public gd.s f7307e;

    /* renamed from: f, reason: collision with root package name */
    public gd.s f7308f;

    /* renamed from: g, reason: collision with root package name */
    public final A2.f f7309g;

    /* renamed from: h, reason: collision with root package name */
    public final Looper f7310h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7311i;

    /* renamed from: j, reason: collision with root package name */
    public final C5379e f7312j;

    /* renamed from: k, reason: collision with root package name */
    public final int f7313k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f7314l;
    public final v0 m;
    public final u0 n;

    /* renamed from: o, reason: collision with root package name */
    public final long f7315o;

    /* renamed from: p, reason: collision with root package name */
    public final long f7316p;

    /* renamed from: q, reason: collision with root package name */
    public final long f7317q;

    /* renamed from: r, reason: collision with root package name */
    public final C0488f f7318r;

    /* renamed from: s, reason: collision with root package name */
    public final long f7319s;

    /* renamed from: t, reason: collision with root package name */
    public final long f7320t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final int f7321v;

    /* renamed from: w, reason: collision with root package name */
    public final int f7322w;

    /* renamed from: x, reason: collision with root package name */
    public final int f7323x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f7324y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f7325z;

    public C0497o(Context context) {
        A2.f fVar = new A2.f(context, 1);
        A2.f fVar2 = new A2.f(context, 2);
        A2.f fVar3 = new A2.f(context, 3);
        C0495m c0495m = new C0495m(0);
        A2.f fVar4 = new A2.f(context, 4);
        context.getClass();
        this.f7303a = context;
        this.f7305c = fVar;
        this.f7306d = fVar2;
        this.f7307e = fVar3;
        this.f7308f = c0495m;
        this.f7309g = fVar4;
        String str = C2.P.f2293a;
        Looper myLooper = Looper.myLooper();
        this.f7310h = myLooper == null ? Looper.getMainLooper() : myLooper;
        this.f7312j = C5379e.f58880c;
        this.f7313k = 1;
        this.f7314l = true;
        this.m = v0.f7368d;
        this.f7315o = 5000L;
        this.f7316p = 15000L;
        this.f7317q = 3000L;
        this.n = u0.f7363b;
        this.f7318r = new C0488f(C2.P.Q(20L), C2.P.Q(500L));
        this.f7304b = C2.I.f2278a;
        this.f7319s = 500L;
        this.f7320t = 2000L;
        this.u = 600000;
        this.f7321v = ExoPlayer.f21820a;
        this.f7322w = 60000;
        this.f7323x = 600000;
        this.f7324y = true;
        this.f7301A = "";
        this.f7311i = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        new x5.f();
        this.f7302B = true;
    }

    public final I a() {
        P4.y.x(!this.f7325z);
        this.f7325z = true;
        return new I(this);
    }

    public final void b(InterfaceC1549B interfaceC1549B) {
        P4.y.x(!this.f7325z);
        interfaceC1549B.getClass();
        this.f7306d = new C0496n(0, interfaceC1549B);
    }
}

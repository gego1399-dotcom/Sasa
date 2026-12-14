package dc;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* renamed from: dc.G, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2888G {

    /* renamed from: l, reason: collision with root package name */
    public static final Object f41911l = new Object();
    public static C2888G m;

    /* renamed from: a, reason: collision with root package name */
    public volatile long f41912a;

    /* renamed from: b, reason: collision with root package name */
    public volatile long f41913b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f41914c;

    /* renamed from: d, reason: collision with root package name */
    public volatile AdvertisingIdClient.Info f41915d;

    /* renamed from: e, reason: collision with root package name */
    public volatile long f41916e;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f41917f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f41918g;

    /* renamed from: h, reason: collision with root package name */
    public final Clock f41919h;

    /* renamed from: i, reason: collision with root package name */
    public final Thread f41920i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f41921j;

    /* renamed from: k, reason: collision with root package name */
    public final C2889H f41922k;

    public C2888G(Context context) {
        Clock defaultClock = DefaultClock.getInstance();
        this.f41912a = 900000L;
        this.f41913b = 30000L;
        this.f41914c = true;
        this.f41921j = new Object();
        this.f41922k = new C2889H(this);
        this.f41919h = defaultClock;
        if (context != null) {
            this.f41918g = context.getApplicationContext();
        } else {
            this.f41918g = context;
        }
        this.f41916e = defaultClock.currentTimeMillis();
        this.f41920i = new Thread(new Dc.f(23, this));
    }

    public static C2888G b(Context context) {
        if (m == null) {
            synchronized (f41911l) {
                try {
                    if (m == null) {
                        C2888G c2888g = new C2888G(context);
                        m = c2888g;
                        c2888g.f41920i.start();
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public final void a() {
        if (this.f41919h.currentTimeMillis() - this.f41916e > this.f41913b) {
            synchronized (this.f41921j) {
                this.f41921j.notify();
            }
            this.f41916e = this.f41919h.currentTimeMillis();
        }
    }
}

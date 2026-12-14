package U4;

import O4.y;
import R6.o;
import android.content.Context;
import android.net.ConnectivityManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h extends e {

    /* renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f16092f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f16093g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f16094h;

    /* renamed from: i, reason: collision with root package name */
    public final o f16095i;

    public h(Context context, Y4.b bVar) {
        super(context, bVar);
        Object systemService = this.f16086b.getSystemService("connectivity");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f16092f = (ConnectivityManager) systemService;
        this.f16093g = new Object();
        this.f16095i = new o(2, this);
    }

    @Override // U4.e
    public final Object a() {
        return g.b(this.f16092f, this.f16094h);
    }

    @Override // U4.e
    public final void c() {
        try {
            y c2 = y.c();
            String str = g.f16091a;
            c2.getClass();
            ConnectivityManager connectivityManager = this.f16092f;
            o networkCallback = this.f16095i;
            Intrinsics.d(connectivityManager, "<this>");
            Intrinsics.d(networkCallback, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(networkCallback);
        } catch (IllegalArgumentException e10) {
            y.c().b(g.f16091a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            y.c().b(g.f16091a, "Received exception while registering network callback", e11);
        }
    }

    @Override // U4.e
    public final void d() {
        try {
            y c2 = y.c();
            String str = g.f16091a;
            c2.getClass();
            this.f16092f.unregisterNetworkCallback(this.f16095i);
        } catch (IllegalArgumentException e10) {
            y.c().b(g.f16091a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            y.c().b(g.f16091a, "Received exception while unregistering network callback", e11);
        }
    }
}

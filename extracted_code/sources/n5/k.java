package n5;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import com.google.firebase.messaging.C2637g;
import de.C2960k;
import h5.C3548c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class k implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f52164a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f52165b;

    /* renamed from: c, reason: collision with root package name */
    public final i5.f f52166c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f52167d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f52168e;

    public k(a5.g gVar, Context context) {
        i5.f c2960k;
        this.f52164a = context;
        this.f52165b = new WeakReference(gVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null || F1.b.c(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            c2960k = new C2960k(29);
        } else {
            try {
                c2960k = new C2637g(connectivityManager, this);
            } catch (Exception unused) {
                c2960k = new C2960k(29);
            }
        }
        this.f52166c = c2960k;
        this.f52167d = c2960k.e();
        this.f52168e = new AtomicBoolean(false);
        this.f52164a.registerComponentCallbacks(this);
    }

    public final void a() {
        if (this.f52168e.getAndSet(true)) {
            return;
        }
        this.f52164a.unregisterComponentCallbacks(this);
        this.f52166c.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (((a5.g) this.f52165b.get()) == null) {
            a();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        Unit unit;
        C3548c c3548c;
        a5.g gVar = (a5.g) this.f52165b.get();
        if (gVar == null) {
            unit = null;
        } else {
            Lazy lazy = gVar.f19827b;
            if (lazy != null && (c3548c = (C3548c) lazy.getValue()) != null) {
                c3548c.f46148a.b(i10);
                C3.h hVar = c3548c.f46149b;
                synchronized (hVar) {
                    if (i10 >= 10 && i10 != 20) {
                        hVar.b();
                    }
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            a();
        }
    }
}

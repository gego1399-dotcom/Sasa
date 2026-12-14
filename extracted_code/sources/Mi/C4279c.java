package mi;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4279c {

    /* renamed from: a, reason: collision with root package name */
    public final Zg.a f51994a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f51995b = new WeakHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f51996c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f51997d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ReferenceQueue f51998e = new ReferenceQueue();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f51999f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Handler f52000g;

    /* renamed from: h, reason: collision with root package name */
    public final A2.a f52001h;

    /* renamed from: i, reason: collision with root package name */
    public long f52002i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f52003j;

    /* renamed from: k, reason: collision with root package name */
    public final long f52004k;

    public C4279c(Zg.a aVar) {
        this.f51994a = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f52000g = handler;
        A2.a aVar2 = new A2.a(19, this);
        this.f52001h = aVar2;
        this.f52002i = 65536L;
        this.f52004k = 3000L;
        handler.postDelayed(aVar2, 3000L);
    }

    public final void a(long j10, Object instance) {
        Intrinsics.d(instance, "instance");
        f();
        c(j10, instance);
    }

    public final long b(Object instance) {
        Intrinsics.d(instance, "instance");
        f();
        if (!d(instance)) {
            long j10 = this.f52002i;
            this.f52002i = 1 + j10;
            c(j10, instance);
            return j10;
        }
        throw new IllegalArgumentException(("Instance of " + instance.getClass() + " has already been added.").toString());
    }

    public final void c(long j10, Object obj) {
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "Identifier must be >= 0: ").toString());
        }
        Long valueOf = Long.valueOf(j10);
        HashMap hashMap = this.f51996c;
        if (hashMap.containsKey(valueOf)) {
            throw new IllegalArgumentException(A.B.k(j10, "Identifier has already been added: ").toString());
        }
        C4277b c4277b = new C4277b(obj, this.f51998e);
        this.f51995b.put(c4277b, Long.valueOf(j10));
        hashMap.put(Long.valueOf(j10), c4277b);
        this.f51999f.put(c4277b, Long.valueOf(j10));
        this.f51997d.put(Long.valueOf(j10), obj);
    }

    public final boolean d(Object obj) {
        f();
        if (obj != null) {
            return this.f51995b.containsKey(new C4277b(obj));
        }
        return false;
    }

    public final Object e(long j10) {
        f();
        C4277b c4277b = (C4277b) this.f51996c.get(Long.valueOf(j10));
        if (c4277b != null) {
            return c4277b.get();
        }
        return null;
    }

    public final void f() {
        if (this.f52003j) {
            Log.w("PigeonInstanceManager", "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }
}

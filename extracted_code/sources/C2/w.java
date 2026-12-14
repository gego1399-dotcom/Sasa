package C2;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: f, reason: collision with root package name */
    public static w f2384f;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f2385a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f2386b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2387c;

    /* renamed from: d, reason: collision with root package name */
    public int f2388d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2389e;

    public w(Context context) {
        Executor e10 = AbstractC0209b.e();
        this.f2385a = e10;
        this.f2386b = new CopyOnWriteArrayList();
        this.f2387c = new Object();
        this.f2388d = 0;
        e10.execute(new A2.j(context, 2, this));
    }

    public static synchronized w a(Context context) {
        w wVar;
        synchronized (w.class) {
            try {
                if (f2384f == null) {
                    f2384f = new w(context);
                }
                wVar = f2384f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return wVar;
    }

    public final int b() {
        int i10;
        synchronized (this.f2387c) {
            i10 = this.f2388d;
        }
        return i10;
    }

    public final void c(int i10) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f2386b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0227u c0227u = (C0227u) it.next();
            if (c0227u.f2378a.get() == null) {
                copyOnWriteArrayList.remove(c0227u);
            }
        }
        synchronized (this.f2387c) {
            try {
                if (this.f2389e && this.f2388d == i10) {
                    return;
                }
                this.f2389e = true;
                this.f2388d = i10;
                Iterator it2 = this.f2386b.iterator();
                while (it2.hasNext()) {
                    C0227u c0227u2 = (C0227u) it2.next();
                    c0227u2.f2379b.execute(new A2.b(2, c0227u2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

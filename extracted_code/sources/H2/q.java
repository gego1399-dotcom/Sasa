package h2;

import C2.N;
import Rd.A0;
import Rh.C;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class q implements InterfaceC3543i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f46102a;

    /* renamed from: b, reason: collision with root package name */
    public final O1.e f46103b;

    /* renamed from: c, reason: collision with root package name */
    public final x5.f f46104c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f46105d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public Handler f46106e;

    /* renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f46107f;

    /* renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f46108g;

    /* renamed from: h, reason: collision with root package name */
    public za.f f46109h;

    public q(Context context, O1.e eVar) {
        A0.k(context, "Context cannot be null");
        this.f46102a = context.getApplicationContext();
        this.f46103b = eVar;
        this.f46104c = r.f46110d;
    }

    public final void a() {
        synchronized (this.f46105d) {
            try {
                this.f46109h = null;
                Handler handler = this.f46106e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f46106e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f46108g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f46107f = null;
                this.f46108g = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // h2.InterfaceC3543i
    public final void b(za.f fVar) {
        synchronized (this.f46105d) {
            this.f46109h = fVar;
        }
        synchronized (this.f46105d) {
            try {
                if (this.f46109h == null) {
                    return;
                }
                if (this.f46107f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new N("emojiCompat", 1));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f46108g = threadPoolExecutor;
                    this.f46107f = threadPoolExecutor;
                }
                this.f46107f.execute(new A2.a(15, this));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final O1.k c() {
        try {
            x5.f fVar = this.f46104c;
            Context context = this.f46102a;
            O1.e eVar = this.f46103b;
            fVar.getClass();
            Object[] objArr = {eVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            O1.j a2 = O1.d.a(context, Collections.unmodifiableList(arrayList));
            int i10 = a2.f11035a;
            if (i10 != 0) {
                throw new RuntimeException(C.j(i10, "fetchFonts failed (", ")"));
            }
            O1.k[] kVarArr = (O1.k[]) a2.f11036b.get(0);
            if (kVarArr == null || kVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return kVarArr[0];
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("provider not found", e10);
        }
    }
}

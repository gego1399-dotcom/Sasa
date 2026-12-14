package N1;

import O4.C0650q;
import android.content.Context;
import com.google.android.gms.common.zzp;
import com.google.android.gms.dynamic.ObjectWrapper;
import de.C2957h;
import le.l;
import y4.u;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f10483a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10484b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10485c;

    public /* synthetic */ b(Object obj, boolean z5, boolean z6) {
        this.f10485c = obj;
        this.f10483a = z5;
        this.f10484b = z6;
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f10483a) {
                    return;
                }
                this.f10483a = true;
                this.f10484b = true;
                C0650q c0650q = (C0650q) this.f10485c;
                if (c0650q != null) {
                    try {
                        Runnable runnable = (Runnable) c0650q.f11148b;
                        u uVar = (u) c0650q.f11149c;
                        Runnable runnable2 = (Runnable) c0650q.f11150d;
                        if (runnable == null) {
                            uVar.cancel();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f10484b = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                synchronized (this) {
                    this.f10484b = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public boolean b(le.c cVar) {
        return (this.f10483a && !this.f10484b) || ((l) this.f10485c).f51406a.n0(cVar);
    }

    public boolean c(C2957h c2957h) {
        return c2957h.isEmpty() ? this.f10483a && !this.f10484b : b(c2957h.x());
    }

    public boolean d() {
        return this.f10484b;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [Ub.c, android.os.IBinder] */
    public zzp e(Context context) {
        return new zzp((String) this.f10485c, this.f10483a, false, ObjectWrapper.wrap(context), false, true, false);
    }
}

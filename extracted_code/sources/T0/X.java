package T0;

import android.os.Handler;
import android.view.Choreographer;
import dl.AbstractC3026C;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class X extends AbstractC3026C {

    /* renamed from: l, reason: collision with root package name */
    public static final Lazy f15326l = LazyKt.lazy(O.f15280i);
    public static final Bd.a m = new Bd.a(5);

    /* renamed from: b, reason: collision with root package name */
    public final Choreographer f15327b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f15328c;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15333h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15334i;

    /* renamed from: k, reason: collision with root package name */
    public final Z f15336k;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15329d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final kotlin.collections.m f15330e = new kotlin.collections.m();

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f15331f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f15332g = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final W f15335j = new W(this);

    public X(Choreographer choreographer, Handler handler) {
        this.f15327b = choreographer;
        this.f15328c = handler;
        this.f15336k = new Z(choreographer, this);
    }

    public static final void T(X x10) {
        Runnable runnable;
        boolean z5;
        do {
            synchronized (x10.f15329d) {
                kotlin.collections.m mVar = x10.f15330e;
                runnable = (Runnable) (mVar.isEmpty() ? null : mVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (x10.f15329d) {
                    kotlin.collections.m mVar2 = x10.f15330e;
                    runnable = (Runnable) (mVar2.isEmpty() ? null : mVar2.removeFirst());
                }
            }
            synchronized (x10.f15329d) {
                if (x10.f15330e.isEmpty()) {
                    z5 = false;
                    x10.f15333h = false;
                } else {
                    z5 = true;
                }
            }
        } while (z5);
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        synchronized (this.f15329d) {
            try {
                this.f15330e.addLast(runnable);
                if (!this.f15333h) {
                    this.f15333h = true;
                    this.f15328c.post(this.f15335j);
                    if (!this.f15334i) {
                        this.f15334i = true;
                        this.f15327b.postFrameCallback(this.f15335j);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

package T0;

import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class W implements Choreographer.FrameCallback, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f15324a;

    public W(X x10) {
        this.f15324a = x10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f15324a.f15328c.removeCallbacks(this);
        X.T(this.f15324a);
        X x10 = this.f15324a;
        synchronized (x10.f15329d) {
            if (x10.f15334i) {
                x10.f15334i = false;
                ArrayList arrayList = x10.f15331f;
                x10.f15331f = x10.f15332g;
                x10.f15332g = arrayList;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Choreographer.FrameCallback) arrayList.get(i10)).doFrame(j10);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        X.T(this.f15324a);
        X x10 = this.f15324a;
        synchronized (x10.f15329d) {
            try {
                if (x10.f15331f.isEmpty()) {
                    x10.f15327b.removeFrameCallback(this);
                    x10.f15334i = false;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

package uc;

import android.os.Looper;
import android.util.SparseArray;
import com.google.android.gms.tasks.Task;
import dc.HandlerC2887F;
import java.util.concurrent.atomic.AtomicInteger;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public final class f implements InterfaceC4870f, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final HandlerC2887F f55463d;

    /* renamed from: e, reason: collision with root package name */
    public static final SparseArray f55464e;

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f55465f;

    /* renamed from: a, reason: collision with root package name */
    public int f55466a;

    /* renamed from: b, reason: collision with root package name */
    public g f55467b;

    /* renamed from: c, reason: collision with root package name */
    public Task f55468c;

    static {
        HandlerC2887F handlerC2887F = new HandlerC2887F(Looper.getMainLooper());
        Looper.getMainLooper();
        f55463d = handlerC2887F;
        f55464e = new SparseArray(2);
        f55465f = new AtomicInteger();
    }

    public final void a() {
        if (this.f55468c == null || this.f55467b == null) {
            return;
        }
        f55464e.delete(this.f55466a);
        f55463d.removeCallbacks(this);
        g gVar = this.f55467b;
        if (gVar != null) {
            Task task = this.f55468c;
            int i10 = g.f55469d;
            gVar.a(task);
        }
    }

    @Override // tc.InterfaceC4870f
    public final void onComplete(Task task) {
        this.f55468c = task;
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        f55464e.delete(this.f55466a);
    }
}

package dc;

import java.lang.Thread;
import vi.C5066c;

/* renamed from: dc.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2909g implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42095a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42096b;

    public /* synthetic */ C2909g(int i10, Object obj) {
        this.f42095a = i10;
        this.f42096b = obj;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        switch (this.f42095a) {
            case 0:
                C2944y c2944y = (C2944y) ((C2907f) this.f42096b).f42080e;
                if (c2944y != null) {
                    c2944y.X2(th2, "Job execution failed");
                    break;
                }
                break;
            default:
                ((C5066c) ((Od.t) this.f42096b).f11378b).B(th2);
                break;
        }
    }
}

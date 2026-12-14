package O4;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f11152b;

    public /* synthetic */ r(AtomicBoolean atomicBoolean, int i10) {
        this.f11151a = i10;
        this.f11152b = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11151a) {
            case 0:
                this.f11152b.set(true);
                break;
            default:
                this.f11152b.set(true);
                break;
        }
    }
}

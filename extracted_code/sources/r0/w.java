package r0;

import p0.C4556a;

/* loaded from: classes3.dex */
public abstract class w implements v {

    /* renamed from: a, reason: collision with root package name */
    public final C4556a f54496a = new C4556a(0);

    public final boolean c(int i10) {
        return (i10 & this.f54496a.get()) != 0;
    }

    public final void d(int i10) {
        C4556a c4556a;
        int i11;
        do {
            c4556a = this.f54496a;
            i11 = c4556a.get();
            if ((i11 & i10) != 0) {
                return;
            }
        } while (!c4556a.compareAndSet(i11, i11 | i10));
    }
}

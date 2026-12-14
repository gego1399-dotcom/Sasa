package dl;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class L0 extends il.r implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public final long f42955e;

    public L0(long j10, Continuation continuation) {
        super(continuation.getContext(), continuation);
        this.f42955e = j10;
    }

    @Override // dl.w0
    public final String W() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.W());
        sb2.append("(timeMillis=");
        return Rh.C.r(sb2, this.f42955e, ')');
    }

    @Override // java.lang.Runnable
    public final void run() {
        J.o(this.f42974c);
        B(new K0("Timed out waiting for " + this.f42955e + " ms", this));
    }
}

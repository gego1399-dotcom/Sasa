package dl;

/* renamed from: dl.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3043g0 extends AbstractC3026C {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f42999e = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f43000b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f43001c;

    /* renamed from: d, reason: collision with root package name */
    public kotlin.collections.m f43002d;

    @Override // dl.AbstractC3026C
    public final AbstractC3026C R(int i10) {
        il.h.a(i10);
        return this;
    }

    public final void T(boolean z5) {
        long j10 = this.f43000b - (z5 ? 4294967296L : 1L);
        this.f43000b = j10;
        if (j10 <= 0 && this.f43001c) {
            shutdown();
        }
    }

    public final void X(T t9) {
        kotlin.collections.m mVar = this.f43002d;
        if (mVar == null) {
            mVar = new kotlin.collections.m();
            this.f43002d = mVar;
        }
        mVar.addLast(t9);
    }

    public abstract Thread c0();

    public final void e0(boolean z5) {
        this.f43000b = (z5 ? 4294967296L : 1L) + this.f43000b;
        if (z5) {
            return;
        }
        this.f43001c = true;
    }

    public abstract long g0();

    public final boolean i0() {
        kotlin.collections.m mVar = this.f43002d;
        if (mVar == null) {
            return false;
        }
        T t9 = (T) (mVar.isEmpty() ? null : mVar.removeFirst());
        if (t9 == null) {
            return false;
        }
        t9.run();
        return true;
    }

    public void j0(long j10, AbstractRunnableC3037d0 abstractRunnableC3037d0) {
        K.f42951i.x0(j10, abstractRunnableC3037d0);
    }

    public abstract void shutdown();
}

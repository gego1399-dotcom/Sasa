package dl;

/* renamed from: dl.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3035c0 extends AbstractRunnableC3037d0 {

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f42983c;

    public C3035c0(Runnable runnable, long j10) {
        super(j10);
        this.f42983c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42983c.run();
    }

    @Override // dl.AbstractRunnableC3037d0
    public final String toString() {
        return super.toString() + this.f42983c;
    }
}

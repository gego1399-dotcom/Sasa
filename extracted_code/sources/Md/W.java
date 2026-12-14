package md;

/* loaded from: classes3.dex */
public final class W extends AbstractC4236l implements Runnable {

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f51813h;

    public W(Runnable runnable) {
        runnable.getClass();
        this.f51813h = runnable;
    }

    @Override // md.AbstractC4242s
    public final String j() {
        return "task=[" + this.f51813h + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f51813h.run();
        } catch (Throwable th2) {
            m(th2);
            throw th2;
        }
    }
}

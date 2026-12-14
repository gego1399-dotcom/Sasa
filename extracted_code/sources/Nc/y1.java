package nc;

/* loaded from: classes3.dex */
public abstract class y1 extends w1 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f52892d;

    public y1(E1 e12) {
        super(e12);
        this.f52883c.f52295s++;
    }

    public final void C() {
        if (!this.f52892d) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void D() {
        if (this.f52892d) {
            throw new IllegalStateException("Can't initialize twice");
        }
        E();
        this.f52883c.f52296t++;
        this.f52892d = true;
    }

    public abstract void E();
}

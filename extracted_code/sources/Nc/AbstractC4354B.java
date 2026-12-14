package nc;

/* renamed from: nc.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4354B extends AbstractC4423x {

    /* renamed from: c, reason: collision with root package name */
    public boolean f52248c;

    public AbstractC4354B(C4390i0 c4390i0) {
        super(c4390i0);
        ((C4390i0) this.f50144b).f52663B++;
    }

    public final void C() {
        if (!this.f52248c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void D() {
        if (this.f52248c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (E()) {
            return;
        }
        ((C4390i0) this.f50144b).f52665D.incrementAndGet();
        this.f52248c = true;
    }

    public abstract boolean E();
}

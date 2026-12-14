package nc;

/* renamed from: nc.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4407o0 extends ji.y {

    /* renamed from: c, reason: collision with root package name */
    public boolean f52767c;

    public AbstractC4407o0(C4390i0 c4390i0) {
        super(c4390i0);
        ((C4390i0) this.f50144b).f52663B++;
    }

    public abstract boolean C();

    public final void D() {
        if (!this.f52767c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void E() {
        if (this.f52767c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (C()) {
            return;
        }
        ((C4390i0) this.f50144b).f52665D.incrementAndGet();
        this.f52767c = true;
    }
}

package dc;

/* renamed from: dc.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2903d extends B.O0 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f42064b;

    public final void b3() {
        c3();
        this.f42064b = true;
    }

    public abstract void c3();

    public final void d3() {
        if (!this.f42064b) {
            throw new IllegalStateException("Not initialized");
        }
    }
}

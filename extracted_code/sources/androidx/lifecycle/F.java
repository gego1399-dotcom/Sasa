package androidx.lifecycle;

/* loaded from: classes3.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public final K f21658a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21659b;

    /* renamed from: c, reason: collision with root package name */
    public int f21660c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f21661d;

    public F(G g8, K k10) {
        this.f21661d = g8;
        this.f21658a = k10;
    }

    public final void b(boolean z5) {
        if (z5 == this.f21659b) {
            return;
        }
        this.f21659b = z5;
        int i10 = z5 ? 1 : -1;
        G g8 = this.f21661d;
        g8.changeActiveCounter(i10);
        if (this.f21659b) {
            g8.dispatchingValue(this);
        }
    }

    public void c() {
    }

    public boolean d(InterfaceC1349x interfaceC1349x) {
        return false;
    }

    public abstract boolean e();
}

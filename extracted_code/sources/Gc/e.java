package Gc;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public int f5727a;

    public e(int i10) {
        this.f5727a = i10;
    }

    public void a(int i10) {
        this.f5727a = i10 | this.f5727a;
    }

    public boolean b(int i10) {
        return (this.f5727a & i10) == i10;
    }

    public abstract int d();

    public abstract int e();

    public abstract int g();

    public abstract int h();

    public abstract int j();
}

package c3;

/* renamed from: c3.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1561e {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1557a f23438a;

    /* renamed from: b, reason: collision with root package name */
    public long f23439b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23440c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23441d;

    public C1561e(AbstractC1557a abstractC1557a) {
        abstractC1557a.getClass();
        this.f23438a = abstractC1557a;
        this.f23440c = true;
        this.f23439b = Long.MIN_VALUE;
    }

    public final C1564h a() {
        this.f23441d = true;
        return new C1564h(this);
    }

    public final void b() {
        P4.y.x(!this.f23441d);
    }

    public final void c() {
        P4.y.x(!this.f23441d);
    }

    public final void d(boolean z5) {
        P4.y.x(!this.f23441d);
        this.f23440c = z5;
    }

    public final void e(long j10) {
        P4.y.x(!this.f23441d);
        this.f23439b = j10;
    }

    public final void f() {
        P4.y.x(!this.f23441d);
    }

    public final void g() {
        P4.y.x(!this.f23441d);
    }
}

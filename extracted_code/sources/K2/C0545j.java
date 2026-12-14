package K2;

/* renamed from: K2.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0545j {

    /* renamed from: a, reason: collision with root package name */
    public boolean f9001a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9002b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9003c;

    /* renamed from: d, reason: collision with root package name */
    public int f9004d = 0;

    public final C0546k a() {
        if (this.f9001a || !(this.f9002b || this.f9003c)) {
            return new C0546k(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
    }

    public final void b(int i10) {
        this.f9004d = i10;
    }

    public final void c(boolean z5) {
        this.f9001a = z5;
    }

    public final void d(boolean z5) {
        this.f9002b = z5;
    }

    public final void e(boolean z5) {
        this.f9003c = z5;
    }
}

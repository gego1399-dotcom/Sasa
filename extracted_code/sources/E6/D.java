package E6;

/* loaded from: classes3.dex */
public final class D implements E, Z6.b {

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.auth.api.signin.internal.i f3968e = Z6.c.a(20, new v(1));

    /* renamed from: a, reason: collision with root package name */
    public final Z6.d f3969a = new Z6.d();

    /* renamed from: b, reason: collision with root package name */
    public E f3970b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3971c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3972d;

    @Override // Z6.b
    public final Z6.d a() {
        return this.f3969a;
    }

    @Override // E6.E
    public final synchronized void b() {
        this.f3969a.a();
        this.f3972d = true;
        if (!this.f3971c) {
            this.f3970b.b();
            this.f3970b = null;
            f3968e.a(this);
        }
    }

    @Override // E6.E
    public final Class c() {
        return this.f3970b.c();
    }

    public final synchronized void d() {
        this.f3969a.a();
        if (!this.f3971c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f3971c = false;
        if (this.f3972d) {
            b();
        }
    }

    @Override // E6.E
    public final Object get() {
        return this.f3970b.get();
    }

    @Override // E6.E
    public final int getSize() {
        return this.f3970b.getSize();
    }
}

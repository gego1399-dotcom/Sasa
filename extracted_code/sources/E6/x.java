package E6;

/* loaded from: classes3.dex */
public final class x implements E {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4120a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4121b;

    /* renamed from: c, reason: collision with root package name */
    public final E f4122c;

    /* renamed from: d, reason: collision with root package name */
    public final w f4123d;

    /* renamed from: e, reason: collision with root package name */
    public final C6.f f4124e;

    /* renamed from: f, reason: collision with root package name */
    public int f4125f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4126g;

    public x(E e10, boolean z5, boolean z6, C6.f fVar, w wVar) {
        Y6.g.c(e10, "Argument must not be null");
        this.f4122c = e10;
        this.f4120a = z5;
        this.f4121b = z6;
        this.f4124e = fVar;
        Y6.g.c(wVar, "Argument must not be null");
        this.f4123d = wVar;
    }

    public final synchronized void a() {
        if (this.f4126g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f4125f++;
    }

    @Override // E6.E
    public final synchronized void b() {
        if (this.f4125f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f4126g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f4126g = true;
        if (this.f4121b) {
            this.f4122c.b();
        }
    }

    @Override // E6.E
    public final Class c() {
        return this.f4122c.c();
    }

    public final void d() {
        boolean z5;
        synchronized (this) {
            int i10 = this.f4125f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z5 = true;
            int i11 = i10 - 1;
            this.f4125f = i11;
            if (i11 != 0) {
                z5 = false;
            }
        }
        if (z5) {
            ((o) this.f4123d).d(this.f4124e, this);
        }
    }

    @Override // E6.E
    public final Object get() {
        return this.f4122c.get();
    }

    @Override // E6.E
    public final int getSize() {
        return this.f4122c.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f4120a + ", listener=" + this.f4123d + ", key=" + this.f4124e + ", acquired=" + this.f4125f + ", isRecycled=" + this.f4126g + ", resource=" + this.f4122c + '}';
    }
}

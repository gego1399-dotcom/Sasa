package k3;

/* renamed from: k3.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4014e implements y {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4016g f50445a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50446b;

    /* renamed from: c, reason: collision with root package name */
    public final long f50447c;

    /* renamed from: d, reason: collision with root package name */
    public final long f50448d;

    /* renamed from: e, reason: collision with root package name */
    public final long f50449e;

    /* renamed from: f, reason: collision with root package name */
    public final long f50450f;

    public C4014e(InterfaceC4016g interfaceC4016g, long j10, long j11, long j12, long j13, long j14) {
        this.f50445a = interfaceC4016g;
        this.f50446b = j10;
        this.f50447c = j11;
        this.f50448d = j12;
        this.f50449e = j13;
        this.f50450f = j14;
    }

    @Override // k3.y
    public final x c(long j10) {
        z zVar = new z(j10, C4015f.a(this.f50445a.b(j10), 0L, this.f50447c, this.f50448d, this.f50449e, this.f50450f));
        return new x(zVar, zVar);
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // k3.y
    public final long g() {
        return this.f50446b;
    }
}

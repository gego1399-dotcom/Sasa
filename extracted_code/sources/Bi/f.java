package Bi;

/* loaded from: classes4.dex */
public final class f extends Pi.e {

    /* renamed from: g, reason: collision with root package name */
    public static final D2.a f2051g = new D2.a("Before", 1, false);

    /* renamed from: h, reason: collision with root package name */
    public static final D2.a f2052h = new D2.a("State", 1, false);

    /* renamed from: i, reason: collision with root package name */
    public static final D2.a f2053i = new D2.a("Transform", 1, false);

    /* renamed from: j, reason: collision with root package name */
    public static final D2.a f2054j = new D2.a("Render", 1, false);

    /* renamed from: k, reason: collision with root package name */
    public static final D2.a f2055k = new D2.a("Send", 1, false);

    /* renamed from: l, reason: collision with root package name */
    public static final D2.a f2056l = new D2.a("Before", 1, false);
    public static final D2.a m = new D2.a("State", 1, false);
    public static final D2.a n = new D2.a("Monitoring", 1, false);

    /* renamed from: o, reason: collision with root package name */
    public static final D2.a f2057o = new D2.a("Engine", 1, false);

    /* renamed from: p, reason: collision with root package name */
    public static final D2.a f2058p = new D2.a("Receive", 1, false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2059e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2060f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i10) {
        super(f2051g, f2052h, f2053i, f2054j, f2055k);
        this.f2059e = i10;
        switch (i10) {
            case 1:
                super(f2056l, m, n, f2057o, f2058p);
                this.f2060f = true;
                break;
            default:
                this.f2060f = true;
                break;
        }
    }

    @Override // Pi.e
    public final boolean d() {
        switch (this.f2059e) {
        }
        return this.f2060f;
    }
}

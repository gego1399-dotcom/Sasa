package Ci;

/* loaded from: classes4.dex */
public final class b extends Pi.e {

    /* renamed from: g, reason: collision with root package name */
    public static final D2.a f2742g = new D2.a("Before", 1, false);

    /* renamed from: h, reason: collision with root package name */
    public static final D2.a f2743h = new D2.a("State", 1, false);

    /* renamed from: i, reason: collision with root package name */
    public static final D2.a f2744i = new D2.a("After", 1, false);

    /* renamed from: j, reason: collision with root package name */
    public static final D2.a f2745j = new D2.a("Receive", 1, false);

    /* renamed from: k, reason: collision with root package name */
    public static final D2.a f2746k = new D2.a("Parse", 1, false);

    /* renamed from: l, reason: collision with root package name */
    public static final D2.a f2747l = new D2.a("Transform", 1, false);
    public static final D2.a m = new D2.a("State", 1, false);
    public static final D2.a n = new D2.a("After", 1, false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2748e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2749f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i10) {
        super(f2742g, f2743h, f2744i);
        this.f2748e = i10;
        switch (i10) {
            case 1:
                super(f2745j, f2746k, f2747l, m, n);
                this.f2749f = true;
                break;
            default:
                this.f2749f = true;
                break;
        }
    }

    @Override // Pi.e
    public final boolean d() {
        switch (this.f2748e) {
        }
        return this.f2749f;
    }
}

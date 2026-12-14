package E3;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public i f3938a;

    /* renamed from: b, reason: collision with root package name */
    public long f3939b;

    /* renamed from: c, reason: collision with root package name */
    public long f3940c;

    /* renamed from: d, reason: collision with root package name */
    public int f3941d;

    /* renamed from: e, reason: collision with root package name */
    public int f3942e;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3948k;
    public y m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f3950o;

    /* renamed from: p, reason: collision with root package name */
    public long f3951p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3952q;

    /* renamed from: f, reason: collision with root package name */
    public long[] f3943f = new long[0];

    /* renamed from: g, reason: collision with root package name */
    public int[] f3944g = new int[0];

    /* renamed from: h, reason: collision with root package name */
    public int[] f3945h = new int[0];

    /* renamed from: i, reason: collision with root package name */
    public long[] f3946i = new long[0];

    /* renamed from: j, reason: collision with root package name */
    public boolean[] f3947j = new boolean[0];

    /* renamed from: l, reason: collision with root package name */
    public boolean[] f3949l = new boolean[0];
    public final C2.y n = new C2.y();

    public final void a(C2.y yVar) {
        C2.y yVar2 = this.n;
        yVar.k(0, yVar2.f2401c, yVar2.f2399a);
        yVar2.M(0);
        this.f3950o = false;
    }

    public final void b(k3.o oVar) {
        C2.y yVar = this.n;
        oVar.readFully(yVar.f2399a, 0, yVar.f2401c);
        yVar.M(0);
        this.f3950o = false;
    }

    public final void c(int i10) {
        this.n.J(i10);
        this.f3948k = true;
        this.f3950o = true;
    }

    public final void d(int i10, int i11) {
        this.f3941d = i10;
        this.f3942e = i11;
        if (this.f3944g.length < i10) {
            this.f3943f = new long[i10];
            this.f3944g = new int[i10];
        }
        if (this.f3945h.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f3945h = new int[i12];
            this.f3946i = new long[i12];
            this.f3947j = new boolean[i12];
            this.f3949l = new boolean[i12];
        }
    }
}

package sk;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: k, reason: collision with root package name */
    public static final r f54939k = new r(false, false, false, false, false, new r(false, false, false, false, false, null, false, null, null, 1023), false, null, null, 988);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f54940a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54941b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f54942c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f54943d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f54944e;

    /* renamed from: f, reason: collision with root package name */
    public final r f54945f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f54946g;

    /* renamed from: h, reason: collision with root package name */
    public final r f54947h;

    /* renamed from: i, reason: collision with root package name */
    public final r f54948i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f54949j;

    public r(boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, r rVar, boolean z13, r rVar2, r rVar3, int i10) {
        z5 = (i10 & 1) != 0 ? true : z5;
        z6 = (i10 & 2) != 0 ? true : z6;
        z10 = (i10 & 4) != 0 ? false : z10;
        z11 = (i10 & 8) != 0 ? false : z11;
        z12 = (i10 & 16) != 0 ? false : z12;
        rVar = (i10 & 32) != 0 ? null : rVar;
        z13 = (i10 & 64) != 0 ? true : z13;
        rVar2 = (i10 & 128) != 0 ? rVar : rVar2;
        rVar3 = (i10 & 256) != 0 ? rVar : rVar3;
        boolean z14 = (i10 & 512) == 0;
        this.f54940a = z5;
        this.f54941b = z6;
        this.f54942c = z10;
        this.f54943d = z11;
        this.f54944e = z12;
        this.f54945f = rVar;
        this.f54946g = z13;
        this.f54947h = rVar2;
        this.f54948i = rVar3;
        this.f54949j = z14;
    }
}

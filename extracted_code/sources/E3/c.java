package E3;

import k3.AbstractC4010a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f3783a;

    /* renamed from: b, reason: collision with root package name */
    public int f3784b;

    /* renamed from: c, reason: collision with root package name */
    public int f3785c;

    /* renamed from: d, reason: collision with root package name */
    public long f3786d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3787e;

    /* renamed from: f, reason: collision with root package name */
    public final C2.y f3788f;

    /* renamed from: g, reason: collision with root package name */
    public final C2.y f3789g;

    /* renamed from: h, reason: collision with root package name */
    public int f3790h;

    /* renamed from: i, reason: collision with root package name */
    public int f3791i;

    public c(C2.y yVar, C2.y yVar2, boolean z5) {
        this.f3789g = yVar;
        this.f3788f = yVar2;
        this.f3787e = z5;
        yVar2.M(12);
        this.f3783a = yVar2.D();
        yVar.M(12);
        this.f3791i = yVar.D();
        AbstractC4010a.c("first_chunk must be 1", yVar.m() == 1);
        this.f3784b = -1;
    }

    public final boolean a() {
        int i10 = this.f3784b + 1;
        this.f3784b = i10;
        if (i10 == this.f3783a) {
            return false;
        }
        boolean z5 = this.f3787e;
        C2.y yVar = this.f3788f;
        this.f3786d = z5 ? yVar.F() : yVar.B();
        if (this.f3784b == this.f3790h) {
            C2.y yVar2 = this.f3789g;
            this.f3785c = yVar2.D();
            yVar2.N(4);
            int i11 = this.f3791i - 1;
            this.f3791i = i11;
            this.f3790h = i11 > 0 ? yVar2.D() - 1 : -1;
        }
        return true;
    }
}

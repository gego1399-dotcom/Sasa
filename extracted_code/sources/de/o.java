package de;

/* loaded from: classes3.dex */
public final class o implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public C2957h f42416a;

    /* renamed from: b, reason: collision with root package name */
    public ai.l f42417b;

    /* renamed from: c, reason: collision with root package name */
    public C2960k f42418c;

    /* renamed from: d, reason: collision with root package name */
    public int f42419d;

    /* renamed from: e, reason: collision with root package name */
    public long f42420e;

    /* renamed from: f, reason: collision with root package name */
    public int f42421f;

    /* renamed from: g, reason: collision with root package name */
    public Yd.c f42422g;

    /* renamed from: h, reason: collision with root package name */
    public long f42423h;

    /* renamed from: i, reason: collision with root package name */
    public le.r f42424i;

    /* renamed from: j, reason: collision with root package name */
    public le.r f42425j;

    /* renamed from: k, reason: collision with root package name */
    public le.r f42426k;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j10 = this.f42420e;
        long j11 = ((o) obj).f42420e;
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }
}

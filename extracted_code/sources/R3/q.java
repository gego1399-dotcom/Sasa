package R3;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final k3.F f13635a;

    /* renamed from: b, reason: collision with root package name */
    public long f13636b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13637c;

    /* renamed from: d, reason: collision with root package name */
    public int f13638d;

    /* renamed from: e, reason: collision with root package name */
    public long f13639e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13640f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13641g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13642h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13643i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13644j;

    /* renamed from: k, reason: collision with root package name */
    public long f13645k;

    /* renamed from: l, reason: collision with root package name */
    public long f13646l;
    public boolean m;

    public q(k3.F f6) {
        this.f13635a = f6;
    }

    public final void a(int i10) {
        long j10 = this.f13646l;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f13636b;
            long j12 = this.f13645k;
            if (j11 == j12) {
                return;
            }
            int i11 = (int) (j11 - j12);
            this.f13635a.d(j10, this.m ? 1 : 0, i11, i10, null);
        }
    }
}

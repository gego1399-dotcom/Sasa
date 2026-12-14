package R3;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final k3.F f13571a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13572b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13573c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13574d;

    /* renamed from: e, reason: collision with root package name */
    public int f13575e;

    /* renamed from: f, reason: collision with root package name */
    public int f13576f;

    /* renamed from: g, reason: collision with root package name */
    public long f13577g;

    /* renamed from: h, reason: collision with root package name */
    public long f13578h;

    public l(k3.F f6) {
        this.f13571a = f6;
    }

    public final void a(int i10, int i11, byte[] bArr) {
        if (this.f13573c) {
            int i12 = this.f13576f;
            int i13 = (i10 + 1) - i12;
            if (i13 >= i11) {
                this.f13576f = (i11 - i10) + i12;
            } else {
                this.f13574d = ((bArr[i13] & 192) >> 6) == 0;
                this.f13573c = false;
            }
        }
    }

    public final void b(int i10, long j10, boolean z5) {
        P4.y.x(this.f13578h != -9223372036854775807L);
        if (this.f13575e == 182 && z5 && this.f13572b) {
            this.f13571a.d(this.f13578h, this.f13574d ? 1 : 0, (int) (j10 - this.f13577g), i10, null);
        }
        if (this.f13575e != 179) {
            this.f13577g = j10;
        }
    }
}

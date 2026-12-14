package k3;

/* loaded from: classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f50397a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    public boolean f50398b;

    /* renamed from: c, reason: collision with root package name */
    public int f50399c;

    /* renamed from: d, reason: collision with root package name */
    public long f50400d;

    /* renamed from: e, reason: collision with root package name */
    public int f50401e;

    /* renamed from: f, reason: collision with root package name */
    public int f50402f;

    /* renamed from: g, reason: collision with root package name */
    public int f50403g;

    public final void a(F f6, E e10) {
        if (this.f50399c > 0) {
            f6.d(this.f50400d, this.f50401e, this.f50402f, this.f50403g, e10);
            this.f50399c = 0;
        }
    }

    public final void b() {
        this.f50398b = false;
        this.f50399c = 0;
    }

    public final void c(F f6, long j10, int i10, int i11, int i12, E e10) {
        P4.y.w("TrueHD chunk samples must be contiguous in the sample queue.", this.f50403g <= i11 + i12);
        if (this.f50398b) {
            int i13 = this.f50399c;
            int i14 = i13 + 1;
            this.f50399c = i14;
            if (i13 == 0) {
                this.f50400d = j10;
                this.f50401e = i10;
                this.f50402f = 0;
            }
            this.f50402f += i11;
            this.f50403g = i12;
            if (i14 >= 16) {
                a(f6, e10);
            }
        }
    }

    public final void d(o oVar) {
        if (this.f50398b) {
            return;
        }
        byte[] bArr = this.f50397a;
        oVar.b(0, 10, bArr);
        oVar.p();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b7 = bArr[7];
            if ((b7 & 254) == 186) {
                r1 = 40 << ((bArr[((b7 & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (r1 == 0) {
            return;
        }
        this.f50398b = true;
    }
}

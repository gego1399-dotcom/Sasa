package i3;

import java.util.Arrays;

/* renamed from: i3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3668d {

    /* renamed from: a, reason: collision with root package name */
    public long f46699a;

    /* renamed from: b, reason: collision with root package name */
    public long f46700b;

    /* renamed from: c, reason: collision with root package name */
    public long f46701c;

    /* renamed from: d, reason: collision with root package name */
    public long f46702d;

    /* renamed from: e, reason: collision with root package name */
    public long f46703e;

    /* renamed from: f, reason: collision with root package name */
    public long f46704f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f46705g = new boolean[15];

    /* renamed from: h, reason: collision with root package name */
    public int f46706h;

    public final boolean a() {
        return this.f46702d > 15 && this.f46706h == 0;
    }

    public final void b(long j10) {
        long j11 = this.f46702d;
        if (j11 == 0) {
            this.f46699a = j10;
        } else if (j11 == 1) {
            long j12 = j10 - this.f46699a;
            this.f46700b = j12;
            this.f46704f = j12;
            this.f46703e = 1L;
        } else {
            long j13 = j10 - this.f46701c;
            int i10 = (int) (j11 % 15);
            long abs = Math.abs(j13 - this.f46700b);
            boolean[] zArr = this.f46705g;
            if (abs <= 1000000) {
                this.f46703e++;
                this.f46704f += j13;
                if (zArr[i10]) {
                    zArr[i10] = false;
                    this.f46706h--;
                }
            } else if (!zArr[i10]) {
                zArr[i10] = true;
                this.f46706h++;
            }
        }
        this.f46702d++;
        this.f46701c = j10;
    }

    public final void c() {
        this.f46702d = 0L;
        this.f46703e = 0L;
        this.f46704f = 0L;
        this.f46706h = 0;
        Arrays.fill(this.f46705g, false);
    }
}

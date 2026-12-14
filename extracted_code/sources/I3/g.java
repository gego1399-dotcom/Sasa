package I3;

import P4.y;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f7451a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7452b;

    /* renamed from: c, reason: collision with root package name */
    public int f7453c;

    /* renamed from: d, reason: collision with root package name */
    public int f7454d;

    public g(byte[] bArr) {
        this.f7451a = bArr;
        this.f7452b = bArr.length;
    }

    public boolean a() {
        boolean z5 = (((this.f7451a[this.f7453c] & 255) >> this.f7454d) & 1) == 1;
        c(1);
        return z5;
    }

    public int b(int i10) {
        int i11 = this.f7453c;
        int min = Math.min(i10, 8 - this.f7454d);
        int i12 = i11 + 1;
        byte[] bArr = this.f7451a;
        int i13 = ((bArr[i11] & 255) >> this.f7454d) & (255 >> (8 - min));
        while (min < i10) {
            i13 |= (bArr[i12] & 255) << min;
            min += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        c(i10);
        return i14;
    }

    public void c(int i10) {
        int i11;
        int i12 = i10 / 8;
        int i13 = this.f7453c + i12;
        this.f7453c = i13;
        int i14 = (i10 - (i12 * 8)) + this.f7454d;
        this.f7454d = i14;
        boolean z5 = true;
        if (i14 > 7) {
            this.f7453c = i13 + 1;
            this.f7454d = i14 - 8;
        }
        int i15 = this.f7453c;
        if (i15 < 0 || (i15 >= (i11 = this.f7452b) && (i15 != i11 || this.f7454d != 0))) {
            z5 = false;
        }
        y.x(z5);
    }

    public g(int i10, int i11) {
        this.f7452b = i10;
        this.f7453c = i11;
        this.f7451a = new byte[(i11 * 2) - 1];
        this.f7454d = 0;
    }
}

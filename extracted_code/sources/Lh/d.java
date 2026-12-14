package Lh;

import k3.AbstractC4011b;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f9847a;

    /* renamed from: b, reason: collision with root package name */
    public String f9848b;

    /* renamed from: c, reason: collision with root package name */
    public int f9849c;

    /* renamed from: d, reason: collision with root package name */
    public int f9850d;

    /* renamed from: e, reason: collision with root package name */
    public int f9851e;

    /* renamed from: f, reason: collision with root package name */
    public int f9852f;

    /* renamed from: g, reason: collision with root package name */
    public int f9853g;

    public boolean a(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if ((i10 & (-2097152)) != -2097152 || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return false;
        }
        this.f9847a = i11;
        this.f9848b = AbstractC4011b.f50420q[3 - i12];
        int i16 = AbstractC4011b.f50421r[i14];
        this.f9850d = i16;
        if (i11 == 2) {
            this.f9850d = i16 / 2;
        } else if (i11 == 0) {
            this.f9850d = i16 / 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalArgumentException();
                }
                i15 = 384;
            }
            i15 = 1152;
        } else {
            if (i11 != 3) {
                i15 = 576;
            }
            i15 = 1152;
        }
        this.f9853g = i15;
        if (i12 == 3) {
            int i18 = i11 == 3 ? AbstractC4011b.f50422s[i13 - 1] : AbstractC4011b.f50423t[i13 - 1];
            this.f9852f = i18;
            this.f9849c = (((i18 * 12) / this.f9850d) + i17) * 4;
        } else {
            if (i11 == 3) {
                int i19 = i12 == 2 ? AbstractC4011b.u[i13 - 1] : AbstractC4011b.f50424v[i13 - 1];
                this.f9852f = i19;
                this.f9849c = ((i19 * 144) / this.f9850d) + i17;
            } else {
                int i20 = AbstractC4011b.f50425w[i13 - 1];
                this.f9852f = i20;
                this.f9849c = (((i12 == 1 ? 72 : 144) * i20) / this.f9850d) + i17;
            }
        }
        this.f9851e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}

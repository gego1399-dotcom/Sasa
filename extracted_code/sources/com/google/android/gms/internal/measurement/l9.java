package com.google.android.gms.internal.measurement;

import java.util.Set;

/* loaded from: classes3.dex */
public final class l9 extends AbstractC2134c {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC2184h f30305b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC2184h f30306c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f30307d;

    /* renamed from: e, reason: collision with root package name */
    public final int f30308e;

    public l9(AbstractC2184h abstractC2184h, AbstractC2184h abstractC2184h2) {
        this.f30305b = abstractC2184h;
        this.f30306c = abstractC2184h2;
        int a2 = abstractC2184h2.a();
        if (!(a2 <= 28)) {
            throw new IllegalArgumentException("metadata size too large");
        }
        int[] iArr = new int[a2];
        this.f30307d = iArr;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < a2) {
            P8 d7 = d(i10);
            long j11 = d7.f29934e | j10;
            if (j11 == j10) {
                int i12 = 0;
                while (true) {
                    if (i12 >= i11) {
                        i12 = -1;
                        break;
                    } else if (d7.equals(d(iArr[i12] & 31))) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 != -1) {
                    iArr[i12] = d7.f29932c ? iArr[i12] | (1 << (i10 + 4)) : i10;
                    i10++;
                    j10 = j11;
                }
            }
            iArr[i11] = i10;
            i11++;
            i10++;
            j10 = j11;
        }
        this.f30308e = i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134c
    public final void a(i9 i9Var, c9 c9Var) {
        for (int i10 = 0; i10 < this.f30308e; i10++) {
            int i11 = this.f30307d[i10];
            P8 d7 = d(i11 & 31);
            if (d7.f29932c) {
                i9Var.b(d7, new k9(this, d7, i11), c9Var);
            } else {
                AbstractC2184h abstractC2184h = this.f30305b;
                int a2 = abstractC2184h.a();
                if (i11 >= a2) {
                    abstractC2184h = this.f30306c;
                    i11 -= a2;
                }
                i9Var.a(d7, d7.f29931b.cast(abstractC2184h.d(i11)), c9Var);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134c
    public final int b() {
        return this.f30308e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134c
    public final Set c() {
        return new Ak.J(3, this);
    }

    public final P8 d(int i10) {
        AbstractC2184h abstractC2184h = this.f30305b;
        int a2 = abstractC2184h.a();
        return i10 >= a2 ? this.f30306c.c(i10 - a2) : abstractC2184h.c(i10);
    }
}

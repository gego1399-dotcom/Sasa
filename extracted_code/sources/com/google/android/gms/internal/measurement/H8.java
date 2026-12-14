package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class H8 extends AbstractC2184h {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f29728d;

    /* renamed from: e, reason: collision with root package name */
    public int f29729e;

    @Override // com.google.android.gms.internal.measurement.AbstractC2184h
    public final int a() {
        return this.f29729e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2184h
    public final P8 c(int i10) {
        if (i10 < this.f29729e) {
            return (P8) this.f29728d[i10 + i10];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2184h
    public final Object d(int i10) {
        if (i10 < this.f29729e) {
            return this.f29728d[i10 + i10 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2184h
    public final Object e(P8 p82) {
        int g8 = g(p82);
        if (g8 == -1) {
            return null;
        }
        return p82.f29931b.cast(this.f29728d[g8 + g8 + 1]);
    }

    public final void f(P8 p82, Object obj) {
        int g8;
        if (!p82.f29932c && (g8 = g(p82)) != -1) {
            AbstractC2280q5.a(obj, "metadata value");
            this.f29728d[g8 + g8 + 1] = obj;
            return;
        }
        int i10 = this.f29729e + 1;
        Object[] objArr = this.f29728d;
        int length = objArr.length;
        if (i10 + i10 > length) {
            this.f29728d = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.f29728d;
        int i11 = this.f29729e;
        int i12 = i11 + i11;
        objArr2[i12] = p82;
        AbstractC2280q5.a(obj, "metadata value");
        objArr2[i12 + 1] = obj;
        this.f29729e++;
    }

    public final int g(P8 p82) {
        for (int i10 = 0; i10 < this.f29729e; i10++) {
            if (this.f29728d[i10 + i10].equals(p82)) {
                return i10;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata{");
        for (int i10 = 0; i10 < this.f29729e; i10++) {
            sb2.append(" '");
            sb2.append(c(i10));
            sb2.append("': ");
            sb2.append(d(i10));
        }
        sb2.append(" }");
        return sb2.toString();
    }
}

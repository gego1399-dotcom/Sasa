package ld;

import P4.y;
import java.io.Serializable;
import java.util.Arrays;

/* renamed from: ld.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4152a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final C4152a f51380c = new C4152a(new int[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f51381a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51382b;

    public C4152a(int[] iArr) {
        int length = iArr.length;
        this.f51381a = iArr;
        this.f51382b = length;
    }

    public final boolean equals(Object obj) {
        C4152a c4152a;
        int i10;
        int i11;
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C4152a) && (i11 = this.f51382b) == (i10 = (c4152a = (C4152a) obj).f51382b)) {
            for (int i12 = 0; i12 < i11; i12++) {
                y.n(i12, i11);
                int i13 = this.f51381a[i12];
                y.n(i12, i10);
                if (i13 == c4152a.f51381a[i12]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f51382b; i11++) {
            i10 = (i10 * 31) + this.f51381a[i11];
        }
        return i10;
    }

    public Object readResolve() {
        return this.f51382b == 0 ? f51380c : this;
    }

    public final String toString() {
        int i10 = this.f51382b;
        if (i10 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i10 * 5);
        sb2.append('[');
        int[] iArr = this.f51381a;
        sb2.append(iArr[0]);
        for (int i11 = 1; i11 < i10; i11++) {
            sb2.append(", ");
            sb2.append(iArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Object writeReplace() {
        int[] iArr = this.f51381a;
        int length = iArr.length;
        int i10 = this.f51382b;
        return i10 < length ? new C4152a(Arrays.copyOfRange(iArr, 0, i10)) : this;
    }
}

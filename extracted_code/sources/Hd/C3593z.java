package hd;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: hd.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3593z extends k0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparator[] f46360a;

    public C3593z(C3584p c3584p, C3584p c3584p2) {
        this.f46360a = new Comparator[]{c3584p, c3584p2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f46360a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i10].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3593z) {
            return Arrays.equals(this.f46360a, ((C3593z) obj).f46360a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f46360a);
    }

    public final String toString() {
        return A.B.q(new StringBuilder("Ordering.compound("), Arrays.toString(this.f46360a), ")");
    }
}

package k3;

import java.util.Arrays;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final int f50393a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f50394b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50395c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50396d;

    public E(byte[] bArr, int i10, int i11, int i12) {
        this.f50393a = i10;
        this.f50394b = bArr;
        this.f50395c = i11;
        this.f50396d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E.class == obj.getClass()) {
            E e10 = (E) obj;
            if (this.f50393a == e10.f50393a && this.f50395c == e10.f50395c && this.f50396d == e10.f50396d && Arrays.equals(this.f50394b, e10.f50394b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC4307q.d(this.f50393a * 31, 31, this.f50394b) + this.f50395c) * 31) + this.f50396d;
    }
}

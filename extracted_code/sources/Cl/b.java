package cl;

import Rj.J;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* loaded from: classes4.dex */
public final class b implements Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final b f24113c = new b(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f24114a;

    /* renamed from: b, reason: collision with root package name */
    public final long f24115b;

    public b(long j10, long j11) {
        this.f24114a = j10;
        this.f24115b = j11;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        c cVar = new c();
        cVar.f24116a = this.f24114a;
        cVar.f24117b = this.f24115b;
        return cVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b other = (b) obj;
        Intrinsics.d(other, "other");
        long j10 = other.f24114a;
        long j11 = this.f24114a;
        return j11 != j10 ? Long.compareUnsigned(j11, j10) : Long.compareUnsigned(this.f24115b, other.f24115b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24114a == bVar.f24114a && this.f24115b == bVar.f24115b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24114a ^ this.f24115b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        J.s(this.f24114a, bArr, 0, 0, 4);
        bArr[8] = 45;
        J.s(this.f24114a, bArr, 9, 4, 6);
        bArr[13] = 45;
        J.s(this.f24114a, bArr, 14, 6, 8);
        bArr[18] = 45;
        J.s(this.f24115b, bArr, 19, 0, 2);
        bArr[23] = 45;
        J.s(this.f24115b, bArr, 24, 2, 8);
        return p.b1(bArr);
    }
}

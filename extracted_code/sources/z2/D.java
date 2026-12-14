package z2;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC5374C[] f58760a;

    /* renamed from: b, reason: collision with root package name */
    public final long f58761b;

    public D(InterfaceC5374C... interfaceC5374CArr) {
        this(-9223372036854775807L, interfaceC5374CArr);
    }

    public final D a(InterfaceC5374C... interfaceC5374CArr) {
        if (interfaceC5374CArr.length == 0) {
            return this;
        }
        String str = C2.P.f2293a;
        InterfaceC5374C[] interfaceC5374CArr2 = this.f58760a;
        Object[] copyOf = Arrays.copyOf(interfaceC5374CArr2, interfaceC5374CArr2.length + interfaceC5374CArr.length);
        System.arraycopy(interfaceC5374CArr, 0, copyOf, interfaceC5374CArr2.length, interfaceC5374CArr.length);
        return new D(this.f58761b, (InterfaceC5374C[]) copyOf);
    }

    public final D b(D d7) {
        return d7 == null ? this : a(d7.f58760a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && D.class == obj.getClass()) {
            D d7 = (D) obj;
            if (Arrays.equals(this.f58760a, d7.f58760a) && this.f58761b == d7.f58761b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return jc.g.E(this.f58761b) + (Arrays.hashCode(this.f58760a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("entries=");
        sb2.append(Arrays.toString(this.f58760a));
        long j10 = this.f58761b;
        if (j10 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j10;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public D(long j10, InterfaceC5374C... interfaceC5374CArr) {
        this.f58761b = j10;
        this.f58760a = interfaceC5374CArr;
    }

    public D(List list) {
        this((InterfaceC5374C[]) list.toArray(new InterfaceC5374C[0]));
    }
}

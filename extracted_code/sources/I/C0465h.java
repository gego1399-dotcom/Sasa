package I;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* renamed from: I.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0465h implements InterfaceC0464g, InterfaceC0466i {

    /* renamed from: a, reason: collision with root package name */
    public final float f6814a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6815b;

    /* renamed from: c, reason: collision with root package name */
    public final Function2 f6816c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6817d;

    public C0465h(float f6, boolean z5, Function2 function2) {
        this.f6814a = f6;
        this.f6815b = z5;
        this.f6816c = function2;
        this.f6817d = f6;
    }

    @Override // I.InterfaceC0464g, I.InterfaceC0466i
    public final float a() {
        return this.f6817d;
    }

    @Override // I.InterfaceC0466i
    public final void b(int i10, Q0.O o3, int[] iArr, int[] iArr2) {
        c(o3, i10, iArr, q1.t.f54259a, iArr2);
    }

    @Override // I.InterfaceC0464g
    public final void c(InterfaceC4633e interfaceC4633e, int i10, int[] iArr, q1.t tVar, int[] iArr2) {
        int i11;
        int i12;
        if (iArr.length == 0) {
            return;
        }
        int F5 = interfaceC4633e.F(this.f6814a);
        boolean z5 = this.f6815b && tVar == q1.t.f54260b;
        C0460c c0460c = AbstractC0467j.f6825a;
        if (z5) {
            i11 = 0;
            i12 = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i13 = iArr[length];
                int min = Math.min(i11, i10 - i13);
                iArr2[length] = min;
                i12 = Math.min(F5, (i10 - min) - i13);
                i11 = iArr2[length] + i13 + i12;
            }
        } else {
            int length2 = iArr.length;
            int i14 = 0;
            i11 = 0;
            i12 = 0;
            int i15 = 0;
            while (i14 < length2) {
                int i16 = iArr[i14];
                int min2 = Math.min(i11, i10 - i16);
                iArr2[i15] = min2;
                int min3 = Math.min(F5, (i10 - min2) - i16);
                int i17 = iArr2[i15] + i16 + min3;
                i14++;
                i12 = min3;
                i11 = i17;
                i15++;
            }
        }
        int i18 = i11 - i12;
        if (i18 < i10) {
            int intValue = ((Number) this.f6816c.invoke(Integer.valueOf(i10 - i18), tVar)).intValue();
            int length3 = iArr2.length;
            for (int i19 = 0; i19 < length3; i19++) {
                iArr2[i19] = iArr2[i19] + intValue;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0465h)) {
            return false;
        }
        C0465h c0465h = (C0465h) obj;
        return q1.i.a(this.f6814a, c0465h.f6814a) && this.f6815b == c0465h.f6815b && Intrinsics.areEqual(this.f6816c, c0465h.f6816c);
    }

    public final int hashCode() {
        return this.f6816c.hashCode() + A.B.h(Float.hashCode(this.f6814a) * 31, 31, this.f6815b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6815b ? "" : "Absolute");
        sb2.append("Arrangement#spacedAligned(");
        sb2.append((Object) q1.i.b(this.f6814a));
        sb2.append(", ");
        sb2.append(this.f6816c);
        sb2.append(')');
        return sb2.toString();
    }
}

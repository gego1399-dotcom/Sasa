package Qk;

import ak.InterfaceC1173Q;
import kotlin.jvm.internal.Intrinsics;
import ok.C4536a;

/* loaded from: classes4.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1173Q f13010a;

    /* renamed from: b, reason: collision with root package name */
    public final C4536a f13011b;

    public T(InterfaceC1173Q typeParameter, C4536a typeAttr) {
        Intrinsics.d(typeParameter, "typeParameter");
        Intrinsics.d(typeAttr, "typeAttr");
        this.f13010a = typeParameter;
        this.f13011b = typeAttr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T)) {
            return false;
        }
        T t9 = (T) obj;
        return Intrinsics.areEqual(t9.f13010a, this.f13010a) && Intrinsics.areEqual(t9.f13011b, this.f13011b);
    }

    public final int hashCode() {
        int hashCode = this.f13010a.hashCode();
        return this.f13011b.hashCode() + (hashCode * 31) + hashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.f13010a + ", typeAttr=" + this.f13011b + ')';
    }
}

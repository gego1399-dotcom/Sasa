package B;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class D0 implements C0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f974a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f975b;

    public D0(Object obj, Object obj2) {
        this.f974a = obj;
        this.f975b = obj2;
    }

    @Override // B.C0
    public final Object a() {
        return this.f975b;
    }

    @Override // B.C0
    public final Object b() {
        return this.f974a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c0 = (C0) obj;
        return Intrinsics.areEqual(this.f974a, c0.b()) && Intrinsics.areEqual(this.f975b, c0.a());
    }

    public final int hashCode() {
        Object obj = this.f974a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f975b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}

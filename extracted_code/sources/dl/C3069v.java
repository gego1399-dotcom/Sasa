package dl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3069v {

    /* renamed from: a, reason: collision with root package name */
    public final Object f43033a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3052l f43034b;

    /* renamed from: c, reason: collision with root package name */
    public final Kj.n f43035c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f43036d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f43037e;

    public C3069v(Object obj, InterfaceC3052l interfaceC3052l, Kj.n nVar, Object obj2, Throwable th2) {
        this.f43033a = obj;
        this.f43034b = interfaceC3052l;
        this.f43035c = nVar;
        this.f43036d = obj2;
        this.f43037e = th2;
    }

    public static C3069v a(C3069v c3069v, InterfaceC3052l interfaceC3052l, Throwable th2, int i10) {
        Object obj = c3069v.f43033a;
        if ((i10 & 2) != 0) {
            interfaceC3052l = c3069v.f43034b;
        }
        InterfaceC3052l interfaceC3052l2 = interfaceC3052l;
        Kj.n nVar = c3069v.f43035c;
        Object obj2 = c3069v.f43036d;
        if ((i10 & 16) != 0) {
            th2 = c3069v.f43037e;
        }
        return new C3069v(obj, interfaceC3052l2, nVar, obj2, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3069v)) {
            return false;
        }
        C3069v c3069v = (C3069v) obj;
        return Intrinsics.areEqual(this.f43033a, c3069v.f43033a) && Intrinsics.areEqual(this.f43034b, c3069v.f43034b) && Intrinsics.areEqual(this.f43035c, c3069v.f43035c) && Intrinsics.areEqual(this.f43036d, c3069v.f43036d) && Intrinsics.areEqual(this.f43037e, c3069v.f43037e);
    }

    public final int hashCode() {
        Object obj = this.f43033a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC3052l interfaceC3052l = this.f43034b;
        int hashCode2 = (hashCode + (interfaceC3052l == null ? 0 : interfaceC3052l.hashCode())) * 31;
        Kj.n nVar = this.f43035c;
        int hashCode3 = (hashCode2 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        Object obj2 = this.f43036d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f43037e;
        return hashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f43033a + ", cancelHandler=" + this.f43034b + ", onCancellation=" + this.f43035c + ", idempotentResume=" + this.f43036d + ", cancelCause=" + this.f43037e + ')';
    }

    public /* synthetic */ C3069v(Object obj, InterfaceC3052l interfaceC3052l, Kj.n nVar, Throwable th2, int i10) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC3052l, (i10 & 4) != 0 ? null : nVar, (Object) null, (i10 & 16) != 0 ? null : th2);
    }
}

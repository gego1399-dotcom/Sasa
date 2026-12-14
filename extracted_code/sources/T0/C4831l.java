package t0;

import Rh.C;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4831l implements InterfaceC4837r {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4837r f54992a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4837r f54993b;

    public C4831l(InterfaceC4837r interfaceC4837r, InterfaceC4837r interfaceC4837r2) {
        this.f54992a = interfaceC4837r;
        this.f54993b = interfaceC4837r2;
    }

    @Override // t0.InterfaceC4837r
    public final Object a(Object obj, Function2 function2) {
        return this.f54993b.a(this.f54992a.a(obj, function2), function2);
    }

    @Override // t0.InterfaceC4837r
    public final boolean b(Function1 function1) {
        return this.f54992a.b(function1) && this.f54993b.b(function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4831l)) {
            return false;
        }
        C4831l c4831l = (C4831l) obj;
        return Intrinsics.areEqual(this.f54992a, c4831l.f54992a) && Intrinsics.areEqual(this.f54993b, c4831l.f54993b);
    }

    public final int hashCode() {
        return (this.f54993b.hashCode() * 31) + this.f54992a.hashCode();
    }

    public final String toString() {
        return C.s(new StringBuilder("["), (String) a("", C4830k.f54991c), ']');
    }
}

package I;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: I.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0477u implements R0.c {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f6900a;

    /* renamed from: b, reason: collision with root package name */
    public p0 f6901b;

    public C0477u(Function1 function1) {
        this.f6900a = function1;
    }

    @Override // R0.c
    public final void e(R0.f fVar) {
        p0 p0Var = (p0) fVar.a(AbstractC0461d.f6800c);
        if (Intrinsics.areEqual(p0Var, this.f6901b)) {
            return;
        }
        this.f6901b = p0Var;
        this.f6900a.invoke(p0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0477u) && ((C0477u) obj).f6900a == this.f6900a;
    }

    public final int hashCode() {
        return this.f6900a.hashCode();
    }
}

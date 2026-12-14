package G8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f5608a;

    public h(W7.t tVar, int i10) {
        this.f5608a = (i10 & 2) != 0 ? null : tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f5608a, ((h) obj).f5608a);
        }
        return false;
    }

    public final int hashCode() {
        Function1 function1 = this.f5608a;
        if (function1 == null) {
            return 0;
        }
        return function1.hashCode();
    }

    public final String toString() {
        return "CardCvvComponentCallback(onReady=null, onChange=" + this.f5608a + ")";
    }
}

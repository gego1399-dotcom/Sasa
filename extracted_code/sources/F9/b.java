package F9;

import B.C0164u0;
import V7.K;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final W7.f f4999a;

    /* renamed from: b, reason: collision with root package name */
    public final W7.f f5000b;

    /* renamed from: c, reason: collision with root package name */
    public final Function2 f5001c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f5002d;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f5003e;

    public b(W7.f fVar, W7.f fVar2, K k10, U.f fVar3, C0164u0 c0164u0) {
        this.f4999a = fVar;
        this.f5000b = fVar2;
        this.f5001c = k10;
        this.f5002d = fVar3;
        this.f5003e = c0164u0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f4999a, bVar.f4999a) && Intrinsics.areEqual(this.f5000b, bVar.f5000b) && Intrinsics.areEqual(this.f5001c, bVar.f5001c) && Intrinsics.areEqual(this.f5002d, bVar.f5002d) && Intrinsics.areEqual(this.f5003e, bVar.f5003e);
    }

    public final int hashCode() {
        int hashCode = (this.f5000b.hashCode() + (this.f4999a.hashCode() * 31)) * 31;
        Function2 function2 = this.f5001c;
        int hashCode2 = (hashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1 function1 = this.f5002d;
        int hashCode3 = (hashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function12 = this.f5003e;
        return hashCode3 + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        return "RememberMeCallback(onChange=" + this.f4999a + ", onSubmit=" + this.f5000b + ", onTokenized=" + this.f5001c + ", handlePayButtonTap=" + this.f5002d + ", onCardBinChanged=" + this.f5003e + ")";
    }
}

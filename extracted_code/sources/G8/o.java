package G8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: j, reason: collision with root package name */
    public static final o f5625j = new o(null, null, null, null, null, null, null, 511);

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f5626a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f5627b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f5628c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f5629d;

    /* renamed from: e, reason: collision with root package name */
    public final Function2 f5630e;

    /* renamed from: f, reason: collision with root package name */
    public final Function2 f5631f;

    /* renamed from: g, reason: collision with root package name */
    public final Function1 f5632g;

    /* renamed from: h, reason: collision with root package name */
    public final Function2 f5633h;

    /* renamed from: i, reason: collision with root package name */
    public final Function2 f5634i;

    public o(Function1 function1, Function1 function12, Function1 function13, Function2 function2, Function2 function22, Function2 function23, Function1 function14, Function2 function24, Function2 function25) {
        this.f5626a = function1;
        this.f5627b = function12;
        this.f5628c = function13;
        this.f5629d = function2;
        this.f5630e = function22;
        this.f5631f = function23;
        this.f5632g = function14;
        this.f5633h = function24;
        this.f5634i = function25;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f5626a, oVar.f5626a) && Intrinsics.areEqual(this.f5627b, oVar.f5627b) && Intrinsics.areEqual(this.f5628c, oVar.f5628c) && Intrinsics.areEqual(this.f5629d, oVar.f5629d) && Intrinsics.areEqual(this.f5630e, oVar.f5630e) && Intrinsics.areEqual(this.f5631f, oVar.f5631f) && Intrinsics.areEqual(this.f5632g, oVar.f5632g) && Intrinsics.areEqual(this.f5633h, oVar.f5633h) && Intrinsics.areEqual(this.f5634i, oVar.f5634i);
    }

    public final int hashCode() {
        Function1 function1 = this.f5626a;
        int hashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1 function12 = this.f5627b;
        int hashCode2 = (hashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1 function13 = this.f5628c;
        int hashCode3 = (hashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function2 function2 = this.f5629d;
        int hashCode4 = (hashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2 function22 = this.f5630e;
        int hashCode5 = (hashCode4 + (function22 == null ? 0 : function22.hashCode())) * 31;
        Function2 function23 = this.f5631f;
        int hashCode6 = (hashCode5 + (function23 == null ? 0 : function23.hashCode())) * 31;
        Function1 function14 = this.f5632g;
        int hashCode7 = (hashCode6 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function2 function24 = this.f5633h;
        int hashCode8 = (hashCode7 + (function24 == null ? 0 : function24.hashCode())) * 31;
        Function2 function25 = this.f5634i;
        return hashCode8 + (function25 != null ? function25.hashCode() : 0);
    }

    public final String toString() {
        return "ComponentCallback(onReady=" + this.f5626a + ", onChange=" + this.f5627b + ", onSubmit=" + this.f5628c + ", onSuccess=" + this.f5629d + ", onError=" + this.f5630e + ", onTokenized=" + this.f5631f + ", onCardBinChanged=" + this.f5632g + ", handleSubmit=" + this.f5633h + ", handleTap=" + this.f5634i + ")";
    }

    public /* synthetic */ o(Mi.c cVar, Function1 function1, Function2 function2, Function2 function22, Function2 function23, Function1 function12, Function2 function24, int i10) {
        this((i10 & 1) != 0 ? null : cVar, (i10 & 2) != 0 ? null : function1, null, (i10 & 8) != 0 ? null : function2, (i10 & 16) != 0 ? null : function22, (i10 & 32) != 0 ? null : function23, (i10 & 64) != 0 ? null : function12, (i10 & 128) != 0 ? null : function24, null);
    }
}

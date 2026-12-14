package Y9;

import h0.InterfaceC3475b0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3475b0 f18689a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f18690b;

    /* renamed from: c, reason: collision with root package name */
    public final Function2 f18691c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f18692d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f18693e;

    public b(InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 maxLength, Function2 function2, Function2 function22, InterfaceC3475b0 interfaceC3475b02) {
        Intrinsics.d(maxLength, "maxLength");
        this.f18689a = interfaceC3475b0;
        this.f18690b = maxLength;
        this.f18691c = function2;
        this.f18692d = function22;
        this.f18693e = interfaceC3475b02;
    }

    public static b a(b bVar, InterfaceC3475b0 interfaceC3475b0, Function2 function2, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC3475b0 = bVar.f18689a;
        }
        InterfaceC3475b0 text = interfaceC3475b0;
        InterfaceC3475b0 maxLength = bVar.f18690b;
        Function2 function22 = bVar.f18691c;
        if ((i10 & 8) != 0) {
            function2 = bVar.f18692d;
        }
        InterfaceC3475b0 isError = bVar.f18693e;
        bVar.getClass();
        Intrinsics.d(text, "text");
        Intrinsics.d(maxLength, "maxLength");
        Intrinsics.d(isError, "isError");
        return new b(text, maxLength, function22, function2, isError);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f18689a, bVar.f18689a) && Intrinsics.areEqual(this.f18690b, bVar.f18690b) && Intrinsics.areEqual(this.f18691c, bVar.f18691c) && Intrinsics.areEqual(this.f18692d, bVar.f18692d) && Intrinsics.areEqual(this.f18693e, bVar.f18693e);
    }

    public final int hashCode() {
        int hashCode = (this.f18690b.hashCode() + (this.f18689a.hashCode() * 31)) * 31;
        Function2 function2 = this.f18691c;
        int hashCode2 = (hashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2 function22 = this.f18692d;
        return this.f18693e.hashCode() + ((hashCode2 + (function22 != null ? function22.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "InputFieldState(text=" + this.f18689a + ", maxLength=" + this.f18690b + ", leadingIcon=" + this.f18691c + ", trailingIcon=" + this.f18692d + ", isError=" + this.f18693e + ")";
    }

    public /* synthetic */ b(InterfaceC3475b0 interfaceC3475b0, Function2 function2, Function2 function22, int i10) {
        this(androidx.compose.runtime.d.j(""), (i10 & 2) != 0 ? androidx.compose.runtime.d.j(null) : interfaceC3475b0, (i10 & 4) != 0 ? null : function2, (i10 & 8) != 0 ? null : function22, androidx.compose.runtime.d.j(Boolean.FALSE));
    }
}

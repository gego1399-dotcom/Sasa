package l8;

import Rh.C;
import Rj.InterfaceC0848d;
import com.checkout.components.core.network.model.response.ErrorResponse;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f extends h {

    /* renamed from: a, reason: collision with root package name */
    public final CheckoutErrorCode f51349a;

    /* renamed from: b, reason: collision with root package name */
    public final String f51350b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0848d f51351c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f51352d;

    /* renamed from: e, reason: collision with root package name */
    public final List f51353e;

    /* renamed from: f, reason: collision with root package name */
    public final ErrorResponse f51354f;

    public f(CheckoutErrorCode code, String message, InterfaceC0848d checkoutErrorClass, Integer num, List list, ErrorResponse errorResponse) {
        Intrinsics.d(code, "code");
        Intrinsics.d(message, "message");
        Intrinsics.d(checkoutErrorClass, "checkoutErrorClass");
        this.f51349a = code;
        this.f51350b = message;
        this.f51351c = checkoutErrorClass;
        this.f51352d = num;
        this.f51353e = list;
        this.f51354f = errorResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f51349a == fVar.f51349a && Intrinsics.areEqual(this.f51350b, fVar.f51350b) && Intrinsics.areEqual(this.f51351c, fVar.f51351c) && Intrinsics.areEqual(this.f51352d, fVar.f51352d) && Intrinsics.areEqual(this.f51353e, fVar.f51353e) && Intrinsics.areEqual(this.f51354f, fVar.f51354f);
    }

    public final int hashCode() {
        int hashCode = (this.f51351c.hashCode() + C.e(this.f51349a.hashCode() * 31, 31, this.f51350b)) * 31;
        Integer num = this.f51352d;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        List list = this.f51353e;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ErrorResponse errorResponse = this.f51354f;
        return hashCode3 + (errorResponse != null ? errorResponse.hashCode() : 0);
    }

    public final String toString() {
        return "Error(code=" + this.f51349a + ", message=" + this.f51350b + ", checkoutErrorClass=" + this.f51351c + ", httpStatusCode=" + this.f51352d + ", stacktrace=" + this.f51353e + ", errorResponse=" + this.f51354f + ")";
    }
}

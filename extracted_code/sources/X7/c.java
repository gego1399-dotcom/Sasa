package x7;

import com.checkout.components.card.operations.network.model.ErrorResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c extends d {

    /* renamed from: a, reason: collision with root package name */
    public final ErrorResponse f57468a;

    /* renamed from: b, reason: collision with root package name */
    public final int f57469b;

    public c(ErrorResponse errorResponse, int i10) {
        this.f57468a = errorResponse;
        this.f57469b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f57468a, cVar.f57468a) && this.f57469b == cVar.f57469b;
    }

    public final int hashCode() {
        ErrorResponse errorResponse = this.f57468a;
        return Integer.hashCode(this.f57469b) + ((errorResponse == null ? 0 : errorResponse.hashCode()) * 31);
    }

    public final String toString() {
        return "ServerError(body=" + this.f57468a + ", code=" + this.f57469b + ")";
    }
}

package ya;

import com.facebook.FacebookRequestError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lya/q;", "Lya/i;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class q extends i {

    /* renamed from: b, reason: collision with root package name */
    public final FacebookRequestError f58447b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FacebookRequestError requestError, String str) {
        super(str);
        Intrinsics.d(requestError, "requestError");
        this.f58447b = requestError;
    }

    @Override // ya.i, java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{FacebookServiceException: httpResponseCode: ");
        FacebookRequestError facebookRequestError = this.f58447b;
        sb2.append(facebookRequestError.f26762a);
        sb2.append(", facebookErrorCode: ");
        sb2.append(facebookRequestError.f26763b);
        sb2.append(", facebookErrorType: ");
        sb2.append(facebookRequestError.f26765d);
        sb2.append(", message: ");
        sb2.append(facebookRequestError.a());
        sb2.append("}");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder()\n        .append(\"{FacebookServiceException: \")\n        .append(\"httpResponseCode: \")\n        .append(requestError.requestStatusCode)\n        .append(\", facebookErrorCode: \")\n        .append(requestError.errorCode)\n        .append(\", facebookErrorType: \")\n        .append(requestError.errorType)\n        .append(\", message: \")\n        .append(requestError.errorMessage)\n        .append(\"}\")\n        .toString()");
        return sb3;
    }
}

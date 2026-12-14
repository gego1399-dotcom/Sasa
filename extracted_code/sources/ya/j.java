package ya;

import com.facebook.FacebookRequestError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lya/j;", "Lya/i;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class j extends i {

    /* renamed from: b, reason: collision with root package name */
    public final y f58424b;

    public j(y yVar, String str) {
        super(str);
        this.f58424b = yVar;
    }

    @Override // ya.i, java.lang.Throwable
    public final String toString() {
        y yVar = this.f58424b;
        FacebookRequestError facebookRequestError = yVar == null ? null : yVar.f58472c;
        StringBuilder sb2 = new StringBuilder("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb2.append(message);
            sb2.append(" ");
        }
        if (facebookRequestError != null) {
            sb2.append("httpResponseCode: ");
            sb2.append(facebookRequestError.f26762a);
            sb2.append(", facebookErrorCode: ");
            sb2.append(facebookRequestError.f26763b);
            sb2.append(", facebookErrorType: ");
            sb2.append(facebookRequestError.f26765d);
            sb2.append(", message: ");
            sb2.append(facebookRequestError.a());
            sb2.append("}");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "errorStringBuilder.toString()");
        return sb3;
    }
}

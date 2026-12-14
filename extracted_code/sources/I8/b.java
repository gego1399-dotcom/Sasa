package I8;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LI8/b;", "LI8/a;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class b extends a {

    /* renamed from: b, reason: collision with root package name */
    public final String f7609b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7610c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String message) {
        super(message);
        Intrinsics.d(message, "message");
        this.f7609b = str;
        this.f7610c = message;
    }

    @Override // I8.a, java.lang.Throwable
    public final String getMessage() {
        return this.f7610c;
    }
}

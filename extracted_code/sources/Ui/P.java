package ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lui/P;", "Lui/Q;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class P extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final String f55879b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Ci.c response, String cachedResponseText) {
        super(response, cachedResponseText);
        Intrinsics.d(response, "response");
        Intrinsics.d(cachedResponseText, "cachedResponseText");
        this.f55879b = "Unhandled redirect: " + response.b().c().getMethod().f5248a + ' ' + response.b().c().getUrl() + ". Status: " + response.f() + ". Text: \"" + cachedResponseText + '\"';
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f55879b;
    }
}

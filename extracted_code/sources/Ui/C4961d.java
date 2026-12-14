package ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lui/d;", "Lui/Q;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: ui.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4961d extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final String f55895b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4961d(Ci.c response, String cachedResponseText) {
        super(response, cachedResponseText);
        Intrinsics.d(response, "response");
        Intrinsics.d(cachedResponseText, "cachedResponseText");
        this.f55895b = "Client request(" + response.b().c().getMethod().f5248a + ' ' + response.b().c().getUrl() + ") invalid: " + response.f() + ". Text: \"" + cachedResponseText + '\"';
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f55895b;
    }
}

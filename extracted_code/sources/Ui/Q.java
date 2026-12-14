package ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lui/Q;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public class Q extends IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    public final transient Ci.c f55880a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Ci.c response, String cachedResponseText) {
        super("Bad response: " + response + ". Text: \"" + cachedResponseText + '\"');
        Intrinsics.d(response, "response");
        Intrinsics.d(cachedResponseText, "cachedResponseText");
        this.f55880a = response;
    }
}

package Fi;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"LFi/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: Fi.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0376a extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0376a(String value) {
        super("Bad Content-Type format: ".concat(value));
        Intrinsics.d(value, "value");
    }
}

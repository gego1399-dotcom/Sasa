package m2;

import androidx.fragment.app.I;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lm2/a;", "Lm2/m;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: m2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4193a extends AbstractC4205m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4193a(I fragment, String previousFragmentId) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId);
        Intrinsics.d(fragment, "fragment");
        Intrinsics.d(previousFragmentId, "previousFragmentId");
    }
}

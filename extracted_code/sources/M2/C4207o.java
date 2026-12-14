package m2;

import androidx.fragment.app.I;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lm2/o;", "Lm2/m;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: m2.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4207o extends AbstractC4205m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4207o(I fragment, I i10, int i11) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + i10 + " via container with ID " + i11 + " without using parent's childFragmentManager");
        Intrinsics.d(fragment, "fragment");
    }
}

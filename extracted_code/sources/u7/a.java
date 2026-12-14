package U7;

import com.checkout.components.ui.model.CardScheme;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f16165b = CardScheme.UNKNOWN.getCvvLength();

    /* renamed from: a, reason: collision with root package name */
    public final Set f16166a;

    public a(Set requestedLengths) {
        Intrinsics.d(requestedLengths, "requestedLengths");
        Set set = f16165b;
        LinkedHashSet R5 = CollectionsKt.R(requestedLengths, set);
        this.f16166a = R5.isEmpty() ? set : R5;
    }
}

package Mk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import uk.Q;

/* loaded from: classes4.dex */
public final class B extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final B f10352c = new B(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q it = (Q) obj;
        Intrinsics.d(it, "it");
        return Integer.valueOf(it.f56084d.size());
    }
}

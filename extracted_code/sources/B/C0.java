package B;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public interface C0 {
    Object a();

    Object b();

    default boolean c(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, b()) && Intrinsics.areEqual(obj2, a());
    }
}

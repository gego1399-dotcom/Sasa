package Jk;

import dk.L;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class v extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final v f8601c = new v(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        L selectMostSpecificInEachOverridableGroup = (L) obj;
        Intrinsics.d(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }
}

package Jk;

import ak.InterfaceC1183b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class u extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final u f8600c = new u(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1183b selectMostSpecificInEachOverridableGroup = (InterfaceC1183b) obj;
        Intrinsics.d(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }
}

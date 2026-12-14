package Jk;

import ak.InterfaceC1168L;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class w extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final w f8602c = new w(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1168L selectMostSpecificInEachOverridableGroup = (InterfaceC1168L) obj;
        Intrinsics.d(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }
}

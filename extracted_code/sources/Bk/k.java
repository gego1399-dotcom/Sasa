package Bk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class k extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final k f2109c = new k(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        v withOptions = (v) obj;
        Intrinsics.d(withOptions, "$this$withOptions");
        withOptions.l();
        withOptions.h(u.f2124c);
        return Unit.INSTANCE;
    }
}

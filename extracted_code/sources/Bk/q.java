package Bk;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class q extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final q f2118c = new q(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        v withOptions = (v) obj;
        Intrinsics.d(withOptions, "$this$withOptions");
        withOptions.i(kotlin.collections.G.q(withOptions.e(), CollectionsKt.listOf(Xj.m.f18465p, Xj.m.f18466q)));
        return Unit.INSTANCE;
    }
}

package fl;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class j extends kotlin.jvm.internal.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public static final j f44818a = new j(2, k.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long longValue = ((Number) obj).longValue();
        q qVar = (q) obj2;
        q qVar2 = k.f44819a;
        i iVar = qVar.f44842e;
        Intrinsics.checkNotNull(iVar);
        return new q(longValue, qVar, iVar, 0);
    }
}

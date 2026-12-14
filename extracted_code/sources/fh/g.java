package fh;

import dl.G;
import io.flutter.plugin.common.MethodCall;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f44736j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f44737k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MethodCall f44738l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, MethodCall methodCall, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f44737k = iVar;
        this.f44738l = methodCall;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f44737k, this.f44738l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f44736j;
        if (i10 == 0) {
            ResultKt.a(obj);
            Object obj2 = this.f44738l.f47338b;
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            this.f44736j = 1;
            if (i.d(this.f44737k, (Map) obj2, this.m, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}

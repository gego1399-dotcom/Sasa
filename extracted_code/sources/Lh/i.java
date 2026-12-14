package lh;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class i extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51471j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f51472k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f51473l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51472k = jVar;
        this.f51473l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f51472k, this.f51473l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51471j;
        io.flutter.plugin.common.a aVar = this.f51473l;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                j jVar = this.f51472k;
                this.f51471j = 1;
                if (j.c(jVar, "segment_token", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            aVar.success(null);
        } catch (Exception e10) {
            aVar.error("(Clear Error) -> (Segment Token)", "Segment token can't be cleared properly from EncryptedSharedPreferences", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

package lh;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51462j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f51463k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f51464l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51463k = jVar;
        this.f51464l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f51463k, this.f51464l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51462j;
        io.flutter.plugin.common.a aVar = this.f51464l;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                j jVar = this.f51463k;
                this.f51462j = 1;
                if (j.c(jVar, "deviceIdkey", this) == coroutine_suspended) {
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
            aVar.error("(Remove Error) -> (Device Token)", "Device token can't be removed properly from the EncryptedSharedPreferences", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

package lh;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: lh.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4163d extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51456j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f51457k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f51458l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4163d(j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51457k = jVar;
        this.f51458l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4163d(this.f51457k, this.f51458l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4163d) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51456j;
        io.flutter.plugin.common.a aVar = this.f51458l;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                j jVar = this.f51457k;
                this.f51456j = 1;
                obj = j.a(jVar, "deviceIdkey", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            aVar.success((String) obj);
        } catch (Exception e10) {
            aVar.error("(Fetch Error) -> (Device Token)", "Device token can't be fetched properly from EncryptedSharedPreferences", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

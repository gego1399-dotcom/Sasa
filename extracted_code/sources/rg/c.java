package Rg;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import dl.G;
import dl.J;
import dl.W;
import il.o;
import kl.C4061e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f14442j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f14443k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f14444l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f14444l = context;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f14444l, this.m, continuation);
        cVar.f14443k = obj;
        return cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f14442j;
        if (i10 == 0) {
            ResultKt.a(obj);
            Context context = this.f14444l;
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(context));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            C4061e c4061e = W.f42970a;
            el.c cVar = o.f47249a;
            b bVar = new b(m66constructorimpl, this.m, null);
            this.f14443k = null;
            this.f14442j = 1;
            if (J.C(cVar, bVar, this) == coroutine_suspended) {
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

package Rg;

import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import dl.G;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class d extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f14445j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f14446k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Object obj, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f14445j = obj;
        this.f14446k = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f14445j, this.f14446k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        Object obj2 = this.f14445j;
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj2);
        io.flutter.plugin.common.a aVar = this.f14446k;
        if (m69exceptionOrNullimpl == null) {
            aVar.success(((AdvertisingIdClient.Info) obj2).getId());
        } else {
            String canonicalName = m69exceptionOrNullimpl.getClass().getCanonicalName();
            if (canonicalName != null) {
                aVar.error(canonicalName, m69exceptionOrNullimpl.getLocalizedMessage(), null);
            }
        }
        return Unit.INSTANCE;
    }
}

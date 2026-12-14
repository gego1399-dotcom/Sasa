package Rg;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.talabat.TalabatApplication;
import dl.G;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class a extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f14438j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ TalabatApplication f14439k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TalabatApplication talabatApplication, Continuation continuation) {
        super(2, continuation);
        this.f14439k = talabatApplication;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        a aVar = new a(this.f14439k, continuation);
        aVar.f14438j = obj;
        return aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        TalabatApplication talabatApplication = this.f14439k;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(talabatApplication).getId());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        i.f14456e = (String) m66constructorimpl;
        return Unit.INSTANCE;
    }
}

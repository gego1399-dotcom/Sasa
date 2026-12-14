package Qg;

import com.checkout.components.interfaces.model.CallbackResult;
import com.checkout.components.interfaces.model.TokenizationResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import xj.C5222f;

/* loaded from: classes4.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f12924j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f12925k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Continuation continuation) {
        super(2, continuation);
        this.f12925k = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f12925k, continuation);
        eVar.f12924j = obj;
        return eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((TokenizationResult) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        TokenizationResult tokenizationResult = (TokenizationResult) this.f12924j;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        C5222f c5222f = new C5222f();
        c5222f.put("token", tokenizationResult.getData().getToken());
        i iVar = this.f12925k;
        String str = iVar.f12940f;
        if (str != null) {
            c5222f.put("publicKey", str);
        }
        Unit unit = Unit.INSTANCE;
        iVar.c("onTokenized", c5222f.b());
        return CallbackResult.Accepted.INSTANCE;
    }
}

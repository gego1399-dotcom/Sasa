package gl;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: gl.N, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3427N extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ int f45557j;

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3427N c3427n = new C3427N(2, continuation);
        c3427n.f45557j = ((Number) obj).intValue();
        return c3427n;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3427N) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        return Boolean.valueOf(this.f45557j > 0);
    }
}

package S4;

import Kj.n;
import gl.InterfaceC3448j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i extends Cj.i implements n {

    /* renamed from: j, reason: collision with root package name */
    public int f15013j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ InterfaceC3448j f15014k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object[] f15015l;

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        i iVar = new i(3, (Continuation) obj3);
        iVar.f15014k = (InterfaceC3448j) obj;
        iVar.f15015l = (Object[]) obj2;
        return iVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        c cVar;
        c cVar2;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f15013j;
        if (i10 == 0) {
            ResultKt.a(obj);
            InterfaceC3448j interfaceC3448j = this.f15014k;
            c[] cVarArr = (c[]) this.f15015l;
            int length = cVarArr.length;
            int i11 = 0;
            while (true) {
                cVar = a.f14998a;
                if (i11 >= length) {
                    cVar2 = null;
                    break;
                }
                cVar2 = cVarArr[i11];
                if (!Intrinsics.areEqual(cVar2, cVar)) {
                    break;
                }
                i11++;
            }
            if (cVar2 != null) {
                cVar = cVar2;
            }
            this.f15013j = 1;
            if (interfaceC3448j.emit(cVar, this) == coroutine_suspended) {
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

package yl;

import androidx.appcompat.widget.C1216a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y extends Cj.h implements Kj.n {

    /* renamed from: k, reason: collision with root package name */
    public int f58644k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ kotlin.b f58645l;
    public final /* synthetic */ C1216a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C1216a c1216a, Continuation continuation) {
        super(3, continuation);
        this.m = c1216a;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        y yVar = new y(this.m, (Continuation) obj3);
        yVar.f58645l = (kotlin.b) obj;
        return yVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C1216a c1216a = this.m;
        AbstractC5355a abstractC5355a = (AbstractC5355a) c1216a.f20477c;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f58644k;
        if (i10 == 0) {
            ResultKt.a(obj);
            kotlin.b bVar = this.f58645l;
            byte w6 = abstractC5355a.w();
            if (w6 == 1) {
                return c1216a.e(true);
            }
            if (w6 == 0) {
                return c1216a.e(false);
            }
            if (w6 != 6) {
                if (w6 == 8) {
                    return c1216a.d();
                }
                AbstractC5355a.r(abstractC5355a, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f58644k = 1;
            obj = C1216a.b(c1216a, bVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return (xl.n) obj;
    }
}

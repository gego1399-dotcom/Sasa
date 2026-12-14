package Ki;

import W7.l;
import gl.c0;
import h0.EnumC3499n0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import ui.AbstractC4960c;

/* loaded from: classes4.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9266j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9267k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f9266j = i11;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9266j) {
            case 0:
                h hVar = new h(2, continuation, 0);
                hVar.f9267k = obj;
                return hVar;
            case 1:
                h hVar2 = new h(2, continuation, 1);
                hVar2.f9267k = obj;
                return hVar2;
            case 2:
                h hVar3 = new h(2, continuation, 2);
                hVar3.f9267k = obj;
                return hVar3;
            case 3:
                h hVar4 = new h(2, continuation, 3);
                hVar4.f9267k = obj;
                return hVar4;
            default:
                h hVar5 = new h(2, continuation, 4);
                hVar5.f9267k = obj;
                return hVar5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9266j) {
            case 0:
                return ((h) create((Ii.e) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                h hVar = new h(2, (Continuation) obj2, 1);
                hVar.f9267k = (l) obj;
                return hVar.invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((h) create((c0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((h) create((EnumC3499n0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                ((h) create((Ci.c) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return null;
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f9266j) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return Boolean.valueOf(((Ii.e) this.f9267k) != null);
            case 1:
                l lVar = (l) this.f9267k;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return Boolean.valueOf(lVar != l.f17693a);
            case 2:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return Boolean.valueOf(((c0) this.f9267k) != c0.f45596a);
            case 3:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return Boolean.valueOf(((EnumC3499n0) this.f9267k) == EnumC3499n0.f45851a);
            default:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                if (((Ci.c) this.f9267k).b().c().getAttributes().e(AbstractC4960c.f55893b) == null) {
                    return null;
                }
                throw new ClassCastException();
        }
    }
}

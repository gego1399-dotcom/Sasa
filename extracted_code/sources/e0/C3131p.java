package e0;

import B.C0149m0;
import B.C0167w;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: e0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3131p extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public int f43719j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ float f43720k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Km.f f43721l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3131p(Km.f fVar, Continuation continuation) {
        super(3, continuation);
        this.f43721l = fVar;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        C3131p c3131p = new C3131p(this.f43721l, (Continuation) obj3);
        c3131p.f43720k = floatValue;
        return c3131p.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C0167w c0167w;
        C0149m0 c0149m0;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f43719j;
        if (i10 == 0) {
            ResultKt.a(obj);
            float f6 = this.f43720k;
            Km.f fVar = this.f43721l;
            J1 G5 = fVar.G();
            switch (fVar.f9359a) {
                case 10:
                    c0167w = (C0167w) fVar.f9362d;
                    break;
                default:
                    c0167w = (C0167w) fVar.f9362d;
                    break;
            }
            switch (fVar.f9359a) {
                case 10:
                    c0149m0 = (C0149m0) fVar.f9361c;
                    break;
                default:
                    c0149m0 = (C0149m0) fVar.f9361c;
                    break;
            }
            this.f43719j = 1;
            if (r.d(G5, f6, c0167w, c0149m0, this) == coroutine_suspended) {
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

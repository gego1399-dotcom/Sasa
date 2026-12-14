package F;

import bl.C1543a;
import com.checkout.components.rememberme.model.authentication.CreateChallengeResponse;
import d9.C2875g;
import d9.EnumC2872d;
import h0.C3474b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: F.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0322a0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4626j;

    /* renamed from: k, reason: collision with root package name */
    public int f4627k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4628l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0322a0(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f4626j = i11;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4626j) {
            case 0:
                C0322a0 c0322a0 = new C0322a0(2, continuation, 0);
                c0322a0.f4628l = obj;
                return c0322a0;
            case 1:
                C0322a0 c0322a02 = new C0322a0(2, continuation, 1);
                c0322a02.f4628l = obj;
                return c0322a02;
            default:
                C0322a0 c0322a03 = new C0322a0(2, continuation, 2);
                c0322a03.f4628l = obj;
                return c0322a03;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4626j) {
            case 0:
                return ((C0322a0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C0322a0) create((R8.f) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                C0322a0 c0322a0 = new C0322a0(2, (Continuation) obj2, 2);
                c0322a0.f4628l = (CreateChallengeResponse) obj;
                return c0322a0.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        dl.G g8;
        switch (this.f4626j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f4627k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    g8 = (dl.G) this.f4628l;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g8 = (dl.G) this.f4628l;
                    ResultKt.a(obj);
                }
                while (dl.J.u(g8.getCoroutineContext())) {
                    Z z5 = new Z(0);
                    this.f4628l = g8;
                    this.f4627k = 1;
                    if (C3474b.m(getContext()).k(z5, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                R8.f fVar = (R8.f) this.f4628l;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f4627k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    bl.d dVar = bl.d.f23228c;
                    bl.d h6 = bl.f.h(fVar.f13793b);
                    Long l10 = h6 != null ? new Long(C1543a.d(h6.a(bl.e.f23232a.v()))) : null;
                    if (l10 == null) {
                        return null;
                    }
                    if (l10.longValue() > 0) {
                        long longValue = l10.longValue();
                        this.f4628l = null;
                        this.f4627k = 1;
                        if (dl.J.l(longValue, this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return new C2875g(EnumC2872d.f41862e);
            default:
                CreateChallengeResponse createChallengeResponse = (CreateChallengeResponse) this.f4628l;
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f4627k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    bl.d dVar2 = bl.d.f23228c;
                    bl.d h10 = bl.f.h(createChallengeResponse.expiresAt);
                    Long l11 = h10 != null ? new Long(C1543a.d(h10.a(bl.e.f23232a.v()))) : null;
                    if (l11 == null) {
                        return null;
                    }
                    if (l11.longValue() > 0) {
                        long longValue2 = l11.longValue();
                        this.f4628l = null;
                        this.f4627k = 1;
                        if (dl.J.l(longValue2, this) == coroutine_suspended3) {
                            return coroutine_suspended3;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return new Q9.b(Q9.a.f12797e);
        }
    }
}

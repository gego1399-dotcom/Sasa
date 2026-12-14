package am;

import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes4.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f20132j;

    /* renamed from: k, reason: collision with root package name */
    public int f20133k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f20134l;
    public final /* synthetic */ C1213b m;
    public final /* synthetic */ t n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f20135o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(C1213b c1213b, t tVar, InterfaceC4633e interfaceC4633e, Continuation continuation, int i10) {
        super(2, continuation);
        this.f20132j = i10;
        this.m = c1213b;
        this.n = tVar;
        this.f20135o = interfaceC4633e;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f20132j) {
            case 0:
                g gVar = new g(this.m, this.n, this.f20135o, continuation, 0);
                gVar.f20134l = obj;
                return gVar;
            default:
                g gVar2 = new g(this.m, this.n, this.f20135o, continuation, 1);
                gVar2.f20134l = obj;
                return gVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        n nVar = (n) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f20132j) {
        }
        return ((g) create(nVar, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f20132j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f20133k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    String str = q.a(this.m, (n) this.f20134l).f20152b;
                    W4.p pVar = new W4.p(15);
                    this.f20133k = 1;
                    Ve.a aVar = h.f20139d;
                    f fVar = new f(pVar, this.n, str, null);
                    aVar.getClass();
                    obj = J.k(new F.C(aVar, str, fVar, (Continuation) null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                Intrinsics.b(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Svg");
                throw new ClassCastException();
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f20133k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    String str2 = q.a(this.m, (n) this.f20134l).f20152b;
                    W7.p pVar2 = new W7.p(2, this.f20135o);
                    this.f20133k = 1;
                    Ve.a aVar2 = h.f20139d;
                    f fVar2 = new f(pVar2, this.n, str2, null);
                    aVar2.getClass();
                    obj = J.k(new F.C(aVar2, str2, fVar2, (Continuation) null), this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                Intrinsics.b(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Vector");
                return ((C1215d) obj).f20126a;
        }
    }
}

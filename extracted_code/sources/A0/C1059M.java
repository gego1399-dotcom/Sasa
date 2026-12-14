package a0;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: a0.M, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1059M extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19456j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1067V f19457k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1059M(C1067V c1067v, Continuation continuation, int i10) {
        super(1, continuation);
        this.f19456j = i10;
        this.f19457k = c1067v;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f19456j) {
            case 0:
                return new C1059M(this.f19457k, continuation, 0);
            case 1:
                return new C1059M(this.f19457k, continuation, 1);
            case 2:
                return new C1059M(this.f19457k, continuation, 2);
            default:
                return new C1059M(this.f19457k, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f19456j) {
        }
        return ((C1059M) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f19456j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                this.f19457k.f19480A = false;
                break;
            case 1:
                ResultKt.a(obj);
                this.f19457k.h();
                break;
            case 2:
                ResultKt.a(obj);
                C1067V c1067v = this.f19457k;
                c1067v.f(c1067v.f19480A);
                break;
            default:
                ResultKt.a(obj);
                this.f19457k.q();
                break;
        }
        return Unit.INSTANCE;
    }
}

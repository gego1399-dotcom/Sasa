package u8;

import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.r;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: u8.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4913f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f55410j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A8.a f55411k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C4912e f55412l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4913f(C4912e c4912e, A8.a aVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f55410j = i10;
        this.f55412l = c4912e;
        this.f55411k = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f55410j) {
            case 0:
                return new C4913f(this.f55412l, this.f55411k, continuation, 0);
            default:
                return new C4913f(this.f55412l, this.f55411k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f55410j) {
            case 0:
                return new C4913f(this.f55412l, this.f55411k, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new C4913f(this.f55412l, this.f55411k, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f55410j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                r rVar = (r) this.f55411k.f692d;
                boolean z5 = rVar.b().compareTo(EnumC1343q.f21743d) >= 0;
                C4912e c4912e = this.f55412l;
                c4912e.f55408a = !z5;
                rVar.a(c4912e);
                break;
            default:
                ResultKt.a(obj);
                ((r) this.f55411k.f692d).c(this.f55412l);
                break;
        }
        return Unit.INSTANCE;
    }
}

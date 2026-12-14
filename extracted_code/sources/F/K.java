package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class K extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4553j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f4553j = i11;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f4553j) {
            case 0:
                long j10 = ((C5364b) obj2).f58658a;
                return new K(3, (Continuation) obj3, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                ((Number) obj2).floatValue();
                return new K(3, (Continuation) obj3, 1).invokeSuspend(Unit.INSTANCE);
            default:
                long j11 = ((C5364b) obj2).f58658a;
                return new K(3, (Continuation) obj3, 2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f4553j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                break;
            case 1:
                ResultKt.a(obj);
                break;
            default:
                ResultKt.a(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}

package e0;

import B.C0128c;
import android.window.BackEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: e0.r0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3135r0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f43735j;

    /* renamed from: k, reason: collision with root package name */
    public int f43736k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0128c f43737l;
    public final /* synthetic */ BackEvent m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3135r0(C0128c c0128c, BackEvent backEvent, Continuation continuation, int i10) {
        super(2, continuation);
        this.f43735j = i10;
        this.f43737l = c0128c;
        this.m = backEvent;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f43735j) {
            case 0:
                return new C3135r0(this.f43737l, this.m, continuation, 0);
            default:
                return new C3135r0(this.f43737l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f43735j) {
        }
        return ((C3135r0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f43735j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f43736k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    Float f6 = new Float(f0.z.f44401a.a(this.m.getProgress()));
                    this.f43736k = 1;
                    if (this.f43737l.e(f6, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f43736k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    Float f10 = new Float(f0.z.f44401a.a(this.m.getProgress()));
                    this.f43736k = 1;
                    if (this.f43737l.e(f10, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}

package T0;

import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class p1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f15436j;

    /* renamed from: k, reason: collision with root package name */
    public int f15437k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r1 f15438l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(r1 r1Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f15436j = i10;
        this.f15438l = r1Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f15436j) {
            case 0:
                return new p1(this.f15438l, continuation, 0);
            default:
                return new p1(this.f15438l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f15436j) {
        }
        return ((p1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f15436j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f15437k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    AndroidComposeView androidComposeView = this.f15438l.f15447a;
                    this.f15437k = 1;
                    Object m = androidComposeView.f21086s.m(this);
                    if (m != Bj.h.getCOROUTINE_SUSPENDED()) {
                        m = Unit.INSTANCE;
                    }
                    if (m == coroutine_suspended) {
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
                int i11 = this.f15437k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    AndroidComposeView androidComposeView2 = this.f15438l.f15447a;
                    this.f15437k = 1;
                    Object b7 = androidComposeView2.contentCaptureManager.b(this);
                    if (b7 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        b7 = Unit.INSTANCE;
                    }
                    if (b7 == coroutine_suspended2) {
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

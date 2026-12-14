package f9;

import Bj.h;
import Cj.i;
import dl.G;
import gl.C3434V;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: f9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3284d extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44634j;

    /* renamed from: k, reason: collision with root package name */
    public int f44635k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3285e f44636l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3284d(C3285e c3285e, Continuation continuation, int i10) {
        super(2, continuation);
        this.f44634j = i10;
        this.f44636l = c3285e;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f44634j) {
            case 0:
                return new C3284d(this.f44636l, continuation, 0);
            default:
                return new C3284d(this.f44636l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f44634j) {
        }
        return ((C3284d) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f44634j) {
            case 0:
                Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
                int i10 = this.f44635k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    C3285e c3285e = this.f44636l;
                    C3434V c3434v = c3285e.f44640y.f15670b;
                    C3283c c3283c = new C3283c(c3285e, 0);
                    this.f44635k = 1;
                    if (c3434v.f45566a.collect(c3283c, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            default:
                Object coroutine_suspended2 = h.getCOROUTINE_SUSPENDED();
                int i11 = this.f44635k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C3285e c3285e2 = this.f44636l;
                    C3434V c3434v2 = c3285e2.f44640y.f15674f;
                    C3283c c3283c2 = new C3283c(c3285e2, 1);
                    this.f44635k = 1;
                    if (c3434v2.f45566a.collect(c3283c2, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
        }
    }
}

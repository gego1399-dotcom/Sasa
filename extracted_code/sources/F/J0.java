package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class J0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4551j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0344l0 f4552k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J0(C0344l0 c0344l0, Continuation continuation, int i10) {
        super(2, continuation);
        this.f4551j = i10;
        this.f4552k = c0344l0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4551j) {
            case 0:
                return new J0(this.f4552k, continuation, 0);
            case 1:
                return new J0(this.f4552k, continuation, 1);
            case 2:
                return new J0(this.f4552k, continuation, 2);
            case 3:
                return new J0(this.f4552k, continuation, 3);
            case 4:
                return new J0(this.f4552k, continuation, 4);
            case 5:
                return new J0(this.f4552k, continuation, 5);
            case 6:
                return new J0(this.f4552k, continuation, 6);
            default:
                return new J0(this.f4552k, continuation, 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f4551j) {
        }
        return ((J0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f4551j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                this.f4552k.a();
                break;
            case 1:
                ResultKt.a(obj);
                this.f4552k.b();
                break;
            case 2:
                ResultKt.a(obj);
                this.f4552k.b();
                break;
            case 3:
                ResultKt.a(obj);
                this.f4552k.a();
                break;
            case 4:
                ResultKt.a(obj);
                this.f4552k.b();
                break;
            case 5:
                ResultKt.a(obj);
                this.f4552k.b();
                break;
            case 6:
                ResultKt.a(obj);
                this.f4552k.a();
                break;
            default:
                ResultKt.a(obj);
                this.f4552k.b();
                break;
        }
        return Unit.INSTANCE;
    }
}

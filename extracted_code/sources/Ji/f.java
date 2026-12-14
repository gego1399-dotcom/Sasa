package Ji;

import Bj.h;
import Cj.i;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class f extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f8547j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f8548k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3796t f8549l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(InterfaceC3796t interfaceC3796t, Continuation continuation, int i10) {
        super(2, continuation);
        this.f8547j = i10;
        this.f8549l = interfaceC3796t;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f8547j) {
            case 0:
                f fVar = new f(this.f8549l, continuation, 0);
                fVar.f8548k = obj;
                return fVar;
            default:
                f fVar2 = new f(this.f8549l, continuation, 1);
                fVar2.f8548k = obj;
                return fVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f8547j) {
        }
        return ((f) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f8547j;
        h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                return Boolean.valueOf(this.f8548k != null || this.f8549l.e());
            default:
                ResultKt.a(obj);
                return Boolean.valueOf(this.f8548k != null || this.f8549l.e());
        }
    }
}

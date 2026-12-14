package D;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: D.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0235h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2913j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AbstractC0236i f2914k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0235h(AbstractC0236i abstractC0236i, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2913j = i10;
        this.f2914k = abstractC0236i;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2913j) {
            case 0:
                return new C0235h(this.f2914k, continuation, 0);
            default:
                return new C0235h(this.f2914k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f2913j) {
        }
        return ((C0235h) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f2913j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                AbstractC0236i abstractC0236i = this.f2914k;
                if (abstractC0236i.f2920C == null) {
                    G.g gVar = new G.g();
                    G.j jVar = abstractC0236i.f2927q;
                    if (jVar != null) {
                        dl.J.x(abstractC0236i.y0(), null, null, new C0229b(jVar, gVar, null, 0), 3);
                    }
                    abstractC0236i.f2920C = gVar;
                }
                break;
            default:
                ResultKt.a(obj);
                AbstractC0236i abstractC0236i2 = this.f2914k;
                G.g gVar2 = abstractC0236i2.f2920C;
                if (gVar2 != null) {
                    G.h hVar = new G.h(gVar2);
                    G.j jVar2 = abstractC0236i2.f2927q;
                    Continuation continuation = null;
                    if (jVar2 != null) {
                        dl.J.x(abstractC0236i2.y0(), null, null, new C0229b(jVar2, hVar, continuation, 1), 3);
                    }
                    abstractC0236i2.f2920C = null;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

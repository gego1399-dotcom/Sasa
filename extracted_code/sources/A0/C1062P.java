package a0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: a0.P, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1062P extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19462j;

    /* renamed from: k, reason: collision with root package name */
    public int f19463k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1067V f19464l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1062P(C1067V c1067v, Continuation continuation, int i10) {
        super(2, continuation);
        this.f19462j = i10;
        this.f19464l = c1067v;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19462j) {
            case 0:
                return new C1062P(this.f19464l, continuation, 0);
            default:
                return new C1062P(this.f19464l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19462j) {
        }
        return ((C1062P) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x02b7  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r46) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1062P.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

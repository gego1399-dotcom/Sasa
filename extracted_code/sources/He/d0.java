package He;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class d0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f6414j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f6415k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f0 f6416l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(f0 f0Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f6414j = i10;
        this.f6416l = f0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6414j) {
            case 0:
                d0 d0Var = new d0(this.f6416l, continuation, 0);
                d0Var.f6415k = obj;
                return d0Var;
            default:
                d0 d0Var2 = new d0(this.f6416l, continuation, 1);
                d0Var2.f6415k = obj;
                return d0Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        J j10 = (J) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6414j) {
        }
        return ((d0) create(j10, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: He.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

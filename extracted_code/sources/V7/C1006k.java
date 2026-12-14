package V7;

import com.checkout.components.interfaces.error.CheckoutErrorCode;
import gl.InterfaceC3448j;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oi.C4526b;
import vi.C5065b;

/* renamed from: V7.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1006k extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16851j;

    /* renamed from: k, reason: collision with root package name */
    public int f16852k;

    /* renamed from: l, reason: collision with root package name */
    public Object f16853l;
    public /* synthetic */ Object m;
    public /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1006k(int i10, Continuation continuation) {
        super(i10, continuation);
        this.f16851j = 6;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f16851j) {
            case 0:
                C1006k c1006k = new C1006k((CheckoutErrorCode) this.n, (Continuation) obj3, 0);
                c1006k.f16853l = (InterfaceC3448j) obj;
                c1006k.m = (Throwable) obj2;
                return c1006k.invokeSuspend(Unit.INSTANCE);
            case 1:
                C1006k c1006k2 = new C1006k((Function2) this.n, (Continuation) obj3);
                c1006k2.f16853l = (InterfaceC3448j) obj;
                c1006k2.m = obj2;
                return c1006k2.invokeSuspend(Unit.INSTANCE);
            case 2:
                C1006k c1006k3 = new C1006k((Continuation) obj3, (m7.j) this.n);
                c1006k3.f16853l = (InterfaceC3448j) obj;
                c1006k3.m = (Object[]) obj2;
                return c1006k3.invokeSuspend(Unit.INSTANCE);
            case 3:
                C1006k c1006k4 = new C1006k(this.n, (Continuation) obj3, 3);
                c1006k4.f16853l = (InterfaceC3448j) obj;
                c1006k4.m = (Object[]) obj2;
                return c1006k4.invokeSuspend(Unit.INSTANCE);
            case 4:
                C1006k c1006k5 = new C1006k((C4526b) this.n, (Continuation) obj3, 4);
                c1006k5.f16853l = (Pi.f) obj;
                c1006k5.m = obj2;
                return c1006k5.invokeSuspend(Unit.INSTANCE);
            case 5:
                C1006k c1006k6 = new C1006k((Function2) this.n, (Continuation) obj3, 5);
                c1006k6.f16853l = (Pi.f) obj;
                c1006k6.m = (Ci.c) obj2;
                return c1006k6.invokeSuspend(Unit.INSTANCE);
            case 6:
                C1006k c1006k7 = new C1006k(3, (Continuation) obj3);
                c1006k7.m = (Pi.f) obj;
                c1006k7.n = (Ci.c) obj2;
                return c1006k7.invokeSuspend(Unit.INSTANCE);
            case 7:
                C1006k c1006k8 = new C1006k((List) this.n, (Continuation) obj3, 7);
                c1006k8.f16853l = (vi.f) obj;
                c1006k8.m = (Bi.c) obj2;
                return c1006k8.invokeSuspend(Unit.INSTANCE);
            case 8:
                C1006k c1006k9 = new C1006k((C5065b) this.n, (Continuation) obj3, 8);
                c1006k9.f16853l = (vi.f) obj;
                c1006k9.m = (Bi.c) obj2;
                return c1006k9.invokeSuspend(Unit.INSTANCE);
            case 9:
                C1006k c1006k10 = new C1006k((C5065b) this.n, (Continuation) obj3, 9);
                c1006k10.f16853l = (Bi.c) obj;
                c1006k10.m = (Function1) obj2;
                return c1006k10.invokeSuspend(Unit.INSTANCE);
            default:
                C1006k c1006k11 = new C1006k((Kj.p) this.n, (Continuation) obj3, 10);
                c1006k11.m = (Pi.f) obj;
                return c1006k11.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:100|(1:(1:(3:104|105|106)(2:107|108))(4:109|110|111|112))(2:138|(4:140|(1:142)|143|144)(5:145|146|(1:148)|149|(1:152)(1:151)))|113|115|116|117|(1:119)|120|(1:122)|105|106) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02be, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02bf, code lost:
    
        r2 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m66constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v3, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v4, types: [Kj.n, java.lang.Object] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V7.C1006k.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1006k(Object obj, Continuation continuation, int i10) {
        super(3, continuation);
        this.f16851j = i10;
        this.n = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1006k(Continuation continuation, m7.j jVar) {
        super(3, continuation);
        this.f16851j = 2;
        this.n = jVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1006k(Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.f16851j = 1;
        this.n = (Cj.i) function2;
    }
}

package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class L0 extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public dl.E0 f4559k;

    /* renamed from: l, reason: collision with root package name */
    public int f4560l;
    public /* synthetic */ Object m;
    public final /* synthetic */ dl.G n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Cj.i f4561o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Function1 f4562p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0344l0 f4563q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L0(dl.G g8, Kj.n nVar, Function1 function1, C0344l0 c0344l0, Continuation continuation) {
        super(2, continuation);
        this.n = g8;
        this.f4561o = (Cj.i) nVar;
        this.f4562p = function1;
        this.f4563q = c0344l0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Cj.i, Kj.n] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        L0 l02 = new L0(this.n, this.f4561o, this.f4562p, this.f4563q, continuation);
        l02.m = obj;
        return l02;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((L0) create((M0.N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007b  */
    /* JADX WARN: Type inference failed for: r10v0, types: [Cj.i, Kj.n] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r12.f4560l
            r2 = 0
            dl.G r3 = r12.n
            r4 = 2
            r5 = 1
            F.l0 r6 = r12.f4563q
            r7 = 0
            if (r1 == 0) goto L2e
            if (r1 == r5) goto L24
            if (r1 != r4) goto L1c
            java.lang.Object r0 = r12.m
            dl.p0 r0 = (dl.InterfaceC3061p0) r0
            kotlin.ResultKt.a(r13)
            goto L77
        L1c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L24:
            dl.E0 r1 = r12.f4559k
            java.lang.Object r8 = r12.m
            M0.N r8 = (M0.N) r8
            kotlin.ResultKt.a(r13)
            goto L54
        L2e:
            kotlin.ResultKt.a(r13)
            java.lang.Object r13 = r12.m
            r8 = r13
            M0.N r8 = (M0.N) r8
            F.K r13 = F.R0.f4595a
            dl.H r13 = dl.H.f42935d
            F.K0 r1 = new F.K0
            r1.<init>(r6, r7, r2)
            dl.E0 r13 = dl.J.x(r3, r7, r13, r1, r5)
            r12.m = r8
            r12.f4559k = r13
            r12.f4560l = r5
            r1 = 3
            java.lang.Object r1 = F.R0.c(r8, r12, r1)
            if (r1 != r0) goto L51
            goto L75
        L51:
            r11 = r1
            r1 = r13
            r13 = r11
        L54:
            M0.w r13 = (M0.w) r13
            r13.a()
            F.K r9 = F.R0.f4595a
            Cj.i r10 = r12.f4561o
            if (r10 == r9) goto L67
            A.F r9 = new A.F
            r9.<init>(r10, r6, r13, r7)
            F.R0.f(r3, r1, r9)
        L67:
            r12.m = r1
            r12.f4559k = r7
            r12.f4560l = r4
            M0.p r13 = M0.p.f10017b
            java.lang.Object r13 = F.R0.h(r8, r13, r12)
            if (r13 != r0) goto L76
        L75:
            return r0
        L76:
            r0 = r1
        L77:
            M0.w r13 = (M0.w) r13
            if (r13 != 0) goto L84
            F.J0 r13 = new F.J0
            r13.<init>(r6, r7, r2)
            F.R0.f(r3, r0, r13)
            goto L9b
        L84:
            r13.a()
            F.J0 r1 = new F.J0
            r1.<init>(r6, r7, r5)
            F.R0.f(r3, r0, r1)
            long r0 = r13.f10028c
            z0.b r13 = new z0.b
            r13.<init>(r0)
            kotlin.jvm.functions.Function1 r0 = r12.f4562p
            r0.invoke(r13)
        L9b:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: F.L0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

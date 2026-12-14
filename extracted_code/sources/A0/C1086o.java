package a0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import nl.InterfaceC4450a;

/* renamed from: a0.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1086o extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC4450a f19564j;

    /* renamed from: k, reason: collision with root package name */
    public C1088q f19565k;

    /* renamed from: l, reason: collision with root package name */
    public int f19566l;
    public final /* synthetic */ C1088q m;
    public final /* synthetic */ Cj.i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1086o(C1088q c1088q, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.m = c1088q;
        this.n = (Cj.i) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C1086o(this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1086o) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0041, code lost:
    
        if (r10.a(r9) == r0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v7, types: [nl.a] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r9.f19566l
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L30
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.a(r10)
            return r10
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            nl.a r1 = r9.f19564j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L24
            goto L6b
        L24:
            r10 = move-exception
            goto L89
        L27:
            a0.q r1 = r9.f19565k
            nl.a r4 = r9.f19564j
            kotlin.ResultKt.a(r10)
            r10 = r4
            goto L44
        L30:
            kotlin.ResultKt.a(r10)
            a0.q r1 = r9.m
            nl.c r10 = r1.f19578e
            r9.f19564j = r10
            r9.f19565k = r1
            r9.f19566l = r4
            java.lang.Object r4 = r10.a(r9)
            if (r4 != r0) goto L44
            goto L87
        L44:
            android.view.textclassifier.TextClassifier r4 = r1.f19579f     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L53
            boolean r6 = r4.isDestroyed()     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L6f
            goto L53
        L4f:
            r0 = move-exception
            r1 = r10
            r10 = r0
            goto L89
        L53:
            S7.f r4 = new S7.f     // Catch: java.lang.Throwable -> L4f
            r6 = 2
            r4.<init>(r1, r5, r6)     // Catch: java.lang.Throwable -> L4f
            r9.f19564j = r10     // Catch: java.lang.Throwable -> L4f
            r9.f19565k = r5     // Catch: java.lang.Throwable -> L4f
            r9.f19566l = r3     // Catch: java.lang.Throwable -> L4f
            r6 = 300(0x12c, double:1.48E-321)
            java.lang.Object r1 = dl.N0.d(r6, r4, r9)     // Catch: java.lang.Throwable -> L4f
            if (r1 != r0) goto L68
            goto L87
        L68:
            r8 = r1
            r1 = r10
            r10 = r8
        L6b:
            r4 = r10
            android.view.textclassifier.TextClassifier r4 = (android.view.textclassifier.TextClassifier) r4     // Catch: java.lang.Throwable -> L24
            r10 = r1
        L6f:
            r10.c(r5)
            D.b r10 = new D.b
            Cj.i r1 = r9.n
            r10.<init>(r4, r1, r5)
            r9.f19564j = r5
            r9.f19565k = r5
            r9.f19566l = r2
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r10 = dl.N0.d(r1, r10, r9)
            if (r10 != r0) goto L88
        L87:
            return r0
        L88:
            return r10
        L89:
            r1.c(r5)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1086o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

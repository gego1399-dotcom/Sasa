package b2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: b2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1462z extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public Object f22818j;

    /* renamed from: k, reason: collision with root package name */
    public int f22819k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1432E f22820l;
    public final /* synthetic */ Aj.k m;
    public final /* synthetic */ Cj.i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1462z(C1432E c1432e, Aj.k kVar, Function2 function2, Continuation continuation) {
        super(1, continuation);
        this.f22820l = c1432e;
        this.m = kVar;
        this.n = (Cj.i) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C1462z(this.f22820l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1462z) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0036, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r6v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f22819k
            b2.E r2 = r8.f22820l
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r8.f22818j
            kotlin.ResultKt.a(r9)
            return r0
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f22818j
            b2.d r1 = (b2.C1441d) r1
            kotlin.ResultKt.a(r9)
            goto L51
        L29:
            kotlin.ResultKt.a(r9)
            goto L39
        L2d:
            kotlin.ResultKt.a(r9)
            r8.f22819k = r5
            java.lang.Object r9 = b2.C1432E.f(r2, r5, r8)
            if (r9 != r0) goto L39
            goto L71
        L39:
            r1 = r9
            b2.d r1 = (b2.C1441d) r1
            G4.b r9 = new G4.b
            Cj.i r6 = r8.n
            r7 = 0
            r9.<init>(r6, r1, r7)
            r8.f22818j = r1
            r8.f22819k = r4
            Aj.k r4 = r8.m
            java.lang.Object r9 = dl.J.C(r4, r9, r8)
            if (r9 != r0) goto L51
            goto L71
        L51:
            java.lang.Object r4 = r1.f22724b
            if (r4 == 0) goto L5a
            int r4 = r4.hashCode()
            goto L5b
        L5a:
            r4 = 0
        L5b:
            int r6 = r1.f22725c
            if (r4 != r6) goto L73
            java.lang.Object r1 = r1.f22724b
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
            if (r1 != 0) goto L72
            r8.f22818j = r9
            r8.f22819k = r3
            java.lang.Object r1 = r2.j(r9, r5, r8)
            if (r1 != r0) goto L72
        L71:
            return r0
        L72:
            return r9
        L73:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1462z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

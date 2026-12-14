package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class P0 extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public int f4587k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4588l;
    public final /* synthetic */ M0.p m;
    public final /* synthetic */ Ref.ObjectRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(M0.p pVar, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.m = pVar;
        this.n = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        P0 p02 = new P0(this.m, this.n, continuation);
        p02.f4588l = obj;
        return p02;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((P0) create((M0.N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00bc, code lost:
    
        r5.f50892a = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00d4, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r8 != r1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r8.f10013c != 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r5.f50892a = F.V.f4612a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r8 = r9.size();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r10 >= r8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        r11 = (M0.w) r9.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r11.b() != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (M0.v.e(r11, r2.f9963f.f9972x, r2.c()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        r5.f50892a = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        r8 = M0.p.f10018c;
        r16.f4588l = r2;
        r16.f4587k = 2;
        r8 = r2.b(r8, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
    
        if (r8 != r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009f -> B:6:0x00a2). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4587k
            F.T r3 = F.T.f4602a
            r4 = 2
            kotlin.jvm.internal.Ref$ObjectRef r5 = r0.n
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L32
            if (r2 == r7) goto L28
            if (r2 != r4) goto L20
            java.lang.Object r2 = r0.f4588l
            M0.N r2 = (M0.N) r2
            kotlin.ResultKt.a(r17)
            r8 = r17
            goto La2
        L20:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L28:
            java.lang.Object r2 = r0.f4588l
            M0.N r2 = (M0.N) r2
            kotlin.ResultKt.a(r17)
            r8 = r17
            goto L46
        L32:
            kotlin.ResultKt.a(r17)
            java.lang.Object r2 = r0.f4588l
            M0.N r2 = (M0.N) r2
        L39:
            r0.f4588l = r2
            r0.f4587k = r7
            M0.p r8 = r0.m
            java.lang.Object r8 = r2.b(r8, r0)
            if (r8 != r1) goto L46
            goto La1
        L46:
            M0.o r8 = (M0.C0596o) r8
            java.util.List r9 = r8.f10011a
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
            r11 = r6
        L52:
            if (r11 >= r10) goto Lc5
            java.lang.Object r12 = r9.get(r11)
            M0.w r12 = (M0.w) r12
            boolean r12 = M0.v.b(r12)
            if (r12 != 0) goto Lc2
            int r8 = r8.f10013c
            if (r8 != r4) goto L6a
            F.V r1 = F.V.f4612a
            r5.f50892a = r1
            goto Ld2
        L6a:
            r8 = r9
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r10 = r6
        L72:
            if (r10 >= r8) goto L95
            java.lang.Object r11 = r9.get(r10)
            M0.w r11 = (M0.w) r11
            boolean r12 = r11.b()
            if (r12 != 0) goto L92
            M0.O r12 = r2.f9963f
            long r12 = r12.f9972x
            long r14 = r2.c()
            boolean r11 = M0.v.e(r11, r12, r14)
            if (r11 == 0) goto L8f
            goto L92
        L8f:
            int r10 = r10 + 1
            goto L72
        L92:
            r5.f50892a = r3
            goto Ld2
        L95:
            M0.p r8 = M0.p.f10018c
            r0.f4588l = r2
            r0.f4587k = r4
            java.lang.Object r8 = r2.b(r8, r0)
            if (r8 != r1) goto La2
        La1:
            return r1
        La2:
            M0.o r8 = (M0.C0596o) r8
            java.util.List r8 = r8.f10011a
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = r6
        Lae:
            if (r10 >= r9) goto L39
            java.lang.Object r11 = r8.get(r10)
            M0.w r11 = (M0.w) r11
            boolean r11 = r11.b()
            if (r11 == 0) goto Lbf
            r5.f50892a = r3
            goto Ld2
        Lbf:
            int r10 = r10 + 1
            goto Lae
        Lc2:
            int r11 = r11 + 1
            goto L52
        Lc5:
            F.U r1 = new F.U
            java.lang.Object r2 = r9.get(r6)
            M0.w r2 = (M0.w) r2
            r1.<init>(r2)
            r5.f50892a = r1
        Ld2:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F.P0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

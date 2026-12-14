package b2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: b2.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1460x extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Object f22812j;

    /* renamed from: k, reason: collision with root package name */
    public int f22813k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ boolean f22814l;
    public final /* synthetic */ C1432E m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1460x(int i10, C1432E c1432e, Continuation continuation) {
        super(2, continuation);
        this.m = c1432e;
        this.n = i10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C1460x c1460x = new C1460x(this.n, this.m, continuation);
        c1460x.f22814l = ((Boolean) obj).booleanValue();
        return c1460x;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C1460x) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        if (r7 == r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f22813k
            b2.E r2 = r6.m
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L24
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r0 = r6.f22812j
            kotlin.ResultKt.a(r7)
            goto L47
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1e:
            boolean r1 = r6.f22814l
            kotlin.ResultKt.a(r7)
            goto L34
        L24:
            kotlin.ResultKt.a(r7)
            boolean r1 = r6.f22814l
            r6.f22814l = r1
            r6.f22813k = r4
            java.lang.Object r7 = r2.i(r6)
            if (r7 != r0) goto L34
            goto L44
        L34:
            if (r1 == 0) goto L4e
            b2.Q r1 = r2.g()
            r6.f22812j = r7
            r6.f22813k = r3
            java.lang.Object r1 = r1.b(r6)
            if (r1 != r0) goto L45
        L44:
            return r0
        L45:
            r0 = r7
            r7 = r1
        L47:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L53
        L4e:
            int r0 = r6.n
            r5 = r0
            r0 = r7
            r7 = r5
        L53:
            b2.d r1 = new b2.d
            if (r0 == 0) goto L5c
            int r2 = r0.hashCode()
            goto L5d
        L5c:
            r2 = 0
        L5d:
            r1.<init>(r2, r7, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1460x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package t1;

import dl.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f55024j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f55025k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h f55026l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z5, h hVar, long j10, Continuation continuation) {
        super(2, continuation);
        this.f55025k = z5;
        this.f55026l = hVar;
        this.m = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f55025k, this.f55026l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r11 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r11 == r0) goto L18;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f55024j
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.a(r11)
            goto L4f
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1a:
            kotlin.ResultKt.a(r11)
            r6 = r10
            goto L39
        L1f:
            kotlin.ResultKt.a(r11)
            boolean r11 = r10.f55025k
            t1.h r1 = r10.f55026l
            if (r11 != 0) goto L3f
            L0.d r4 = r1.f55034a
            r10.f55024j = r3
            r5 = 0
            long r7 = r10.m
            r9 = r10
            java.lang.Object r11 = r4.a(r5, r7, r9)
            r6 = r9
            if (r11 != r0) goto L39
            goto L4e
        L39:
            q1.y r11 = (q1.y) r11
            r11.getClass()
            goto L54
        L3f:
            r6 = r10
            L0.d r1 = r1.f55034a
            r6.f55024j = r2
            long r2 = r6.m
            r4 = 0
            java.lang.Object r11 = r1.a(r2, r4, r6)
            if (r11 != r0) goto L4f
        L4e:
            return r0
        L4f:
            q1.y r11 = (q1.y) r11
            r11.getClass()
        L54:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class H0 extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public long f4536k;

    /* renamed from: l, reason: collision with root package name */
    public int f4537l;
    public /* synthetic */ Object m;
    public final /* synthetic */ M0.w n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(M0.w wVar, Continuation continuation) {
        super(2, continuation);
        this.n = wVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        H0 h02 = new H0(this.n, continuation);
        h02.m = obj;
        return h02;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((H0) create((M0.N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003f -> B:5:0x0042). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.f4537l
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            long r3 = r7.f4536k
            java.lang.Object r1 = r7.m
            M0.N r1 = (M0.N) r1
            kotlin.ResultKt.a(r8)
            goto L42
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            kotlin.ResultKt.a(r8)
            java.lang.Object r8 = r7.m
            M0.N r8 = (M0.N) r8
            M0.w r1 = r7.n
            long r3 = r1.f10027b
            T0.c1 r1 = r8.e()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L34:
            r7.m = r1
            r7.f4536k = r3
            r7.f4537l = r2
            r8 = 3
            java.lang.Object r8 = F.R0.c(r1, r7, r8)
            if (r8 != r0) goto L42
            return r0
        L42:
            M0.w r8 = (M0.w) r8
            long r5 = r8.f10027b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L34
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: F.H0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

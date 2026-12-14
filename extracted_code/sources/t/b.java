package T;

import Cj.h;
import M0.N;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class b extends h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15165k;

    /* renamed from: l, reason: collision with root package name */
    public int f15166l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Function1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.f15165k = i10;
        this.n = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f15165k) {
            case 0:
                b bVar = new b(0, continuation, this.n);
                bVar.m = obj;
                return bVar;
            default:
                b bVar2 = new b(1, continuation, this.n);
                bVar2.m = obj;
                return bVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        N n = (N) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f15165k) {
        }
        return ((b) create(n, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0034 -> B:7:0x0037). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.f15165k
            kotlin.jvm.functions.Function1 r1 = r6.n
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            switch(r0) {
                case 0: goto L46;
                default: goto La;
            }
        La:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r4 = r6.f15166l
            if (r4 == 0) goto L22
            if (r4 != r3) goto L1c
            java.lang.Object r2 = r6.m
            M0.N r2 = (M0.N) r2
            kotlin.ResultKt.a(r7)
            goto L37
        L1c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
            throw r7
        L22:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.m
            M0.N r7 = (M0.N) r7
            r2 = r7
        L2a:
            M0.p r7 = M0.p.f10016a
            r6.m = r2
            r6.f15166l = r3
            java.lang.Object r7 = r2.b(r7, r6)
            if (r7 != r0) goto L37
            return r0
        L37:
            M0.o r7 = (M0.C0596o) r7
            boolean r7 = Ol.d.C(r7)
            r7 = r7 ^ r3
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r1.invoke(r7)
            goto L2a
        L46:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r4 = r6.f15166l
            r5 = 2
            if (r4 == 0) goto L65
            if (r4 == r3) goto L5d
            if (r4 != r5) goto L57
            kotlin.ResultKt.a(r7)
            goto L97
        L57:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
            throw r7
        L5d:
            java.lang.Object r2 = r6.m
            M0.N r2 = (M0.N) r2
            kotlin.ResultKt.a(r7)
            goto L78
        L65:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.m
            r2 = r7
            M0.N r2 = (M0.N) r2
            r6.m = r2
            r6.f15166l = r3
            java.lang.Object r7 = Cm.l.i(r2, r6)
            if (r7 != r0) goto L78
            goto La0
        L78:
            M0.w r7 = (M0.w) r7
            r7.a()
            long r3 = r7.f10028c
            z0.b r7 = new z0.b
            r7.<init>(r3)
            r1.invoke(r7)
            r7 = 0
            r6.m = r7
            r6.f15166l = r5
            F.K r7 = F.R0.f4595a
            M0.p r7 = M0.p.f10017b
            java.lang.Object r7 = F.R0.h(r2, r7, r6)
            if (r7 != r0) goto L97
            goto La0
        L97:
            M0.w r7 = (M0.w) r7
            if (r7 == 0) goto L9e
            r7.a()
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        La0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

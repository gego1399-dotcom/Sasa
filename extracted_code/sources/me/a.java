package Me;

import Cj.i;
import dl.G;
import fd.C3301c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class a extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f10249j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f10250k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Double f10251l;
    public final /* synthetic */ C3301c m;
    public final /* synthetic */ io.flutter.plugin.common.a n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Double d7, C3301c c3301c, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f10250k = dVar;
        this.f10251l = d7;
        this.m = c3301c;
        this.n = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f10250k, this.f10251l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003c, code lost:
    
        if (r7 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f10249j
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L22
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.ResultKt.a(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.getValue()
            goto L48
        L22:
            kotlin.ResultKt.a(r7)
            Me.d r7 = r6.f10250k
            com.google.android.recaptcha.internal.S3 r7 = r7.f10262b
            if (r7 == 0) goto L7a
            java.lang.Double r1 = r6.f10251l
            fd.c r5 = r6.m
            if (r1 == 0) goto L3f
            double r1 = r1.doubleValue()
            long r1 = (long) r1
            r6.f10249j = r3
            java.lang.Object r7 = r7.a(r5, r1, r6)
            if (r7 != r0) goto L48
            goto L47
        L3f:
            r6.f10249j = r2
            java.lang.Object r7 = r7.b(r5, r6)
            if (r7 != r0) goto L48
        L47:
            return r0
        L48:
            boolean r0 = kotlin.Result.m73isSuccessimpl(r7)
            io.flutter.plugin.common.a r1 = r6.n
            if (r0 == 0) goto L56
            r0 = r7
            java.lang.String r0 = (java.lang.String) r0
            r1.success(r0)
        L56:
            java.lang.Throwable r7 = kotlin.Result.m69exceptionOrNullimpl(r7)
            if (r7 == 0) goto L77
            boolean r0 = r7 instanceof fd.C3303e
            if (r0 == 0) goto L70
            fd.e r7 = (fd.C3303e) r7
            fd.d r0 = r7.f44674a
            int r0 = r0.f44672a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r7 = r7.f44675b
            r1.error(r0, r7, r4)
            goto L77
        L70:
            java.lang.String r7 = "FL_CAST_ERROR"
            java.lang.String r0 = "Not a RecaptchaError"
            r1.error(r7, r0, r4)
        L77:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7a:
            java.lang.String r7 = "recaptchaClient"
            kotlin.jvm.internal.Intrinsics.k(r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Me.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

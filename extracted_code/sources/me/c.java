package Me;

import Cj.i;
import android.app.Application;
import dl.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class c extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f10256j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f10257k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Double f10258l;
    public final /* synthetic */ Application m;
    public final /* synthetic */ String n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d f10259o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f10260p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Double d7, Application application, String str, d dVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f10258l = d7;
        this.m = application;
        this.n = str;
        this.f10259o = dVar;
        this.f10260p = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f10258l, this.m, this.n, this.f10259o, this.f10260p, continuation);
        cVar.f10257k = obj;
        return cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (r12 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        if (r12 == r0) goto L16;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f10257k
            dl.G r0 = (dl.G) r0
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r11.f10256j
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L26
            if (r1 == r3) goto L13
            if (r1 != r2) goto L1e
        L13:
            kotlin.ResultKt.a(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r12 = r12.getValue()
            r10 = r11
            goto L52
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L26:
            kotlin.ResultKt.a(r12)
            fd.b r5 = fd.C3300b.f44659a
            java.lang.Double r12 = r11.f10258l
            android.app.Application r6 = r11.m
            java.lang.String r7 = r11.n
            if (r12 == 0) goto L44
            double r1 = r12.doubleValue()
            long r8 = (long) r1
            r11.f10257k = r4
            r11.f10256j = r3
            r10 = r11
            java.lang.Object r12 = r5.a(r6, r7, r8, r10)
            if (r12 != r0) goto L52
            goto L51
        L44:
            r10 = r11
            r10.f10257k = r4
            r10.f10256j = r2
            r8 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r12 = r5.a(r6, r7, r8, r10)
            if (r12 != r0) goto L52
        L51:
            return r0
        L52:
            boolean r0 = kotlin.Result.m73isSuccessimpl(r12)
            io.flutter.plugin.common.a r1 = r10.f10260p
            if (r0 == 0) goto L66
            r0 = r12
            com.google.android.recaptcha.internal.S3 r0 = (com.google.android.recaptcha.internal.S3) r0
            Me.d r2 = r10.f10259o
            r2.f10262b = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.success(r0)
        L66:
            java.lang.Throwable r12 = kotlin.Result.m69exceptionOrNullimpl(r12)
            if (r12 == 0) goto L87
            boolean r0 = r12 instanceof fd.C3303e
            if (r0 == 0) goto L80
            fd.e r12 = (fd.C3303e) r12
            fd.d r0 = r12.f44674a
            int r0 = r0.f44672a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r12 = r12.f44675b
            r1.error(r0, r12, r4)
            goto L87
        L80:
            java.lang.String r12 = "FL_CAST_ERROR"
            java.lang.String r0 = "Not a RecaptchaError"
            r1.error(r12, r0, r4)
        L87:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: Me.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

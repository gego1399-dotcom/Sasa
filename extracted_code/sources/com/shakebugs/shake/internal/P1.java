package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeReportConfiguration;
import com.shakebugs.shake.report.ShakeReportData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import nl.InterfaceC4450a;

/* loaded from: classes4.dex */
public final class P1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC4450a f40185j;

    /* renamed from: k, reason: collision with root package name */
    public p8 f40186k;

    /* renamed from: l, reason: collision with root package name */
    public Object f40187l;
    public Object m;
    public ShakeReportConfiguration n;

    /* renamed from: o, reason: collision with root package name */
    public String f40188o;

    /* renamed from: p, reason: collision with root package name */
    public int f40189p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p8 f40190q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ShakeReportData f40191r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ShakeReportData f40192s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ShakeReportConfiguration f40193t;
    public final /* synthetic */ String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1(p8 p8Var, ShakeReportData shakeReportData, ShakeReportData shakeReportData2, ShakeReportConfiguration shakeReportConfiguration, String str, Continuation continuation) {
        super(2, continuation);
        this.f40190q = p8Var;
        this.f40191r = shakeReportData;
        this.f40192s = shakeReportData2;
        this.f40193t = shakeReportConfiguration;
        this.u = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new P1(this.f40190q, this.f40191r, this.f40192s, this.f40193t, this.u, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((P1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(1:(3:(1:(1:(6:7|8|9|10|11|12)(2:19|20))(10:21|22|23|24|25|(2:27|(3:29|(1:31)(1:36)|(1:33)))(1:38)|37|10|11|12))(12:41|42|43|44|45|(1:47)|48|(14:50|(1:52)|53|(1:55)|56|(1:58)|59|(1:61)|62|(1:64)|65|(2:67|35)|25|(0)(0))|37|10|11|12)|17|18)(1:71))(3:80|(1:82)|35)|72|73|74|(2:76|35)(9:77|45|(0)|48|(0)|37|10|11|12)) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0163, code lost:
    
        if (dl.J.C(r1, r3, r15) == r7) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d6, code lost:
    
        r2 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0134 A[Catch: all -> 0x00d5, TryCatch #1 {all -> 0x00d5, blocks: (B:25:0x012c, B:27:0x0134, B:29:0x0138, B:31:0x0142, B:33:0x014c, B:38:0x0166, B:45:0x00c1, B:47:0x00cd, B:48:0x00d9, B:50:0x00e7, B:53:0x00f1, B:55:0x0103, B:56:0x0106, B:58:0x010a, B:59:0x010d, B:61:0x0111, B:62:0x0114, B:64:0x0118, B:65:0x011b, B:74:0x0097), top: B:73:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0166 A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #1 {all -> 0x00d5, blocks: (B:25:0x012c, B:27:0x0134, B:29:0x0138, B:31:0x0142, B:33:0x014c, B:38:0x0166, B:45:0x00c1, B:47:0x00cd, B:48:0x00d9, B:50:0x00e7, B:53:0x00f1, B:55:0x0103, B:56:0x0106, B:58:0x010a, B:59:0x010d, B:61:0x0111, B:62:0x0114, B:64:0x0118, B:65:0x011b, B:74:0x0097), top: B:73:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd A[Catch: all -> 0x00d5, TryCatch #1 {all -> 0x00d5, blocks: (B:25:0x012c, B:27:0x0134, B:29:0x0138, B:31:0x0142, B:33:0x014c, B:38:0x0166, B:45:0x00c1, B:47:0x00cd, B:48:0x00d9, B:50:0x00e7, B:53:0x00f1, B:55:0x0103, B:56:0x0106, B:58:0x010a, B:59:0x010d, B:61:0x0111, B:62:0x0114, B:64:0x0118, B:65:0x011b, B:74:0x0097), top: B:73:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7 A[Catch: all -> 0x00d5, TryCatch #1 {all -> 0x00d5, blocks: (B:25:0x012c, B:27:0x0134, B:29:0x0138, B:31:0x0142, B:33:0x014c, B:38:0x0166, B:45:0x00c1, B:47:0x00cd, B:48:0x00d9, B:50:0x00e7, B:53:0x00f1, B:55:0x0103, B:56:0x0106, B:58:0x010a, B:59:0x010d, B:61:0x0111, B:62:0x0114, B:64:0x0118, B:65:0x011b, B:74:0x0097), top: B:73:0x0097 }] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.P1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

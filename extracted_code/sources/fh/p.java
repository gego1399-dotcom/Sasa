package fh;

import android.content.Context;
import com.deliveryhero.perseus.Perseus;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import dl.C3067t;
import dl.J;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f44763a;

    /* renamed from: b, reason: collision with root package name */
    public static final C3067t f44764b = J.a();

    /* renamed from: c, reason: collision with root package name */
    public static final C3067t f44765c = J.a();

    /* renamed from: d, reason: collision with root package name */
    public static volatile Mg.f f44766d;

    public static final void a(Context context, PerseusParamsConfig perseusParamsConfig) {
        Intrinsics.d(context, "context");
        if (!f44763a) {
            PerseusApp.init(context, perseusParamsConfig);
            Mg.f fVar = f44766d;
            if (fVar != null) {
                Perseus.setLogger(fVar);
                Unit unit = Unit.INSTANCE;
            }
            f44763a = true;
            f44764b.U(Unit.INSTANCE);
            return;
        }
        String userId = perseusParamsConfig.getUserId();
        if (userId.length() > 0) {
            PerseusApp.setUserId(userId);
        }
        String adjustId = perseusParamsConfig.getAdjustId();
        if (adjustId != null && adjustId.length() > 0) {
            PerseusApp.setAdjustId(adjustId);
        }
        String advertisingId = perseusParamsConfig.getAdvertisingId();
        if (advertisingId != null && advertisingId.length() > 0) {
            PerseusApp.setAdvertisingId(advertisingId);
        }
        String countryCode = perseusParamsConfig.getCountryCode();
        if (countryCode.length() > 0) {
            PerseusApp.setCountryCode(countryCode);
        }
        String globalEntityId = perseusParamsConfig.getGlobalEntityId();
        if (globalEntityId != null && globalEntityId.length() > 0) {
            String upperCase = globalEntityId.toUpperCase(Locale.ROOT);
            Intrinsics.c(upperCase, "toUpperCase(...)");
            PerseusApp.setGlobalEntityId(upperCase);
        }
        f44765c.U(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(Cj.c r4) {
        /*
            boolean r0 = r4 instanceof fh.l
            if (r0 == 0) goto L13
            r0 = r4
            fh.l r0 = (fh.l) r0
            int r1 = r0.f44755k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44755k = r1
            goto L18
        L13:
            fh.l r0 = new fh.l
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f44754j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f44755k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L31:
            kotlin.ResultKt.a(r4)
            r0.f44755k = r3
            dl.t r4 = fh.p.f44764b
            java.lang.Object r4 = r4.g(r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            com.deliveryhero.perseus.PerseusEvent$Identifier r4 = new com.deliveryhero.perseus.PerseusEvent$Identifier
            r0 = 0
            r4.<init>(r0, r3, r0)
            java.lang.String r4 = r4.getValue()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.p.b(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(Cj.c r4) {
        /*
            boolean r0 = r4 instanceof fh.m
            if (r0 == 0) goto L13
            r0 = r4
            fh.m r0 = (fh.m) r0
            int r1 = r0.f44757k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44757k = r1
            goto L18
        L13:
            fh.m r0 = new fh.m
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f44756j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f44757k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L31:
            kotlin.ResultKt.a(r4)
            r0.f44757k = r3
            dl.t r4 = fh.p.f44764b
            java.lang.Object r4 = r4.g(r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r4 = com.deliveryhero.perseus.PerseusApp.getClientId()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.p.c(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(Cj.c r4) {
        /*
            boolean r0 = r4 instanceof fh.n
            if (r0 == 0) goto L13
            r0 = r4
            fh.n r0 = (fh.n) r0
            int r1 = r0.f44759k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44759k = r1
            goto L18
        L13:
            fh.n r0 = new fh.n
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f44758j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f44759k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L31:
            kotlin.ResultKt.a(r4)
            r0.f44759k = r3
            dl.t r4 = fh.p.f44764b
            java.lang.Object r4 = r4.g(r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r4 = com.deliveryhero.perseus.PerseusApp.getSessionId()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.p.d(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(java.lang.String r11, java.util.LinkedHashMap r12, Cj.c r13) {
        /*
            boolean r0 = r13 instanceof fh.o
            if (r0 == 0) goto L13
            r0 = r13
            fh.o r0 = (fh.o) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            fh.o r0 = new fh.o
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f44762l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.util.LinkedHashMap r12 = r0.f44761k
            java.lang.String r11 = r0.f44760j
            kotlin.ResultKt.a(r13)
        L2c:
            r4 = r11
            r6 = r12
            goto L49
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.a(r13)
            r0.f44760j = r11
            r0.f44761k = r12
            r0.m = r3
            dl.t r13 = fh.p.f44765c
            java.lang.Object r13 = r13.g(r0)
            if (r13 != r1) goto L2c
            return r1
        L49:
            java.lang.String r11 = "perseusDataSource"
            java.lang.Object r11 = r6.get(r11)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L55
            java.lang.String r11 = "client"
        L55:
            r5 = r11
            com.deliveryhero.perseus.PerseusEvent r2 = new com.deliveryhero.perseus.PerseusEvent
            r9 = 49
            r10 = 0
            r3 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            com.deliveryhero.perseus.PerseusApp.execute(r2)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: fh.p.e(java.lang.String, java.util.LinkedHashMap, Cj.c):java.lang.Object");
    }
}

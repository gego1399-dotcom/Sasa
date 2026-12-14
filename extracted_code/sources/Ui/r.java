package ui;

import Rj.InterfaceC0848d;
import ug.n0;
import vi.C5066c;

/* loaded from: classes4.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Am.b f55932a = Am.d.c("io.ktor.client.plugins.HttpCallValidator");

    /* renamed from: b, reason: collision with root package name */
    public static final C5066c f55933b = q1.z.b("HttpResponseValidator", C4970m.f55919a, new n0(11));

    /* renamed from: c, reason: collision with root package name */
    public static final Mi.a f55934c;

    static {
        Rj.y yVar;
        InterfaceC0848d b7 = kotlin.jvm.internal.w.f50902a.b(Boolean.class);
        try {
            yVar = kotlin.jvm.internal.w.a(Boolean.TYPE);
        } catch (Throwable unused) {
            yVar = null;
        }
        f55934c = new Mi.a("ExpectSuccessAttributeKey", new Qi.a(b7, yVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit a(java.util.List r4, java.lang.Throwable r5, Bi.b r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof ui.C4972o
            if (r0 == 0) goto L13
            r0 = r7
            ui.o r0 = (ui.C4972o) r0
            int r1 = r0.f55924k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55924k = r1
            goto L18
        L13:
            ui.o r0 = new ui.o
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f55923j
            Bj.h.getCOROUTINE_SUSPENDED()
            int r0 = r0.f55924k
            if (r0 == 0) goto L35
            r4 = 1
            if (r0 == r4) goto L27
            r4 = 2
            if (r0 != r4) goto L2b
        L27:
            kotlin.ResultKt.a(r7)
            goto L33
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            r4 = 0
            goto L5d
        L35:
            kotlin.ResultKt.a(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Processing exception "
            r7.<init>(r0)
            r7.append(r5)
            java.lang.String r5 = " for request "
            r7.append(r5)
            Fi.M r5 = r6.getUrl()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            Am.b r6 = ui.r.f55932a
            r6.r(r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L5d:
            boolean r5 = r4.hasNext()
            if (r5 != 0) goto L66
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L66:
            java.lang.Object r4 = r4.next()
            if (r4 != 0) goto L72
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L72:
            java.lang.ClassCastException r4 = new java.lang.ClassCastException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ui.r.a(java.util.List, java.lang.Throwable, Bi.b, Cj.c):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(java.util.List r4, Ci.c r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof ui.C4973p
            if (r0 == 0) goto L13
            r0 = r6
            ui.p r0 = (ui.C4973p) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ui.p r0 = new ui.p
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f55927l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.util.Iterator r4 = r0.f55926k
            Ci.c r5 = r0.f55925j
            kotlin.ResultKt.a(r6)
            goto L5d
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.a(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Validating response for request "
            r6.<init>(r2)
            pi.f r2 = r5.b()
            Bi.b r2 = r2.c()
            Fi.M r2 = r2.getUrl()
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            Am.b r2 = ui.r.f55932a
            r2.r(r6)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L5d:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L76
            java.lang.Object r6 = r4.next()
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r0.f55925j = r5
            r0.f55926k = r4
            r0.m = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L5d
            return r1
        L76:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ui.r.b(java.util.List, Ci.c, Cj.c):java.lang.Object");
    }
}

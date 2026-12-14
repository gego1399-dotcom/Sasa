package Ke;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final r f9165a;

    /* renamed from: b, reason: collision with root package name */
    public final r f9166b;

    public l(r localOverrideSettings, r remoteSettings) {
        Intrinsics.d(localOverrideSettings, "localOverrideSettings");
        Intrinsics.d(remoteSettings, "remoteSettings");
        this.f9165a = localOverrideSettings;
        this.f9166b = remoteSettings;
    }

    public final double a() {
        Double c2 = this.f9165a.c();
        if (c2 != null) {
            double doubleValue = c2.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double c4 = this.f9166b.c();
        if (c4 != null) {
            double doubleValue2 = c4.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r6.d(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Cj.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof Ke.k
            if (r0 == 0) goto L13
            r0 = r6
            Ke.k r0 = (Ke.k) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            Ke.k r0 = new Ke.k
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f9163k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r6)
            goto L59
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            Ke.l r2 = r0.f9162j
            kotlin.ResultKt.a(r6)
            goto L4b
        L3a:
            kotlin.ResultKt.a(r6)
            r0.f9162j = r5
            r0.m = r4
            Ke.r r6 = r5.f9165a
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L4a
            goto L58
        L4a:
            r2 = r5
        L4b:
            Ke.r r6 = r2.f9166b
            r2 = 0
            r0.f9162j = r2
            r0.m = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L59
        L58:
            return r1
        L59:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Ke.l.b(Cj.c):java.lang.Object");
    }
}

package com.incognia.internal;

import android.content.Context;
import com.incognia.internal.Zno;
import java.util.List;

/* loaded from: classes.dex */
public final class Zno {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f36859W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f36860b;

    /* renamed from: f9, reason: collision with root package name */
    public static final String f36858f9 = (String) wGk.FJ0.getValue();
    public static final String sVU = (String) wGk.f38472U.getValue();
    public static final String gmP = (String) wGk.AS.getValue();

    /* renamed from: J, reason: collision with root package name */
    public static final String f36855J = (String) wGk.V6t.getValue();
    public static final String PqK = (String) wGk.vcp.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f36857V = (String) wGk.at.getValue();
    public static final String olU = (String) wGk.v6n.getValue();

    /* renamed from: R, reason: collision with root package name */
    public static final String f36856R = (String) wGk.eym.getValue();
    public static final String DOu = (String) wGk.lqg.getValue();
    public static final String IB = (String) wGk.f38524la.getValue();
    public static final String Qs = (String) wGk.f38441Mf.getValue();

    public Zno(Context context, pl2 pl2Var) {
        this.f36860b = context;
        this.f36859W = pl2Var;
    }

    public final void b(final long j10, final Integer num, final List list) {
        this.f36859W.b(new d7p() { // from class: dg.C
            @Override // com.incognia.internal.d7p
            public final void run() {
                Zno.b(Zno.this, j10, num, list);
            }
        });
    }

    public static final void b(Zno zno, long j10, Integer num, List list) {
        zno.getClass();
        kT kTVar = QHn.f36286b;
        String str = f36858f9;
        M39 m39 = (M39) kTVar.b(bFB.f36958b, str);
        Integer num2 = null;
        List list2 = m39 != null ? m39.f35886f9 : null;
        Integer valueOf = m39 != null ? Integer.valueOf(m39.f35884W) : null;
        if (valueOf == null) {
            M39 b7 = zno.b();
            if (b7 != null) {
                num2 = Integer.valueOf(b7.f35884W);
            }
        } else {
            num2 = valueOf;
        }
        int intValue = num != null ? num.intValue() : num2 != null ? num2.intValue() : 0;
        if (list == null) {
            list = list2;
        }
        kTVar.b(str, new M39(j10, intValue, list), sb.f38095b);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(1:3)(2:37|(1:39)(2:40|(1:42)(2:43|44)))|4|5|6|(9:8|(1:10)(1:34)|11|12|13|14|(4:16|(1:18)(1:30)|19|(4:21|(1:23)(1:27)|24|25)(1:28))|31|(0)(0))|35|12|13|14|(0)|31|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064 A[Catch: all -> 0x007a, TryCatch #1 {all -> 0x007a, blocks: (B:14:0x005e, B:16:0x0064, B:18:0x0068, B:19:0x0075, B:30:0x006f), top: B:13:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.incognia.internal.M39 b() {
        /*
            r5 = this;
            com.incognia.internal.vQ r0 = new com.incognia.internal.vQ
            android.content.Context r1 = r5.f36860b
            java.lang.String r2 = com.incognia.internal.Zno.f36856R
            r0.<init>(r1, r2)
            com.incognia.internal.vQ r1 = new com.incognia.internal.vQ
            android.content.Context r2 = r5.f36860b
            java.lang.String r3 = com.incognia.internal.Zno.DOu
            r1.<init>(r2, r3)
            com.incognia.internal.vQ r2 = new com.incognia.internal.vQ
            android.content.Context r3 = r5.f36860b
            java.lang.String r4 = com.incognia.internal.Zno.IB
            r2.<init>(r3, r4)
            com.incognia.internal.d9U r3 = new com.incognia.internal.d9U
            r3.<init>(r1, r2, r0)
            com.incognia.internal.bdh r0 = r3.b()
            com.incognia.internal.GmL r3 = com.incognia.internal.GmL.f35597W
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r4 = 0
            if (r3 == 0) goto L30
            java.lang.String r0 = com.incognia.internal.Zno.f36855J
            goto L3b
        L30:
            com.incognia.internal.Q7W r1 = com.incognia.internal.Q7W.f36279W
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L90
            java.lang.String r0 = com.incognia.internal.Zno.gmP
            r1 = r2
        L3b:
            java.lang.String r2 = com.incognia.internal.Zno.PqK
            java.lang.Object r0 = r1.b(r0, r2)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L59
            boolean r2 = r0 instanceof java.lang.String     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto L4e
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L59
            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L59
            goto L54
        L4e:
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L59
            long r2 = r0.longValue()     // Catch: java.lang.Throwable -> L59
        L54:
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L59
            goto L5a
        L59:
            r0 = r4
        L5a:
            java.lang.String r2 = com.incognia.internal.Zno.olU
            java.lang.String r3 = com.incognia.internal.Zno.f36857V
            java.lang.Object r1 = r1.b(r2, r3)     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L7a
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L7a
            if (r2 == 0) goto L6f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L7a
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L7a
            goto L75
        L6f:
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L7a
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L7a
        L75:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L7a
            goto L7b
        L7a:
            r1 = r4
        L7b:
            if (r0 == 0) goto L8f
            com.incognia.internal.M39 r2 = new com.incognia.internal.M39
            long r3 = r0.longValue()
            if (r1 == 0) goto L8a
            int r0 = r1.intValue()
            goto L8b
        L8a:
            r0 = 0
        L8b:
            r2.<init>(r0, r3)
            return r2
        L8f:
            return r4
        L90:
            com.incognia.internal.odR r1 = com.incognia.internal.odR.f37817W
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L99
            return r4
        L99:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Zno.b():com.incognia.internal.M39");
    }
}

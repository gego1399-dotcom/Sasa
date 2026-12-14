package com.incognia.internal;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class Dm {

    /* renamed from: f9, reason: collision with root package name */
    public static final ArrayList f35351f9 = CollectionsKt.z((String) wGk.ESK.getValue(), (String) wGk.JOo.getValue(), (String) wGk.yzp.getValue(), (String) wGk.Kp.getValue(), (String) wGk.abb.getValue(), (String) wGk.OF.getValue(), (String) wGk.x63.getValue(), (String) wGk.bO.getValue(), (String) wGk.wSb.getValue(), (String) wGk.Yx7.getValue());

    /* renamed from: W, reason: collision with root package name */
    public final S0A f35352W;

    /* renamed from: b, reason: collision with root package name */
    public final FW f35353b;

    public Dm(S0A s0a, FW fw) {
        this.f35353b = fw;
        this.f35352W = s0a;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00be A[Catch: all -> 0x00cd, TRY_ENTER, TryCatch #2 {all -> 0x00cd, blocks: (B:13:0x008f, B:18:0x00a2, B:25:0x00be, B:28:0x00c7), top: B:12:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set b() {
        /*
            r9 = this;
            com.incognia.internal.S0A r0 = r9.f35352W
            kotlin.Lazy r1 = com.incognia.internal.wGk.tRh
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.util.ArrayList r2 = com.incognia.internal.Dm.f35351f9
            java.util.List r0 = r0.b(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.C(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L5f
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            com.incognia.internal.FW r3 = r9.f35353b
            r3.getClass()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.io.File r4 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r4 = r4.getAbsolutePath()
            r3.append(r4)
            java.lang.String r4 = "/Android/data"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r3 = 47
            r4.append(r3)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.add(r2)
            goto L1d
        L5f:
            r0 = 0
            com.incognia.internal.S0A r2 = r9.f35352W     // Catch: java.lang.Throwable -> Ld8
            kotlin.Lazy r3 = com.incognia.internal.wGk.oL     // Catch: java.lang.Throwable -> Ld8
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> Ld8
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> Ld8
            java.util.List r2 = r2.b(r3, r4)     // Catch: java.lang.Throwable -> Ld8
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.h0(r1, r2)     // Catch: java.lang.Throwable -> Ld8
            java.util.Set r1 = kotlin.collections.CollectionsKt.K0(r1)     // Catch: java.lang.Throwable -> Ld8
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld8
            r2.<init>()     // Catch: java.lang.Throwable -> Ld8
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Ld8
        L83:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> Ld8
            if (r3 == 0) goto Ld4
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> Ld8
            com.incognia.internal.FW r4 = r9.f35353b     // Catch: java.lang.Throwable -> Lcd
            r4.getClass()     // Catch: java.lang.Throwable -> Lcd
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L9e
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L9e
            boolean r4 = r4.exists()     // Catch: java.lang.Throwable -> L9e
            goto L9f
        L9e:
            r4 = 0
        L9f:
            if (r4 != 0) goto La2
            goto Lcd
        La2:
            com.incognia.internal.FW r4 = r9.f35353b     // Catch: java.lang.Throwable -> Lcd
            r4.getClass()     // Catch: java.lang.Throwable -> Lcd
            r4 = 0
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> Lbb
            r6.<init>(r3)     // Catch: java.lang.Throwable -> Lbb
            long r6 = r6.lastModified()     // Catch: java.lang.Throwable -> Lbb
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 <= 0) goto Lbb
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> Lbb
            goto Lbc
        Lbb:
            r6 = r0
        Lbc:
            if (r6 == 0) goto Lcd
            long r6 = r6.longValue()     // Catch: java.lang.Throwable -> Lcd
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 > 0) goto Lc7
            goto Lcd
        Lc7:
            com.incognia.internal.Z1e r4 = new com.incognia.internal.Z1e     // Catch: java.lang.Throwable -> Lcd
            r4.<init>(r3, r6)     // Catch: java.lang.Throwable -> Lcd
            goto Lce
        Lcd:
            r4 = r0
        Lce:
            if (r4 == 0) goto L83
            r2.add(r4)     // Catch: java.lang.Throwable -> Ld8
            goto L83
        Ld4:
            java.util.Set r0 = kotlin.collections.CollectionsKt.K0(r2)     // Catch: java.lang.Throwable -> Ld8
        Ld8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Dm.b():java.util.Set");
    }
}

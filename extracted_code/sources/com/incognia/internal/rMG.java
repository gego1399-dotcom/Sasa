package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class rMG implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final wmy f38013W;

    /* renamed from: b, reason: collision with root package name */
    public final AP f38014b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38015f9 = LazyKt.lazy(sI.f38076b);

    public rMG(AP ap, wmy wmyVar) {
        this.f38014b = ap;
        this.f38013W = wmyVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38015f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|(7:1|2|3|4|5|(1:7)|8)|(21:10|11|12|13|(1:15)|16|(14:18|19|20|21|(1:23)|24|(7:26|27|28|29|30|31|32)|38|27|28|29|30|31|32)|41|19|20|21|(0)|24|(0)|38|27|28|29|30|31|32)|44|11|12|13|(0)|16|(0)|41|19|20|21|(0)|24|(0)|38|27|28|29|30|31|32) */
    /* JADX WARN: Can't wrap try/catch for region: R(30:0|1|2|3|4|5|(1:7)|8|(21:10|11|12|13|(1:15)|16|(14:18|19|20|21|(1:23)|24|(7:26|27|28|29|30|31|32)|38|27|28|29|30|31|32)|41|19|20|21|(0)|24|(0)|38|27|28|29|30|31|32)|44|11|12|13|(0)|16|(0)|41|19|20|21|(0)|24|(0)|38|27|28|29|30|31|32) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:13:0x0026, B:15:0x002f, B:16:0x0033, B:18:0x003b), top: B:12:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:13:0x0026, B:15:0x002f, B:16:0x0033, B:18:0x003b), top: B:12:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:21:0x0045, B:23:0x004e, B:24:0x0052, B:26:0x005a), top: B:20:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:21:0x0045, B:23:0x004e, B:24:0x0052, B:26:0x005a), top: B:20:0x0045 }] */
    @Override // com.incognia.internal.P0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.yE r7, com.incognia.internal.WA r8) {
        /*
            r6 = this;
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L83
            com.incognia.internal.HLa r7 = new com.incognia.internal.HLa     // Catch: java.lang.Throwable -> L83
            com.incognia.internal.wmy r0 = r6.f38013W     // Catch: java.lang.Throwable -> L83
            r1 = 0
            android.content.Context r2 = r0.f38589b     // Catch: java.lang.Throwable -> L23
            r3 = 1
            android.net.Uri r2 = android.media.RingtoneManager.getActualDefaultRingtoneUri(r2, r3)     // Catch: java.lang.Throwable -> L23
            if (r2 != 0) goto L14
            android.net.Uri r2 = android.media.RingtoneManager.getDefaultUri(r3)     // Catch: java.lang.Throwable -> L23
        L14:
            android.content.Context r3 = r0.f38589b     // Catch: java.lang.Throwable -> L23
            android.media.Ringtone r2 = android.media.RingtoneManager.getRingtone(r3, r2)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L23
            android.content.Context r0 = r0.f38589b     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r2.getTitle(r0)     // Catch: java.lang.Throwable -> L23
            goto L24
        L23:
            r0 = r1
        L24:
            com.incognia.internal.wmy r2 = r6.f38013W     // Catch: java.lang.Throwable -> L83
            android.content.Context r3 = r2.f38589b     // Catch: java.lang.Throwable -> L42
            r4 = 4
            android.net.Uri r3 = android.media.RingtoneManager.getActualDefaultRingtoneUri(r3, r4)     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L33
            android.net.Uri r3 = android.media.RingtoneManager.getDefaultUri(r4)     // Catch: java.lang.Throwable -> L42
        L33:
            android.content.Context r4 = r2.f38589b     // Catch: java.lang.Throwable -> L42
            android.media.Ringtone r3 = android.media.RingtoneManager.getRingtone(r4, r3)     // Catch: java.lang.Throwable -> L42
            if (r3 == 0) goto L42
            android.content.Context r2 = r2.f38589b     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r3.getTitle(r2)     // Catch: java.lang.Throwable -> L42
            goto L43
        L42:
            r2 = r1
        L43:
            com.incognia.internal.wmy r3 = r6.f38013W     // Catch: java.lang.Throwable -> L83
            android.content.Context r4 = r3.f38589b     // Catch: java.lang.Throwable -> L61
            r5 = 2
            android.net.Uri r4 = android.media.RingtoneManager.getActualDefaultRingtoneUri(r4, r5)     // Catch: java.lang.Throwable -> L61
            if (r4 != 0) goto L52
            android.net.Uri r4 = android.media.RingtoneManager.getDefaultUri(r5)     // Catch: java.lang.Throwable -> L61
        L52:
            android.content.Context r5 = r3.f38589b     // Catch: java.lang.Throwable -> L61
            android.media.Ringtone r4 = android.media.RingtoneManager.getRingtone(r5, r4)     // Catch: java.lang.Throwable -> L61
            if (r4 == 0) goto L61
            android.content.Context r3 = r3.f38589b     // Catch: java.lang.Throwable -> L61
            java.lang.String r3 = r4.getTitle(r3)     // Catch: java.lang.Throwable -> L61
            goto L62
        L61:
            r3 = r1
        L62:
            com.incognia.internal.AP r4 = r6.f38014b     // Catch: java.lang.Throwable -> L83
            android.media.AudioManager r4 = r4.f35147b     // Catch: java.lang.Throwable -> L6e
            int r4 = r4.getRingerMode()     // Catch: java.lang.Throwable -> L6e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L6e
        L6e:
            r7.<init>(r1, r0, r2, r3)     // Catch: java.lang.Throwable -> L83
            com.incognia.internal.Vpx r0 = new com.incognia.internal.Vpx     // Catch: java.lang.Throwable -> L83
            kotlin.Lazy r1 = com.incognia.internal.wGk.f38487Y3     // Catch: java.lang.Throwable -> L83
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L83
            r0.<init>(r1, r7)     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = kotlin.Result.m66constructorimpl(r0)     // Catch: java.lang.Throwable -> L83
            goto L8e
        L83:
            r7 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m66constructorimpl(r7)
        L8e:
            com.incognia.internal.Bo7.b(r7, r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.rMG.b(com.incognia.internal.yE, com.incognia.internal.WA):void");
    }
}

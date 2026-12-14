package com.incognia.internal;

/* loaded from: classes.dex */
public final class Rm {
    public Rm(W6 w6) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList b(java.util.List r19, com.incognia.internal.g9B r20) {
        /*
            r18 = this;
            r0 = r20
            r1 = 0
            if (r19 == 0) goto Lcb
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r19.iterator()
        Le:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lca
            java.lang.Object r4 = r3.next()
            android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
            if (r4 == 0) goto Lbb
            com.incognia.internal.MM r5 = new com.incognia.internal.MM
            int r6 = r4.level
            int r7 = r4.frequency
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MICROSECONDS
            long r9 = r4.timestamp
            long r8 = r8.toMillis(r9)
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 + r8
            long r8 = android.os.SystemClock.elapsedRealtime()
            long r8 = r10 - r8
            if (r0 == 0) goto L3a
            java.lang.String r10 = r0.sVU
            goto L3b
        L3a:
            r10 = r1
        L3b:
            r11 = 0
            if (r10 != 0) goto L40
            r10 = r11
            goto L48
        L40:
            java.lang.String r10 = r0.sVU
            java.lang.String r12 = r4.BSSID
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
        L48:
            java.lang.String r12 = r4.capabilities
            r13 = 2
            if (r12 != 0) goto L4e
            goto L5d
        L4e:
            kotlin.text.Regex r14 = new kotlin.text.Regex
            java.lang.String r15 = "(WPA)|(WEP)"
            r14.<init>(r15)
            kotlin.text.MatchResult r12 = kotlin.text.Regex.find$default(r14, r12, r11, r13, r1)
            if (r12 == 0) goto L5d
            r12 = 1
            goto L5e
        L5d:
            r12 = r11
        L5e:
            com.incognia.internal.CnH r14 = com.incognia.internal.CnH.f35271b
            r15 = 33
            boolean r15 = com.incognia.internal.CnH.b(r14, r15, r11, r13)
            if (r15 == 0) goto L7d
            android.net.wifi.WifiSsid r15 = r4.getWifiSsid()
            if (r15 == 0) goto L79
            java.lang.String r15 = r15.toString()
            java.lang.String r15 = com.incognia.internal.ZY9.b(r15)
        L76:
            r16 = r1
            goto L80
        L79:
            r15 = r1
            r16 = r15
            goto L80
        L7d:
            java.lang.String r15 = r4.SSID
            goto L76
        L80:
            java.lang.String r1 = r4.BSSID
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r1 = r1.toLowerCase(r11)
            r11 = 23
            r0 = 0
            boolean r17 = com.incognia.internal.CnH.b(r14, r11, r0, r13)
            if (r17 == 0) goto L9b
            int r0 = r4.channelWidth
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r19 = r0
            r0 = 0
            goto L9d
        L9b:
            r19 = r16
        L9d:
            boolean r0 = com.incognia.internal.CnH.b(r14, r11, r0, r13)
            if (r0 == 0) goto Lb2
            boolean r0 = r4.is80211mcResponder()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r11 = r12
            r12 = r15
            r15 = r0
        Lae:
            r14 = r19
            r13 = r1
            goto Lb7
        Lb2:
            r11 = r12
            r12 = r15
            r15 = r16
            goto Lae
        Lb7:
            r5.<init>(r6, r7, r8, r10, r11, r12, r13, r14, r15)
            goto Lbf
        Lbb:
            r16 = r1
            r5 = r16
        Lbf:
            if (r5 == 0) goto Lc4
            r2.add(r5)
        Lc4:
            r0 = r20
            r1 = r16
            goto Le
        Lca:
            return r2
        Lcb:
            r16 = r1
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Rm.b(java.util.List, com.incognia.internal.g9B):java.util.ArrayList");
    }
}

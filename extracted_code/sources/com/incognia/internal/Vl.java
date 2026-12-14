package com.incognia.internal;

/* loaded from: classes.dex */
public final class Vl {

    /* renamed from: b, reason: collision with root package name */
    public Runtime f36591b;

    public final synchronized Runtime b() {
        try {
            if (this.f36591b == null) {
                this.f36591b = Runtime.getRuntime();
            }
        } catch (Throwable unused) {
            return null;
        }
        return this.f36591b;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList b(java.lang.String r6, java.util.Set r7) {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L69
            r1 = 0
            java.lang.Runtime r2 = r5.b()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L32
            int r3 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L32
            r4 = 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.String r6 = java.lang.String.format(r6, r3)     // Catch: java.lang.Throwable -> L32
            java.lang.Process r6 = r2.exec(r6)     // Catch: java.lang.Throwable -> L32
            if (r6 == 0) goto L32
            java.io.InputStream r6 = r6.getInputStream()     // Catch: java.lang.Throwable -> L32
            goto L33
        L32:
            r6 = r1
        L33:
            if (r6 != 0) goto L36
            return r1
        L36:
            java.util.Scanner r1 = new java.util.Scanner
            r1.<init>(r6)
        L3b:
            boolean r6 = r1.hasNextLine()
            if (r6 == 0) goto L66
            java.lang.String r6 = r1.nextLine()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r2)
            java.util.Iterator r2 = r7.iterator()
        L4f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            boolean r3 = kotlin.text.StringsKt.w1(r6, r3, r4)
            if (r3 == 0) goto L4f
            r0.add(r6)
            goto L3b
        L66:
            r1.close()
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Vl.b(java.lang.String, java.util.Set):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(java.lang.String[] r3, java.lang.String[] r4) {
        /*
            r2 = this;
            r0 = 0
            java.lang.Runtime r1 = r2.b()     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L2c
            java.lang.Process r3 = r1.exec(r3, r4)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2c
            java.io.InputStream r3 = r3.getInputStream()     // Catch: java.lang.Throwable -> L2d
            if (r3 != 0) goto L14
            goto L2c
        L14:
            java.util.Scanner r4 = new java.util.Scanner     // Catch: java.lang.Throwable -> L2e
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r4.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L24
            java.lang.String r0 = r4.nextLine()     // Catch: java.lang.Throwable -> L2f
            goto L26
        L24:
            java.lang.String r0 = ""
        L26:
            r4.close()
            r3.close()
        L2c:
            return r0
        L2d:
            r3 = r0
        L2e:
            r4 = r0
        L2f:
            if (r4 == 0) goto L34
            r4.close()
        L34:
            if (r3 == 0) goto L39
            r3.close()
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Vl.b(java.lang.String[], java.lang.String[]):java.lang.String");
    }
}

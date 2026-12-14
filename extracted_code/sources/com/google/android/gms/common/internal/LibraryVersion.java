package com.google.android.gms.common.internal;

import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* loaded from: classes3.dex */
public class LibraryVersion {

    /* renamed from: b, reason: collision with root package name */
    public static final GmsLogger f29057b = new GmsLogger("LibraryVersion", "");

    /* renamed from: c, reason: collision with root package name */
    public static final LibraryVersion f29058c = new LibraryVersion();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f29059a = new ConcurrentHashMap();

    public static LibraryVersion getInstance() {
        return f29058c;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c1  */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getVersion(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "LibraryVersion"
            com.google.android.gms.common.internal.GmsLogger r1 = com.google.android.gms.common.internal.LibraryVersion.f29057b
            java.lang.String r2 = "/"
            java.lang.String r3 = "Please provide a valid libraryName"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r11, r3)
            java.lang.String r3 = " version is "
            java.lang.String r4 = "Failed to get app version for libraryName: "
            java.util.concurrent.ConcurrentHashMap r5 = r10.f29059a
            boolean r6 = r5.containsKey(r11)
            if (r6 == 0) goto L1e
            java.lang.Object r11 = r5.get(r11)
            java.lang.String r11 = (java.lang.String) r11
            return r11
        L1e:
            java.util.Properties r6 = new java.util.Properties
            r6.<init>()
            r7 = 0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L95 java.lang.Throwable -> L98
            r8.<init>(r2)     // Catch: java.io.IOException -> L95 java.lang.Throwable -> L98
            r8.append(r11)     // Catch: java.io.IOException -> L95 java.lang.Throwable -> L98
            java.lang.String r2 = ".properties"
            r8.append(r2)     // Catch: java.io.IOException -> L95 java.lang.Throwable -> L98
            java.lang.String r2 = r8.toString()     // Catch: java.io.IOException -> L95 java.lang.Throwable -> L98
            java.lang.Class<com.google.android.gms.common.internal.LibraryVersion> r8 = com.google.android.gms.common.internal.LibraryVersion.class
            java.io.InputStream r2 = r8.getResourceAsStream(r2)     // Catch: java.io.IOException -> L95 java.lang.Throwable -> L98
            if (r2 == 0) goto L76
            r6.load(r2)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            java.lang.String r8 = "version"
            java.lang.String r7 = r6.getProperty(r8, r7)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            java.lang.String r6 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r6 = r6 + 12
            java.lang.String r8 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r8 = r8.length()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r6 = r6 + r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r8.append(r11)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r8.append(r3)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r8.append(r7)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            java.lang.String r3 = r8.toString()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r1.v(r0, r3)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            goto Lba
        L6f:
            r11 = move-exception
            goto L93
        L71:
            r3 = move-exception
            r9 = r7
            r7 = r2
            r2 = r9
            goto L9b
        L76:
            java.lang.String r3 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r3 = r3.length()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r3 = r3 + 43
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r6.append(r4)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r6.append(r11)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r1.w(r0, r3)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            goto Lba
        L93:
            r7 = r2
            goto Lcc
        L95:
            r2 = move-exception
            r3 = r2
            goto L9a
        L98:
            r11 = move-exception
            goto Lcc
        L9a:
            r2 = r7
        L9b:
            java.lang.String r6 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L98
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L98
            int r6 = r6 + 43
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L98
            r8.append(r4)     // Catch: java.lang.Throwable -> L98
            r8.append(r11)     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = r8.toString()     // Catch: java.lang.Throwable -> L98
            r1.e(r0, r4, r3)     // Catch: java.lang.Throwable -> L98
            r9 = r7
            r7 = r2
            r2 = r9
        Lba:
            if (r2 == 0) goto Lbf
            com.google.android.gms.common.util.IOUtils.closeQuietly(r2)
        Lbf:
            if (r7 != 0) goto Lc8
            java.lang.String r2 = ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"
            r1.d(r0, r2)
            java.lang.String r7 = "UNKNOWN"
        Lc8:
            r5.put(r11, r7)
            return r7
        Lcc:
            if (r7 == 0) goto Ld1
            com.google.android.gms.common.util.IOUtils.closeQuietly(r7)
        Ld1:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.LibraryVersion.getVersion(java.lang.String):java.lang.String");
    }
}

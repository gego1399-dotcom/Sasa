package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import com.oppwa.mobile.connect.utils.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2703m {

    /* renamed from: a, reason: collision with root package name */
    private static final String f39201a = "com.oppwa.mobile.connect.checkout.dialog.m";

    public static void a(Context context, String str, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(a(a(context), str));
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
            } catch (Exception e11) {
                e = e11;
                fileOutputStream2 = fileOutputStream;
                Logger.error(e.getMessage());
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e12) {
                        Logger.error(e12.getMessage());
                    }
                }
                throw th;
            }
        } catch (IOException e13) {
            Logger.error(e13.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap b(android.content.Context r4, java.lang.String r5) {
        /*
            java.io.File r0 = a(r4)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            long r2 = a(r4, r5)
            boolean r4 = a(r2)
            if (r4 == 0) goto L55
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            java.lang.String r5 = a(r0, r5)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeStream(r4)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r4.close()     // Catch: java.lang.Exception -> L23
            return r1
        L23:
            r4 = move-exception
            goto L3b
        L25:
            r5 = move-exception
            goto L46
        L27:
            r5 = move-exception
            goto L2e
        L29:
            r4 = move-exception
            r5 = r4
            goto L45
        L2c:
            r5 = move-exception
            r4 = r1
        L2e:
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L43
            com.oppwa.mobile.connect.utils.Logger.error(r5)     // Catch: java.lang.Throwable -> L43
            if (r4 == 0) goto L67
            r4.close()     // Catch: java.lang.Exception -> L23
            goto L67
        L3b:
            java.lang.String r4 = r4.getMessage()
            com.oppwa.mobile.connect.utils.Logger.error(r4)
            goto L67
        L43:
            r5 = move-exception
            r1 = r4
        L45:
            r4 = r1
        L46:
            if (r4 == 0) goto L54
            r4.close()     // Catch: java.lang.Exception -> L4c
            goto L54
        L4c:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()
            com.oppwa.mobile.connect.utils.Logger.error(r4)
        L54:
            throw r5
        L55:
            java.io.File r4 = new java.io.File
            java.lang.String r5 = a(r0, r5)
            r4.<init>(r5)
            boolean r5 = r4.exists()
            if (r5 == 0) goto L67
            r4.delete()
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oppwa.mobile.connect.checkout.dialog.C2703m.b(android.content.Context, java.lang.String):android.graphics.Bitmap");
    }

    private static long a(Context context, String str) {
        File file = new File(a(context) + "/" + str + ".png");
        if (file.exists()) {
            return new Date(file.lastModified()).getTime();
        }
        return 0L;
    }

    private static boolean a(long j10) {
        return System.currentTimeMillis() - j10 < 1209600000;
    }

    private static File a(Context context) {
        return context.getFilesDir();
    }

    private static String a(File file, String str) {
        return file.getPath() + "/" + str + ".png";
    }
}

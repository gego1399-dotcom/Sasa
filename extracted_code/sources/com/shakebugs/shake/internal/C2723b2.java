package com.shakebugs.shake.internal;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.b2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2723b2 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2723b2 f40334a = new C2723b2();

    private C2723b2() {
    }

    public static final Bitmap a(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (Exception e10) {
            d4.a("Failed loading image from storage", e10);
            return null;
        }
    }

    public static final String b(File file) {
        Intrinsics.d(file, "file");
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(a(file));
    }

    public static final String a(File file) {
        Intrinsics.d(file, "file");
        return FilesKt.a0(file);
    }

    public static final boolean b(String path) {
        Intrinsics.d(path, "path");
        try {
            return new File(path).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean a(File file, File file2, boolean z5, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z5 = false;
        }
        return a(file, file2, z5);
    }

    public static final boolean a(File src, File dst, boolean z5) {
        Intrinsics.d(src, "src");
        Intrinsics.d(dst, "dst");
        try {
            if (Intrinsics.areEqual(src, dst)) {
                return true;
            }
            if (!dst.exists()) {
                dst.createNewFile();
            }
            FileInputStream fileInputStream = new FileInputStream(src);
            FileOutputStream fileOutputStream = new FileOutputStream(dst);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileInputStream.close();
            fileOutputStream.close();
            if (z5) {
                src.delete();
            }
            return true;
        } catch (Exception e10) {
            d4.a("Failed copying file", e10);
            return false;
        }
    }

    public static final long b(Context context, Uri uri) {
        int columnIndex;
        Intrinsics.d(context, "context");
        Intrinsics.d(uri, "uri");
        long j10 = 0;
        if (Intrinsics.areEqual(RemoteMessageConst.Notification.CONTENT, uri.getScheme())) {
            try {
                Cursor query = context.getContentResolver().query(uri, null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_size")) >= 0) {
                            j10 = query.getLong(columnIndex);
                        }
                    } finally {
                    }
                }
                Unit unit = Unit.INSTANCE;
                P4.y.A(query, null);
                return j10;
            } catch (Exception e10) {
                d4.a("Failed fetching file size", e10);
            }
        }
        return j10;
    }

    public final boolean a(Application app, Uri uri, File outputFile) {
        Intrinsics.d(app, "app");
        Intrinsics.d(uri, "uri");
        Intrinsics.d(outputFile, "outputFile");
        try {
            if (!outputFile.exists()) {
                outputFile.createNewFile();
            }
            InputStream openInputStream = app.getContentResolver().openInputStream(uri);
            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
            byte[] bArr = new byte[1024];
            while (true) {
                Intrinsics.checkNotNull(openInputStream);
                int read = openInputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    openInputStream.close();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Exception e10) {
            d4.a("Failed to copy uri", e10);
            return false;
        }
    }

    public static final boolean a(File file, boolean z5) {
        String[] list;
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!a(new File(file, str), false)) {
                    return false;
                }
            }
        }
        if (z5) {
            return true;
        }
        return file.delete();
    }

    public static final long a() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String a(android.content.Context r8, android.net.Uri r9) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            java.lang.String r0 = r9.getScheme()
            java.lang.String r1 = "content"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto L5d
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Exception -> L54
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r9
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L51
            if (r8 == 0) goto L3c
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L39
            if (r9 == 0) goto L3c
            java.lang.String r9 = "_display_name"
            int r9 = r8.getColumnIndex(r9)     // Catch: java.lang.Throwable -> L39
            if (r9 < 0) goto L3c
            java.lang.String r9 = r8.getString(r9)     // Catch: java.lang.Throwable -> L39
            goto L3d
        L39:
            r0 = move-exception
        L3a:
            r9 = r0
            goto L4b
        L3c:
            r9 = r1
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
            P4.y.A(r8, r1)     // Catch: java.lang.Exception -> L44
            r1 = r9
            goto L5e
        L44:
            r0 = move-exception
            r8 = r0
            r1 = r9
            goto L57
        L48:
            r0 = move-exception
            r1 = r9
            goto L3a
        L4b:
            throw r9     // Catch: java.lang.Throwable -> L4c
        L4c:
            r0 = move-exception
            P4.y.A(r8, r9)     // Catch: java.lang.Exception -> L51
            throw r0     // Catch: java.lang.Exception -> L51
        L51:
            r0 = move-exception
        L52:
            r8 = r0
            goto L57
        L54:
            r0 = move-exception
            r3 = r9
            goto L52
        L57:
            java.lang.String r9 = "Failed fetching file name"
            com.shakebugs.shake.internal.d4.a(r9, r8)
            goto L5e
        L5d:
            r3 = r9
        L5e:
            if (r1 != 0) goto L7d
            java.lang.String r1 = r3.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r8 = 0
            r9 = 6
            r0 = 47
            int r8 = kotlin.text.StringsKt.J1(r1, r0, r8, r9)
            r9 = -1
            if (r8 == r9) goto L7d
            int r8 = r8 + 1
            java.lang.String r1 = r1.substring(r8)
            java.lang.String r8 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.c(r1, r8)
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.C2723b2.a(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static final String a(Application application, Uri uri) {
        Intrinsics.d(application, "application");
        ContentResolver contentResolver = application.getContentResolver();
        Intrinsics.checkNotNull(uri);
        return contentResolver.getType(uri);
    }
}

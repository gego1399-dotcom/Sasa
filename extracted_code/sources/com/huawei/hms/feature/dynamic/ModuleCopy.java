package com.huawei.hms.feature.dynamic;

import A.B;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.FileUtils;
import com.huawei.hms.common.util.Logger;
import j0.f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class ModuleCopy {

    /* renamed from: a, reason: collision with root package name */
    private static final String f33963a = "ModuleCopy";

    /* renamed from: b, reason: collision with root package name */
    private static final int f33964b = 2048;

    /* renamed from: c, reason: collision with root package name */
    private static final int f33965c = 0;

    /* renamed from: d, reason: collision with root package name */
    private static final int f33966d = 1;

    /* renamed from: e, reason: collision with root package name */
    private static final String f33967e = "module_uri_path";

    /* renamed from: f, reason: collision with root package name */
    private static final String f33968f = "loader_uri_path";

    /* renamed from: g, reason: collision with root package name */
    private static final String f33969g = "dynamic_modules";

    /* renamed from: h, reason: collision with root package name */
    private static final String f33970h = ".apk";

    /* renamed from: i, reason: collision with root package name */
    private static final String f33971i = "0";

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33972a;

        public a(String str) {
            this.f33972a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                FileUtils.a(this.f33972a);
            } catch (SecurityException unused) {
                Logger.w(ModuleCopy.f33963a, "Delete file failed: SecurityException.");
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String[] f33973a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f33974b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f33975c;

        public b(String[] strArr, int i10, String str) {
            this.f33973a = strArr;
            this.f33974b = i10;
            this.f33975c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (String str : this.f33973a) {
                if (Integer.parseInt(str) < this.f33974b) {
                    Logger.i(ModuleCopy.f33963a, "Delete low version:" + this.f33974b + " in modulePath.");
                    FileUtils.a(this.f33975c + File.separator + str);
                }
            }
        }
    }

    private static int a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            Logger.i(f33963a, "No version dirs in module path, need mkdir.");
            return 0;
        }
        int i10 = 0;
        for (String str : strArr) {
            i10 = Math.max(Integer.parseInt(str), i10);
        }
        return i10;
    }

    public static void clearLowVersionModule(int i10, String str, String[] strArr, String str2) {
        c.a(1, str2).execute(new b(strArr, i10, str));
    }

    public static void copyModule(Context context, Bundle bundle) {
        if (context == null || bundle == null) {
            Logger.e(f33963a, "The context or module info bundle is null.");
            return;
        }
        boolean a2 = a(bundle);
        a(context, bundle, 0);
        if (a2) {
            bundle.putString(com.huawei.hms.feature.dynamic.b.f34005r, bundle.getString(com.huawei.hms.feature.dynamic.b.n));
        } else {
            a(context, bundle, 1);
        }
    }

    public static String getProtectedPath(Context context) throws IllegalArgumentException, IOException {
        if (context != null) {
            return context.createDeviceProtectedStorageContext().getDataDir().getCanonicalPath();
        }
        throw new IllegalArgumentException("context is null");
    }

    public static boolean isLocalModuleFile(Context context, String str) {
        if (context == null) {
            Logger.w(f33963a, "context is null.");
            return false;
        }
        if (isPathInvalid(str)) {
            return false;
        }
        try {
            return new File(str).getCanonicalPath().startsWith(getProtectedPath(context) + File.separator + f33969g);
        } catch (IOException | IllegalArgumentException unused) {
            return false;
        }
    }

    public static boolean isPathInvalid(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("..")) {
            return false;
        }
        Logger.e(f33963a, "The path is invalid.");
        return true;
    }

    private static String a(Context context, Bundle bundle, int i10, Uri uri) {
        String str;
        String string;
        String valueOf;
        StringBuilder sb2;
        String[] list;
        int a2;
        if (i10 == 0) {
            str = com.huawei.hms.feature.dynamic.b.f33999j;
            string = bundle.getString(com.huawei.hms.feature.dynamic.b.f33999j);
            valueOf = String.valueOf(bundle.getInt(com.huawei.hms.feature.dynamic.b.f34000k));
            sb2 = new StringBuilder();
        } else {
            str = com.huawei.hms.feature.dynamic.b.f34003p;
            string = bundle.getString(com.huawei.hms.feature.dynamic.b.f34003p);
            valueOf = String.valueOf(bundle.getInt(com.huawei.hms.feature.dynamic.b.f34004q));
            sb2 = new StringBuilder();
        }
        sb2.append(bundle.getString(str));
        sb2.append(f33970h);
        String sb3 = sb2.toString();
        try {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(getProtectedPath(context));
            String str2 = File.separator;
            sb4.append(str2);
            sb4.append(f33969g);
            sb4.append(str2);
            sb4.append(string);
            String sb5 = sb4.toString();
            if (new File(sb5).exists() && (a2 = a((list = new File(sb5).list()))) >= Integer.parseInt(valueOf)) {
                clearLowVersionModule(a2, sb5, list, f33963a);
                return sb5 + str2 + a2 + str2 + sb3;
            }
            return a(context, sb5, uri, sb3, valueOf);
        } catch (IOException | IllegalArgumentException e10) {
            Logger.w(f33963a, "request modulePath error: " + e10.getMessage());
            return null;
        }
    }

    private static String a(Context context, String str, Uri uri, String str2, String str3) {
        boolean z5;
        StringBuilder m = f.m(str);
        String str4 = File.separator;
        String q5 = B.q(m, str4, f33971i);
        String i10 = f.i(q5, str4, str2);
        if (!FileUtils.b(q5)) {
            Logger.e(f33963a, "makeDirectory:tmpModuleFileDir return false.");
            return null;
        }
        a(context, uri, i10);
        if (!com.huawei.hms.feature.dynamic.f.d.b(context, i10)) {
            Logger.w(f33963a, "The coped tmp module apk is invalid.");
            a(i10);
            return null;
        }
        String i11 = f.i(str, str4, str3);
        String i12 = f.i(i11, str4, str2);
        if (!FileUtils.b(i11)) {
            Logger.w(f33963a, "makeDirectory:finalModuleFileDir return false.");
            a(i10);
            return null;
        }
        try {
            z5 = new File(i10).renameTo(new File(i12));
        } catch (SecurityException unused) {
            Logger.w(f33963a, "rename SecurityException.");
            z5 = false;
        }
        if (z5) {
            return i12;
        }
        Logger.w(f33963a, "rename the apk file to the final path failed, should return null.");
        a(i10);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v6 */
    private static void a(Context context, Uri uri, String str) {
        InputStream inputStream;
        IOException e10;
        FileNotFoundException e11;
        InputStream inputStream2;
        StringBuilder sb2;
        String message;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                inputStream = context.getContentResolver().openInputStream(uri);
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = context;
            }
            try {
                if (inputStream == null) {
                    Logger.w(f33963a, "Get input stream failed: null.");
                    FileUtils.a(inputStream);
                    FileUtils.a((Closeable) null);
                    return;
                }
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str));
                try {
                    byte[] bArr = new byte[f33964b];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            FileUtils.a(inputStream);
                            FileUtils.a(bufferedOutputStream2);
                            return;
                        }
                        bufferedOutputStream2.write(bArr, 0, read);
                    }
                } catch (FileNotFoundException e12) {
                    bufferedOutputStream = bufferedOutputStream2;
                    e11 = e12;
                    sb2 = new StringBuilder();
                    sb2.append("FileNotFoundException:");
                    message = e11.getMessage();
                    context = inputStream;
                    sb2.append(message);
                    Logger.e(f33963a, sb2.toString());
                    FileUtils.a((Closeable) context);
                    FileUtils.a(bufferedOutputStream);
                } catch (IOException e13) {
                    bufferedOutputStream = bufferedOutputStream2;
                    e10 = e13;
                    sb2 = new StringBuilder();
                    sb2.append("IOException ");
                    message = e10.getMessage();
                    context = inputStream;
                    sb2.append(message);
                    Logger.e(f33963a, sb2.toString());
                    FileUtils.a((Closeable) context);
                    FileUtils.a(bufferedOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                    inputStream2 = inputStream;
                    FileUtils.a(inputStream2);
                    FileUtils.a(bufferedOutputStream);
                    throw th;
                }
            } catch (FileNotFoundException e14) {
                e11 = e14;
            } catch (IOException e15) {
                e10 = e15;
            } catch (Throwable th4) {
                th = th4;
                th = th;
                inputStream2 = inputStream;
                FileUtils.a(inputStream2);
                FileUtils.a(bufferedOutputStream);
                throw th;
            }
        } catch (FileNotFoundException e16) {
            e11 = e16;
            inputStream = null;
        } catch (IOException e17) {
            e10 = e17;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    private static void a(Context context, Bundle bundle, int i10) {
        String string = bundle.getString(i10 == 0 ? f33967e : f33968f);
        Logger.i(f33963a, "path:" + string);
        String a2 = a(context, bundle, i10, Uri.parse(string));
        if (TextUtils.isEmpty(a2)) {
            Logger.w(f33963a, "checkModulePath failed: null.");
        } else if (i10 == 0) {
            bundle.putString(com.huawei.hms.feature.dynamic.b.n, a2);
        } else {
            bundle.putString(com.huawei.hms.feature.dynamic.b.f34005r, a2);
        }
    }

    private static void a(String str) {
        c.a(1, "DeleteFile").execute(new a(str));
    }

    private static boolean a(Bundle bundle) {
        return TextUtils.equals(bundle.getString(com.huawei.hms.feature.dynamic.b.n), bundle.getString(com.huawei.hms.feature.dynamic.b.f34005r));
    }
}

package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.ExtractNativeUtils;
import com.huawei.hms.common.util.FileUtils;
import com.huawei.hms.common.util.Logger;
import j0.f;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes4.dex */
public class AssetLoadManager {

    /* renamed from: a, reason: collision with root package name */
    private static final String f33906a = "AssetLoadManager";

    /* renamed from: b, reason: collision with root package name */
    private static final String f33907b = "dynamic_modules";

    /* renamed from: c, reason: collision with root package name */
    private static final String f33908c = ".apk";

    /* renamed from: d, reason: collision with root package name */
    private static final String f33909d = "com.huawei.hms.feature.dynamic.descriptors.";

    /* renamed from: e, reason: collision with root package name */
    private static final String f33910e = ".AssetModuleDescriptor";

    private static int a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.e(f33906a, "Invalid context or moduleName.");
            return 0;
        }
        try {
            return context.getClassLoader().loadClass(f33909d + str + f33910e).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.w(f33906a, "Cannot get the class of module descriptor for " + str);
            return 0;
        } catch (Exception e10) {
            Logger.w(f33906a, "Get local asset module info failed.", e10);
            return 0;
        }
    }

    private static Bundle b(Context context, String str) {
        try {
            String[] list = context.getAssets().list(f33907b + File.separator + str);
            if (list != null && list.length != 0) {
                String str2 = list[0];
                int a2 = a(context, str);
                String a10 = a(context, str, a2, str2);
                if (!TextUtils.isEmpty(a10) && new File(a10).exists()) {
                    if (ExtractNativeUtils.a(context, a10) && ExtractNativeUtils.a(new File(a10), FileUtils.c(a10)) != 0) {
                        Logger.w(f33906a, "Extract native to current dir failed.");
                        return new Bundle();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString(b.f33999j, str);
                    bundle.putString(b.n, a10);
                    bundle.putInt(b.m, a2);
                    Logger.i(f33906a, "Get dynamic module info from asset success: ModuleName:" + str + ", ModuleVersion:" + a2 + ", ModulePath:" + a10);
                    return bundle;
                }
                Logger.w(f33906a, "Decompress module from assets failed.");
                return new Bundle();
            }
            Logger.w(f33906a, "No module apk in asset path.");
            return new Bundle();
        } catch (Exception e10) {
            Logger.i(f33906a, "getModuleFromAsset failed.", e10);
            return new Bundle();
        }
    }

    public static Bundle getAssetModuleInfo(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.w(f33906a, "The context or moduleName is null.");
            return new Bundle();
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ModuleCopy.getProtectedPath(context));
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(f33907b);
            sb2.append(str2);
            sb2.append(str);
            File file = new File(sb2.toString());
            if (file.exists()) {
                Bundle a2 = a(context, file, str);
                if (a2.getInt(b.m) > 0) {
                    Logger.i(f33906a, "Successfully get module info from decompressed asset path.");
                    return a2;
                }
            }
            Bundle b7 = b(context, str);
            if (b7.getInt(b.m) > 0) {
                Logger.i(f33906a, "Successfully get module info from asset.");
                return b7;
            }
        } catch (Exception e10) {
            Logger.i(f33906a, "getDataModuleInfo failed.", e10);
        }
        return new Bundle();
    }

    private static Bundle a(Context context, File file, String str) {
        String[] list = file.list();
        if (list == null || list.length == 0) {
            Logger.w(f33906a, "No version in module path.");
            return new Bundle();
        }
        int i10 = 0;
        for (String str2 : list) {
            i10 = Math.max(Integer.parseInt(str2), i10);
        }
        if (i10 == 0) {
            Logger.w(f33906a, "Cannot get module version path.");
            return new Bundle();
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            ModuleCopy.clearLowVersionModule(i10, canonicalPath, list, f33906a);
            if (a(context, str) > i10) {
                Logger.i(f33906a, "There is a higher loader version in assets.");
                return new Bundle();
            }
            StringBuilder m = f.m(canonicalPath);
            String str3 = File.separator;
            m.append(str3);
            m.append(i10);
            m.append(str3);
            m.append(str);
            m.append(f33908c);
            String sb2 = m.toString();
            if (!new File(sb2).exists()) {
                Logger.w(f33906a, "Cannot find module apk in asset decompressed path.");
                return new Bundle();
            }
            Bundle bundle = new Bundle();
            bundle.putString(b.f33999j, str);
            bundle.putString(b.n, sb2);
            bundle.putInt(b.m, i10);
            Logger.i(f33906a, "Get module info from decompressed asset path success: ModuleName:" + str + ", ModuleVersion:" + i10 + ", ModulePath:" + sb2);
            return bundle;
        } catch (IOException e10) {
            Logger.w(f33906a, "request modulePath error: " + e10.getMessage());
            return new Bundle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.io.Closeable, java.io.InputStream] */
    private static String a(Context context, String str, int i10, String str2) {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        Closeable closeable;
        Closeable closeable2;
        String str3;
        String str4;
        Closeable closeable3 = null;
        try {
            try {
                AssetManager assets = context.getAssets();
                StringBuilder sb2 = new StringBuilder(f33907b);
                str3 = File.separator;
                sb2.append(str3);
                sb2.append(str);
                sb2.append(str3);
                sb2.append((String) str2);
                str2 = assets.open(sb2.toString());
            } catch (Throwable th2) {
                th = th2;
                closeable3 = i10;
            }
            try {
                bufferedInputStream = new BufferedInputStream(str2);
                try {
                    str4 = ModuleCopy.getProtectedPath(context) + str3 + f33907b + str3 + str + str3 + ((int) i10);
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream = null;
                    closeable = str2;
                } catch (Throwable th3) {
                    th = th3;
                    FileUtils.a(bufferedInputStream);
                    FileUtils.a(closeable3);
                    FileUtils.a((Closeable) str2);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                fileOutputStream = null;
                bufferedInputStream = null;
                closeable = str2;
                Logger.w(f33906a, "Cannot find module:" + str + " in assets.", e);
                FileUtils.a(bufferedInputStream);
                FileUtils.a(fileOutputStream);
                closeable2 = closeable;
                FileUtils.a(closeable2);
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
                FileUtils.a(bufferedInputStream);
                FileUtils.a(closeable3);
                FileUtils.a((Closeable) str2);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            str2 = 0;
        } catch (Throwable th5) {
            th = th5;
            str2 = 0;
        }
        if (new File(str4).exists() || new File(str4).mkdirs()) {
            String str5 = str4 + str3 + str + f33908c;
            fileOutputStream = new FileOutputStream(str5);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 4096);
                    if (read == -1) {
                        Logger.i(f33906a, "Decompress module:" + str + " from assets success.");
                        FileUtils.a(bufferedInputStream);
                        FileUtils.a(fileOutputStream);
                        FileUtils.a((Closeable) str2);
                        return str5;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } catch (Exception e13) {
                e = e13;
                closeable = str2;
                Logger.w(f33906a, "Cannot find module:" + str + " in assets.", e);
                FileUtils.a(bufferedInputStream);
                FileUtils.a(fileOutputStream);
                closeable2 = closeable;
                FileUtils.a(closeable2);
                return null;
            }
        } else {
            Logger.w(f33906a, "mkdirs local loaderPath failed.");
            FileUtils.a(bufferedInputStream);
            FileUtils.a((Closeable) null);
            closeable2 = str2;
            FileUtils.a(closeable2);
            return null;
        }
    }
}

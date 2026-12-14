package com.huawei.hms.common.util;

import android.text.TextUtils;
import j0.f;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* loaded from: classes4.dex */
public class FileUtils {

    /* renamed from: a, reason: collision with root package name */
    private static final String f33884a = "FileUtils";

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
            Logger.e(f33884a, "An exception occurred while closing the closeable.");
        }
    }

    public static boolean b(String str) {
        String concat;
        if (TextUtils.isEmpty(str)) {
            concat = "The Path is null.";
        } else {
            try {
                File file = new File(str);
                if (file.exists()) {
                    return true;
                }
                return file.mkdirs();
            } catch (SecurityException e10) {
                concat = "MakeDirectory exception: ".concat(e10.getClass().getSimpleName());
            }
        }
        Logger.e(f33884a, concat);
        return false;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.w(f33884a, "the pathname is empty.");
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf <= 0 ? str : str.substring(0, lastIndexOf);
    }

    public static boolean a(File file) {
        String str;
        if (file == null) {
            str = "targetFile is null.";
        } else {
            try {
                return file.setReadOnly();
            } catch (SecurityException e10) {
                str = "SecurityException occur, message: " + e10.getMessage();
            }
        }
        Logger.e(f33884a, str);
        return false;
    }

    public static boolean a(String str) {
        boolean z5;
        if (TextUtils.isEmpty(str)) {
            Logger.w(f33884a, "No need to delete anything.");
            return true;
        }
        File file = new File(str);
        if (!file.isDirectory() || file.list() == null) {
            z5 = true;
        } else {
            z5 = true;
            for (String str2 : file.list()) {
                if (z5) {
                    StringBuilder m = f.m(str);
                    m.append(File.separator);
                    m.append(str2);
                    if (a(m.toString())) {
                        z5 = true;
                    }
                }
                z5 = false;
            }
        }
        return z5 && file.delete();
    }
}

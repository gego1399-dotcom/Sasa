package com.huawei.hms.common.util;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes4.dex */
public class ExtractNativeUtils {

    /* renamed from: a, reason: collision with root package name */
    private static final String f33875a = "ExtractNativeUtils";

    /* renamed from: b, reason: collision with root package name */
    public static final int f33876b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final int f33877c = -1;

    /* renamed from: d, reason: collision with root package name */
    private static final int f33878d = 50;

    /* renamed from: e, reason: collision with root package name */
    private static final int f33879e = 52428800;

    /* renamed from: f, reason: collision with root package name */
    private static final Pattern f33880f = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f33881a;

        /* renamed from: b, reason: collision with root package name */
        private ZipEntry f33882b;

        /* renamed from: c, reason: collision with root package name */
        private String f33883c;

        private b(ZipEntry zipEntry, String str, String str2) {
            this.f33882b = zipEntry;
            this.f33881a = str;
            this.f33883c = str2;
        }
    }

    public static int a(File file, String str) {
        Logger.i(f33875a, "begin extractNativeLibrary");
        if (ModuleCopy.isPathInvalid(str)) {
            return -1;
        }
        int i10 = 0;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                try {
                    try {
                        Enumeration<? extends ZipEntry> entries = zipFile2.entries();
                        HashMap hashMap = new HashMap();
                        int a2 = a(entries, (HashMap<String, HashSet<b>>) hashMap, 0);
                        if (a2 == -1) {
                            Logger.e(f33875a, "Unsafe zip name!");
                        } else {
                            if (a2 <= f33878d) {
                                Iterator it = hashMap.keySet().iterator();
                                int i11 = 0;
                                while (it.hasNext()) {
                                    try {
                                        Set<b> set = (Set) hashMap.get((String) it.next());
                                        if (set == null) {
                                            Logger.e(f33875a, "Get nativeZipEntries failed.");
                                        } else {
                                            for (b bVar : set) {
                                                if (!TextUtils.isEmpty(bVar.f33881a)) {
                                                    String str2 = str + File.separator + bVar.f33883c;
                                                    FileUtils.b(str2);
                                                    new File(str2).setExecutable(true, false);
                                                    i11 = a(zipFile2, bVar, str2);
                                                    if (i11 != 0) {
                                                        try {
                                                            zipFile2.close();
                                                            return i11;
                                                        } catch (IOException e10) {
                                                            Logger.e(f33875a, "IOException:", e10);
                                                            return i11;
                                                        }
                                                    }
                                                    new File(str2, bVar.f33881a).setReadOnly();
                                                }
                                            }
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        i10 = i11;
                                        zipFile = zipFile2;
                                        Logger.e(f33875a, "catch IOException ", e);
                                        if (zipFile == null) {
                                            return i10;
                                        }
                                        try {
                                            zipFile.close();
                                            return i10;
                                        } catch (IOException e12) {
                                            e = e12;
                                            i11 = i10;
                                            Logger.e(f33875a, "IOException:", e);
                                            return i11;
                                        }
                                    }
                                }
                                try {
                                    zipFile2.close();
                                    return i11;
                                } catch (IOException e13) {
                                    e = e13;
                                    Logger.e(f33875a, "IOException:", e);
                                    return i11;
                                }
                            }
                            Logger.e(f33875a, "the total number is larger than the max");
                        }
                        try {
                            zipFile2.close();
                            return -1;
                        } catch (IOException e14) {
                            Logger.e(f33875a, "IOException:", e14);
                            return -1;
                        }
                    } catch (IOException e15) {
                        e = e15;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e16) {
                            Logger.e(f33875a, "IOException:", e16);
                        }
                    }
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static int a(Enumeration enumeration, HashMap<String, HashSet<b>> hashMap, int i10) {
        while (enumeration.hasMoreElements()) {
            Object nextElement = enumeration.nextElement();
            if (nextElement != null && (nextElement instanceof ZipEntry)) {
                ZipEntry zipEntry = (ZipEntry) nextElement;
                String name = zipEntry.getName();
                if (name.contains("../")) {
                    Logger.e(f33875a, "Unsafe zip name!");
                    return -1;
                }
                Matcher matcher = f33880f.matcher(name);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    String group2 = matcher.group(2);
                    HashSet<b> hashSet = hashMap.get(group);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        hashMap.put(group, hashSet);
                    }
                    hashSet.add(new b(zipEntry, group2, group));
                    i10++;
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        com.huawei.hms.common.util.Logger.e(com.huawei.hms.common.util.ExtractNativeUtils.f33875a, "so file too big , " + r10.f33883c + " , " + r10.f33881a);
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00a4 -> B:15:0x00a7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int a(java.util.zip.ZipFile r9, com.huawei.hms.common.util.ExtractNativeUtils.b r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.common.util.ExtractNativeUtils.a(java.util.zip.ZipFile, com.huawei.hms.common.util.ExtractNativeUtils$b, java.lang.String):int");
    }

    public static boolean a(Context context, String str) {
        try {
            if ((context.getPackageManager().getPackageArchiveInfo(str, 128).applicationInfo.flags & 268435456) == 268435456) {
                Logger.i(f33875a, "The extract-native-flag has set, need to extract.");
                return true;
            }
            Logger.i(f33875a, "The extract-native-flag has not set, No need to extract.");
            return false;
        } catch (Exception unused) {
            Logger.w(f33875a, "Get package name failed: name not found.");
            return true;
        }
    }
}

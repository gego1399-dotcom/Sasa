package org.chromium.net.httpflags;

import Yl.a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Trace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.chromium.net.httpflags.ResolvedFlags;
import org.chromium.net.impl.CronetManifest;

/* loaded from: classes.dex */
public final class HttpFlagsLoader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final String FLAGS_FILE_DIR_NAME = "app_httpflags";
    static final String FLAGS_FILE_NAME = "flags.binarypb";
    static final String FLAGS_FILE_PROVIDER_INTENT_ACTION = "android.net.http.FLAGS_FILE_PROVIDER";
    public static final String LOG_FLAG_NAME = "Cronet_log_me";
    public static final String TAG = "HttpFlagsLoader";
    private static ResolvedFlags sHttpFlags;
    private static final Object sLock = new Object();
    private static String sVersion;

    private HttpFlagsLoader() {
    }

    public static void flushHttpFlags() {
        sHttpFlags = null;
        sVersion = null;
    }

    private static File getFlagsFileFromProvider(ApplicationInfo applicationInfo) {
        return new File(new File(new File(applicationInfo.deviceProtectedDataDir), FLAGS_FILE_DIR_NAME), FLAGS_FILE_NAME);
    }

    public static ResolvedFlags getHttpFlags(Context context, String str, boolean z5, boolean z6) {
        synchronized (sLock) {
            try {
                String str2 = sVersion;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("getHttpFlags() called multiple times with different versions");
                }
                ResolvedFlags resolvedFlags = sHttpFlags;
                if (resolvedFlags != null) {
                    return resolvedFlags;
                }
                sVersion = str;
                a.b("HttpFlagsLoader#getHttpFlags loading flags");
                try {
                    Flags load = !CronetManifest.shouldReadHttpFlags(context) ? null : load(context);
                    if (load == null) {
                        load = (Flags) Flags.newBuilder().m22build();
                    }
                    ResolvedFlags resolve = ResolvedFlags.resolve(load, context.getPackageName(), str, z6);
                    sHttpFlags = resolve;
                    ResolvedFlags.Value value = resolve.flags().get(LOG_FLAG_NAME);
                    if (value != null) {
                        value.getStringValue();
                    }
                    ResolvedFlags resolvedFlags2 = sHttpFlags;
                    Trace.endSection();
                    return resolvedFlags2;
                } finally {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private static ApplicationInfo getProviderApplicationInfo(Context context) {
        a.b("HttpFlagsLoader#getProviderApplicationInfo");
        try {
            ResolveInfo resolveService = context.getPackageManager().resolveService(new Intent(FLAGS_FILE_PROVIDER_INTENT_ACTION), 1048576);
            if (resolveService == null) {
                Trace.endSection();
                return null;
            }
            ApplicationInfo applicationInfo = resolveService.serviceInfo.applicationInfo;
            Trace.endSection();
            return applicationInfo;
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static Flags load(Context context) {
        try {
            ApplicationInfo providerApplicationInfo = getProviderApplicationInfo(context);
            if (providerApplicationInfo == null) {
                return null;
            }
            new StringBuilder("Found application exporting HTTP flags: ").append(providerApplicationInfo.packageName);
            File flagsFileFromProvider = getFlagsFileFromProvider(providerApplicationInfo);
            new StringBuilder("HTTP flags file path: ").append(flagsFileFromProvider.getAbsolutePath());
            Flags loadFlagsFile = loadFlagsFile(flagsFileFromProvider);
            if (loadFlagsFile == null) {
                return null;
            }
            new StringBuilder("Successfully loaded HTTP flags: ").append(loadFlagsFile);
            return loadFlagsFile;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    private static Flags loadFlagsFile(File file) {
        a.b("HttpFlagsLoader#loadFlagsFile");
        try {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        Flags parseDelimitedFrom = Flags.parseDelimitedFrom(fileInputStream);
                        fileInputStream.close();
                        Trace.endSection();
                        return parseDelimitedFrom;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (FileNotFoundException unused) {
                file.getPath();
                Trace.endSection();
                return null;
            }
        } catch (IOException e10) {
            throw new RuntimeException("Unable to read HTTP flags file", e10);
        }
    }
}

package com.braze.support;

import B5.J;
import B5.Q;
import P4.y;
import Rh.C;
import al.v;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.TrafficStats;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.braze.Braze;
import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.io.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000e\u001aO\u0010\u0018\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0016j\u0002`\u00170\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0010*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010\u001e\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljava/io/File;", "fileOrDirectory", "", "deleteFileOrDirectory", "(Ljava/io/File;)V", "Landroid/content/Context;", "context", "file", "deleteSharedPreferencesFile", "(Landroid/content/Context;Ljava/io/File;)V", "deleteDataStoreFile", "Landroid/net/Uri;", "", "isRemoteUri", "(Landroid/net/Uri;)Z", "isLocalUri", "", "downloadDirectoryAbsolutePath", "remoteFileUrl", "outputFilename", "extension", "Lkotlin/Pair;", "", "Lcom/braze/communication/HttpHeaders;", "downloadFileToPath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "Landroid/content/res/AssetManager;", "assetPath", "getAssetFileStringContents", "(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "", "REMOTE_SCHEMES", "Ljava/util/List;", "android-sdk-base_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class BrazeFileUtils {
    private static final String TAG = BrazeLogger.INSTANCE.getBrazeLogTag("BrazeFileUtils");
    public static final List<String> REMOTE_SCHEMES = CollectionsKt.listOf("http", Constants.SCHEME, "ftp", "ftps", "about", "javascript");

    public static final void deleteDataStoreFile(File file) {
        Intrinsics.d(file, "file");
        if (!file.exists()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new J(file, 6), 12, (Object) null);
        } else if (file.delete()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J(file, 7), 14, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new J(file, 8), 12, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteDataStoreFile$lambda$3(File file) {
        return C.p("Cannot delete DataStore file that does not exist. Path: ", file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteDataStoreFile$lambda$4(File file) {
        return C.p("Successfully deleted DataStore file: ", file.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteDataStoreFile$lambda$5(File file) {
        return C.p("Failed to delete DataStore file: ", file.getAbsolutePath());
    }

    public static final void deleteFileOrDirectory(File fileOrDirectory) {
        boolean z5;
        Intrinsics.d(fileOrDirectory, "fileOrDirectory");
        kotlin.io.j jVar = kotlin.io.j.f50878a;
        h hVar = new h(new v(fileOrDirectory));
        loop0: while (true) {
            z5 = true;
            while (hVar.hasNext()) {
                File file = (File) hVar.next();
                if (file.delete() || !file.exists()) {
                    if (z5) {
                        break;
                    }
                }
                z5 = false;
            }
        }
        if (z5) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new J(fileOrDirectory, 3), 12, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteFileOrDirectory$lambda$0(File file) {
        return C.p("Could not recursively delete ", file.getName());
    }

    public static final void deleteSharedPreferencesFile(Context context, File file) {
        Intrinsics.d(context, "context");
        Intrinsics.d(file, "file");
        if (!file.exists()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new J(file, 4), 12, (Object) null);
            return;
        }
        String name = file.getName();
        Intrinsics.checkNotNull(name);
        if (kotlin.text.p.d1(name, ".xml", false)) {
            context.deleteSharedPreferences(StringsKt.O1(name, ".xml"));
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new J(file, 5), 12, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteSharedPreferencesFile$lambda$1(File file) {
        return C.p("Cannot delete SharedPreferences that does not exist. Path: ", file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteSharedPreferencesFile$lambda$2(File file) {
        return C.p("SharedPreferences file is expected to end in .xml. Path: ", file.getAbsolutePath());
    }

    public static final Pair<File, Map<String, String>> downloadFileToPath(String downloadDirectoryAbsolutePath, String remoteFileUrl, String outputFilename, String str) {
        Intrinsics.d(downloadDirectoryAbsolutePath, "downloadDirectoryAbsolutePath");
        Intrinsics.d(remoteFileUrl, "remoteFileUrl");
        Intrinsics.d(outputFilename, "outputFilename");
        TrafficStats.setThreadStatsTag(1337);
        if (Braze.INSTANCE.getOutboundNetworkRequestsOffline()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new b6.m(remoteFileUrl, 15), 12, (Object) null);
            throw new Exception("SDK is offline. File not downloaded for url: ".concat(remoteFileUrl));
        }
        if (StringsKt.G1(downloadDirectoryAbsolutePath)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new b6.n(21), 12, (Object) null);
            throw new Exception("Download directory is blank. File not downloaded.");
        }
        if (StringsKt.G1(remoteFileUrl)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new b6.n(24), 12, (Object) null);
            throw new Exception("Zip file url is blank. File not downloaded.");
        }
        if (StringsKt.G1(outputFilename)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new b6.n(23), 12, (Object) null);
            throw new Exception("Output filename is blank. File not downloaded.");
        }
        try {
            try {
                new File(downloadDirectoryAbsolutePath).mkdirs();
                if (str != null && !StringsKt.G1(str)) {
                    outputFilename = outputFilename.concat(str);
                }
                File file = new File(downloadDirectoryAbsolutePath, outputFilename);
                HttpURLConnection a2 = com.braze.communication.g.f24355a.a(new URL(remoteFileUrl));
                int responseCode = a2.getResponseCode();
                if (responseCode != 200) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Q(responseCode, remoteFileUrl), 14, (Object) null);
                    throw new Exception("HTTP response code was " + responseCode + ". File with url " + remoteFileUrl + " could not be downloaded.");
                }
                DataInputStream dataInputStream = new DataInputStream(a2.getInputStream());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        A2.k.j(dataInputStream, fileOutputStream);
                        fileOutputStream.close();
                        dataInputStream.close();
                        Map<String, List<String>> headerFields = a2.getHeaderFields();
                        Intrinsics.c(headerFields, "getHeaderFields(...)");
                        LinkedHashMap a10 = p.a(headerFields);
                        a2.disconnect();
                        return new Pair<>(file, a10);
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        y.A(dataInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.m(remoteFileUrl, 16), 8, (Object) null);
                throw new Exception("Exception during download of file from url : ".concat(remoteFileUrl));
            }
        } finally {
        }
    }

    public static /* synthetic */ Pair downloadFileToPath$default(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        return downloadFileToPath(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$10() {
        return "Output filename null or blank. File not downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$11(int i10, String str) {
        return "HTTP response code was " + i10 + ". File with url " + str + " could not be downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$14(String str) {
        return C.p("Exception during download of file from url : ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$7(String str) {
        return C.p("SDK is offline. File not downloaded for url: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$8() {
        return "Download directory null or blank. File not downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$9() {
        return "Zip file url null or blank. File not downloaded.";
    }

    public static final String getAssetFileStringContents(AssetManager assetManager, String assetPath) {
        Intrinsics.d(assetManager, "<this>");
        Intrinsics.d(assetPath, "assetPath");
        InputStream open = assetManager.open(assetPath);
        Intrinsics.c(open, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, kotlin.text.a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        try {
            String O6 = Vb.c.O(bufferedReader);
            bufferedReader.close();
            return O6;
        } finally {
        }
    }

    public static final boolean isLocalUri(Uri uri) {
        Intrinsics.d(uri, "<this>");
        String scheme = uri.getScheme();
        return scheme == null || StringsKt.G1(scheme) || Intrinsics.areEqual(scheme, "file");
    }

    public static final boolean isRemoteUri(Uri uri) {
        Intrinsics.d(uri, "<this>");
        String scheme = uri.getScheme();
        if (scheme != null && !StringsKt.G1(scheme)) {
            return REMOTE_SCHEMES.contains(scheme);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new b6.n(22), 12, (Object) null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isRemoteUri$lambda$6() {
        return "Null or blank Uri scheme.";
    }
}

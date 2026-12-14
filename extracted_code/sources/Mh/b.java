package Mh;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f10310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f10311b;

    public b(d dVar, Context context) {
        this.f10311b = dVar;
        this.f10310a = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        d dVar = this.f10311b;
        Context context = this.f10310a;
        Yl.a.c("FlutterLoader initTask");
        int i10 = 0;
        try {
            try {
                FlutterJNI flutterJNI = dVar.f10318e;
                flutterJNI.loadLibrary(context);
                flutterJNI.updateRefreshRate();
                dVar.f10319f.execute(new A2.a(4, this));
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    filesDir = new File(context.getDataDir().getPath(), "files");
                }
                String path = filesDir.getPath();
                File codeCacheDir = context.getCodeCacheDir();
                if (codeCacheDir == null) {
                    codeCacheDir = context.getCacheDir();
                }
                if (codeCacheDir == null) {
                    codeCacheDir = new File(context.getDataDir().getPath(), "cache");
                }
                String path2 = codeCacheDir.getPath();
                File dir = context.getDir("flutter", 0);
                if (dir == null) {
                    dir = new File(context.getDataDir().getPath(), "app_flutter");
                }
                dir.getPath();
                c cVar = new c(path, path2);
                Trace.endSection();
                return cVar;
            } catch (UnsatisfiedLinkError e10) {
                if (!e10.toString().contains("couldn't find \"libflutter.so\"") && !e10.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                    throw e10;
                }
                String property = System.getProperty("os.arch");
                File file = new File((String) dVar.f10317d.f9295e);
                String[] list = file.list();
                ArrayList arrayList = new ArrayList();
                String[] strArr = Build.SUPPORTED_ABIS;
                int length = strArr.length;
                int i11 = 0;
                while (i11 < length) {
                    String str = strArr[i11];
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("!");
                    String str2 = File.separator;
                    sb2.append(str2);
                    sb2.append("lib");
                    sb2.append(str2);
                    sb2.append(str);
                    String sb3 = sb2.toString();
                    String[] strArr2 = context.getApplicationInfo().splitSourceDirs;
                    ArrayList arrayList2 = new ArrayList();
                    if (strArr2 != null) {
                        int length2 = strArr2.length;
                        for (int i12 = i10; i12 < length2; i12++) {
                            arrayList2.add(strArr2[i12] + sb3);
                        }
                        arrayList.addAll(arrayList2);
                    }
                    String str3 = context.getApplicationInfo().sourceDir;
                    if (str3 != null && !str3.isEmpty()) {
                        arrayList.add(str3 + sb3);
                    }
                    i11++;
                    i10 = 0;
                }
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                sb4.append(property);
                sb4.append(", and the native libraries directory (with path ");
                sb4.append(file.getAbsolutePath());
                sb4.append(") ");
                sb4.append(file.exists() ? "contains the following files: " + Arrays.toString(list) : "does not exist");
                sb4.append(arrayList.isEmpty() ? "" : ", and the split and source libraries directory (with path(s) " + arrayList + ")");
                sb4.append(".");
                throw new UnsupportedOperationException(sb4.toString(), e10);
            }
        } finally {
        }
    }
}

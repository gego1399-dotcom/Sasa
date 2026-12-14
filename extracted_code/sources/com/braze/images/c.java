package com.braze.images;

import B5.J;
import Rh.C;
import android.content.Context;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {
    public final void a(Context context) {
        Intrinsics.d(context, "context");
        try {
            File file = new File(context.getCacheDir(), "appboy.imageloader.lru.cache");
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new J(file, 2), 6, (Object) null);
            BrazeFileUtils.deleteFileOrDirectory(file);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new J5.c(9), 4, (Object) null);
        }
    }

    public static final String a(File file) {
        return C.p("Deleting lru image cache directory at: ", file.getAbsolutePath());
    }

    public static final String a() {
        return "Failed to delete stored data in image loader";
    }

    public static File a(Context context, String uniqueName) {
        Intrinsics.d(context, "context");
        Intrinsics.d(uniqueName, "uniqueName");
        return new File(j0.f.i(context.getCacheDir().getPath(), File.separator, uniqueName));
    }
}

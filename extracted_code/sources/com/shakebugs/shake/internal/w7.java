package com.shakebugs.shake.internal;

import android.content.Context;
import android.net.Uri;
import com.shakebugs.shake.internal.utils.FileProvider;
import java.io.File;

/* loaded from: classes4.dex */
public abstract class w7 extends FileProvider {
    public static Uri a(Context context, File file) {
        return FileProvider.a(context, context.getPackageName() + ".com.shakebugs.shake", file);
    }
}

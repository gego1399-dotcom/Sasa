package com.shakebugs.shake.internal;

import android.content.Context;
import java.io.File;

/* loaded from: classes4.dex */
public abstract class a4 {
    public static File a(Context context) {
        return new File(b(context), "logs.txt");
    }

    public static File b(Context context) {
        File file = new File(context.getFilesDir(), "logs");
        file.mkdir();
        return file;
    }
}

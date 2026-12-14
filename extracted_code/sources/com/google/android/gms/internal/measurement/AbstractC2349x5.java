package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import y.C5263f;

/* renamed from: com.google.android.gms.internal.measurement.x5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2349x5 {

    /* renamed from: a, reason: collision with root package name */
    public static final C5263f f30496a = new C5263f(0);

    public static synchronized Uri a() {
        synchronized (AbstractC2349x5.class) {
            C5263f c5263f = f30496a;
            Uri uri = (Uri) c5263f.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            c5263f.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }

    public static String b(Context context, String str) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
        }
        String packageName = context.getPackageName();
        return Rh.C.u(new StringBuilder(str.length() + 1 + String.valueOf(packageName).length()), str, "#", packageName);
    }
}

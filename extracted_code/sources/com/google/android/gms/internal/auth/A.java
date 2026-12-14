package com.google.android.gms.internal.auth;

import android.net.Uri;
import y.C5263f;

/* loaded from: classes3.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public static final C5263f f29333a = new C5263f(0);

    public static synchronized Uri a() {
        synchronized (A.class) {
            C5263f c5263f = f29333a;
            Uri uri = (Uri) c5263f.get("com.google.android.gms.auth_account");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
            c5263f.put("com.google.android.gms.auth_account", parse);
            return parse;
        }
    }
}

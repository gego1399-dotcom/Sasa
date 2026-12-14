package com.shakebugs.shake.internal;

import android.content.Context;
import java.io.File;

/* loaded from: classes4.dex */
public abstract class k3 {
    public static File a(Context context) {
        File file = new File(context.getFilesDir(), "crashes");
        file.mkdir();
        return file;
    }

    public static File a(Context context, String str) {
        return new File(a(context), a(str));
    }

    private static String a(String str) {
        StringBuilder m = j0.f.m(j0.f.h(Rh.C.p("Android-", str), "-"));
        m.append(AbstractC2792t0.a().substring(0, 3));
        StringBuilder m6 = j0.f.m(j0.f.h(m.toString(), "-"));
        m6.append(C2762l1.a());
        return j0.f.h(j0.f.h(j0.f.h(m6.toString(), "-SDK-"), "17.0.2"), ".zip");
    }
}

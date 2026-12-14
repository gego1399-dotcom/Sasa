package com.shakebugs.shake.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g7 {

    /* renamed from: a, reason: collision with root package name */
    private final C2767m2 f40548a;

    /* renamed from: b, reason: collision with root package name */
    private final k7 f40549b;

    public g7(C2767m2 filesProvider, k7 screenshotObfuscator) {
        Intrinsics.d(filesProvider, "filesProvider");
        Intrinsics.d(screenshotObfuscator, "screenshotObfuscator");
        this.f40548a = filesProvider;
        this.f40549b = screenshotObfuscator;
    }

    public final String a(Activity activity) {
        String str = "";
        try {
            str = this.f40548a.f();
            Bitmap b7 = m7.b(activity);
            this.f40549b.a(b7);
            AbstractC2798v.a(b7, new File(str), 80);
            return str;
        } catch (Exception e10) {
            d4.b("Taking screenshot failed.", e10);
            return str;
        }
    }
}

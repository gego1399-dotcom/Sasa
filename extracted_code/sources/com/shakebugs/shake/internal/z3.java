package com.shakebugs.shake.internal;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z3 {

    /* renamed from: a, reason: collision with root package name */
    public static final z3 f41482a = new z3();

    private z3() {
    }

    public static final String a(Locale locale) {
        Intrinsics.d(locale, "locale");
        String languageTag = locale.toLanguageTag();
        Intrinsics.c(languageTag, "locale.toLanguageTag()");
        return languageTag;
    }
}

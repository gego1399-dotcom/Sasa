package com.shakebugs.shake.internal;

import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public final class ra {

    /* renamed from: a, reason: collision with root package name */
    public static final ra f41079a = new ra();

    private ra() {
    }

    public static final boolean a(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        return Pattern.compile("^[\\w.+-]+@([\\w\\-]+\\.)+[A-Z]+$", 2).matcher(charSequence).matches();
    }
}

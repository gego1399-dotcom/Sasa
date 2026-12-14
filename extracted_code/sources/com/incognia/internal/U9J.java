package com.incognia.internal;

import java.nio.charset.Charset;
import kotlin.text.StringsKt;
import kotlin.text.a;

/* loaded from: classes.dex */
public abstract class U9J {
    public static String b(String str) {
        Charset charset = a.f50919a;
        byte[] bytes = str.getBytes(charset);
        t9 t9Var = new t9();
        t9Var.b(bytes);
        return StringsKt.g2(new String(cT.W(2, t9Var.b()), charset)).toString();
    }
}

package com.incognia.internal;

import A.B;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class pCE extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final pCE f37848b = new pCE();

    public pCE() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name = ((File) obj).getName();
        if (!kotlin.text.p.m1(name, (String) wGk.xah.getValue(), false)) {
            return null;
        }
        Lazy lazy = wGk.Wh6;
        if (!kotlin.text.p.d1(name, (String) lazy.getValue(), false)) {
            return null;
        }
        String O12 = StringsKt.O1(name, (String) lazy.getValue());
        if (new File(B.q(new StringBuilder(), (String) wGk.fnt.getValue(), O12)).exists()) {
            return O12;
        }
        return null;
    }
}

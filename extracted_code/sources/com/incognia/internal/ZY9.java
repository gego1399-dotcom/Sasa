package com.incognia.internal;

import A.B;
import kotlin.text.a;

/* loaded from: classes4.dex */
public abstract class ZY9 {
    public static final String b(String str) {
        if (kotlin.text.p.m1(str, "\"", false) && kotlin.text.p.d1(str, "\"", false)) {
            return B.i(1, 1, str);
        }
        try {
            return new String(np.b(str), a.f50919a);
        } catch (Exception unused) {
            return null;
        }
    }
}

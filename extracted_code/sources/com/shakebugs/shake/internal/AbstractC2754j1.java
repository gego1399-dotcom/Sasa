package com.shakebugs.shake.internal;

import Vl.C1019j;
import java.io.EOFException;

/* renamed from: com.shakebugs.shake.internal.j1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2754j1 {
    public static boolean a(String str) {
        byte[] bytes = str.getBytes();
        C1019j c1019j = new C1019j();
        c1019j.m3write(bytes);
        return a(c1019j);
    }

    public static boolean a(C1019j c1019j) {
        C1019j c1019j2;
        int i10;
        try {
            c1019j2 = new C1019j();
            long j10 = c1019j.f17162b;
            c1019j.d(c1019j2, 0L, j10 < 64 ? j10 : 64L);
        } catch (EOFException unused) {
        }
        for (i10 = 0; i10 < 16; i10++) {
            if (c1019j2.n1()) {
                return true;
            }
            int o3 = c1019j2.o();
            if (Character.isISOControl(o3) && !Character.isWhitespace(o3)) {
                return false;
            }
        }
        return true;
    }

    public static long a(Object obj) {
        return new com.google.gson.i().h(obj).getBytes().length;
    }
}

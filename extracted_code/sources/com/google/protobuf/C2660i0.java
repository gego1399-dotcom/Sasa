package com.google.protobuf;

import java.util.Map;

/* renamed from: com.google.protobuf.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2660i0 {
    public static int a(int i10, Object obj, Object obj2) {
        C2658h0 c2658h0 = (C2658h0) obj;
        C2656g0 c2656g0 = (C2656g0) obj2;
        int i11 = 0;
        if (c2658h0.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : c2658h0.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            c2656g0.getClass();
            i11 += AbstractC2680t.r0(C2656g0.a(c2656g0.f33456a, key, value)) + AbstractC2680t.D0(i10);
        }
        return i11;
    }

    public static C2658h0 b(Object obj, Object obj2) {
        C2658h0 c2658h0 = (C2658h0) obj;
        C2658h0 c2658h02 = (C2658h0) obj2;
        if (!c2658h02.isEmpty()) {
            if (!c2658h0.f33459a) {
                c2658h0 = c2658h0.c();
            }
            c2658h0.b();
            if (!c2658h02.isEmpty()) {
                c2658h0.putAll(c2658h02);
            }
        }
        return c2658h0;
    }
}

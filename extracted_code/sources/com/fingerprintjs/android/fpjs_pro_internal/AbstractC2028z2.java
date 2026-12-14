package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1998s0;
import java.util.List;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.z2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2028z2 {

    /* renamed from: a, reason: collision with root package name */
    public static int f28559a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f28560b = 1;

    public static final int a(List list) {
        int i10 = f28559a;
        f28560b = ((i10 & 23) + (i10 | 23)) % 128;
        int i11 = 0;
        if (list.contains(AbstractC1998s0.b.f28416a)) {
            int i12 = f28560b;
            int i13 = ((i12 & 67) + (i12 | 67)) % 128;
            f28559a = i13;
            int i14 = i13 + 41;
            f28560b = i14 % 128;
            if (i14 % 2 == 0) {
                throw null;
            }
        } else {
            int i15 = f28560b + 59;
            f28559a = i15 % 128;
            if (i15 % 2 != 0) {
                int i16 = 28 / 0;
            }
            i11 = 1;
        }
        int i17 = f28560b;
        f28559a = ((i17 & 23) + (i17 | 23)) % 128;
        return i11;
    }
}

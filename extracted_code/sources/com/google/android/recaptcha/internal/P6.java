package com.google.android.recaptcha.internal;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class P6 implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int length;
        C2471k7 c2471k7 = (C2471k7) obj;
        C2471k7 c2471k72 = (C2471k7) obj2;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = c2471k7.f32480a.length;
            if (i10 >= length || i11 >= c2471k72.f32480a.length) {
                break;
            }
            int compare = Integer.compare(C2471k7.f(c2471k7.b(i10)), C2471k7.f(c2471k72.b(i11)));
            if (compare != 0) {
                return compare;
            }
            i10++;
            i11++;
        }
        return Integer.compare(length, c2471k72.f32480a.length);
    }
}

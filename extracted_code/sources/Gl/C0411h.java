package Gl;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0411h implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String a2 = (String) obj;
        String b7 = (String) obj2;
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        int min = Math.min(a2.length(), b7.length());
        for (int i10 = 4; i10 < min; i10++) {
            char charAt = a2.charAt(i10);
            char charAt2 = b7.charAt(i10);
            if (charAt != charAt2) {
                return Intrinsics.e(charAt, charAt2) < 0 ? -1 : 1;
            }
        }
        int length = a2.length();
        int length2 = b7.length();
        if (length != length2) {
            return length < length2 ? -1 : 1;
        }
        return 0;
    }
}

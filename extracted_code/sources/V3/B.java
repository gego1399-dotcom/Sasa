package V3;

import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class B {
    public static String a(Context context, int i10) {
        String valueOf;
        Intrinsics.d(context, "context");
        if (i10 <= 16777215) {
            return String.valueOf(i10);
        }
        try {
            valueOf = context.getResources().getResourceName(i10);
        } catch (Resources.NotFoundException unused) {
            valueOf = String.valueOf(i10);
        }
        Intrinsics.c(valueOf, "try {\n                  …tring()\n                }");
        return valueOf;
    }

    public static al.k b(E e10) {
        Intrinsics.d(e10, "<this>");
        return al.m.k2(C0972b.f16652l, e10);
    }
}

package h1;

import android.graphics.Typeface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class z implements y {
    public static Typeface a(String str, s sVar, int i10) {
        if (i10 == 0 && Intrinsics.areEqual(sVar, s.f46066f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), sVar.f46071a, i10 == 1);
    }

    @Override // h1.y
    public final Typeface c(s sVar, int i10) {
        return a(null, sVar, i10);
    }

    @Override // h1.y
    public final Typeface d(u uVar, s sVar, int i10) {
        return a(uVar.f46073f, sVar, i10);
    }
}

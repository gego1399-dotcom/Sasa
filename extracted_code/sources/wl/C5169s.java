package wl;

import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5169s extends ClassValue {
    @Override // java.lang.ClassValue
    public final Object computeValue(Class type) {
        Intrinsics.d(type, "type");
        C5141b0 c5141b0 = new C5141b0();
        c5141b0.f57193a = new SoftReference(null);
        return c5141b0;
    }
}

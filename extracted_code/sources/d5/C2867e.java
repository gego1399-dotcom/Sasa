package d5;

import A.B;
import android.graphics.drawable.Drawable;
import g0.AbstractC3328c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d5.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2867e extends f {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f41825a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f41826b;

    /* renamed from: c, reason: collision with root package name */
    public final int f41827c;

    public C2867e(Drawable drawable, boolean z5, int i10) {
        this.f41825a = drawable;
        this.f41826b = z5;
        this.f41827c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2867e)) {
            return false;
        }
        C2867e c2867e = (C2867e) obj;
        return Intrinsics.areEqual(this.f41825a, c2867e.f41825a) && this.f41826b == c2867e.f41826b && this.f41827c == c2867e.f41827c;
    }

    public final int hashCode() {
        return AbstractC3328c.d(this.f41827c) + B.h(this.f41825a.hashCode() * 31, 31, this.f41826b);
    }
}

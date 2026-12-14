package b5;

import android.graphics.drawable.BitmapDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b5.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1470f {

    /* renamed from: a, reason: collision with root package name */
    public final BitmapDrawable f22831a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f22832b;

    public C1470f(BitmapDrawable bitmapDrawable, boolean z5) {
        this.f22831a = bitmapDrawable;
        this.f22832b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470f)) {
            return false;
        }
        C1470f c1470f = (C1470f) obj;
        return Intrinsics.areEqual(this.f22831a, c1470f.f22831a) && this.f22832b == c1470f.f22832b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22832b) + (this.f22831a.hashCode() * 31);
    }
}

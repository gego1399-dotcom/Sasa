package h5;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3547b {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f46146a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f46147b;

    public C3547b(Bitmap bitmap, Map map) {
        this.f46146a = bitmap;
        this.f46147b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3547b)) {
            return false;
        }
        C3547b c3547b = (C3547b) obj;
        return Intrinsics.areEqual(this.f46146a, c3547b.f46146a) && Intrinsics.areEqual(this.f46147b, c3547b.f46147b);
    }

    public final int hashCode() {
        return this.f46147b.hashCode() + (this.f46146a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f46146a + ", extras=" + this.f46147b + ')';
    }
}

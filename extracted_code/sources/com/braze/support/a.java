package com.braze.support;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f25330a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f25331b;

    public a() {
        this.f25330a = null;
        this.f25331b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f25330a, aVar.f25330a) && Intrinsics.areEqual(this.f25331b, aVar.f25331b);
    }

    public final int hashCode() {
        Bitmap bitmap = this.f25330a;
        int hashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Map map = this.f25331b;
        return hashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BitmapAndHeaders(bitmap=" + this.f25330a + ", headers=" + this.f25331b + ")";
    }

    public a(Bitmap bitmap, Map map) {
        this.f25330a = bitmap;
        this.f25331b = map;
    }
}

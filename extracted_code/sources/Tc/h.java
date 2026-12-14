package Tc;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f15763a;

    public h(float f6) {
        this.f15763a = f6;
    }

    @Override // Tc.c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f15763a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f15763a == ((h) obj).f15763a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f15763a)});
    }
}

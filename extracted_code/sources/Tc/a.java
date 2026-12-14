package Tc;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f15724a;

    public a(float f6) {
        this.f15724a = f6;
    }

    @Override // Tc.c
    public final float a(RectF rectF) {
        return this.f15724a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f15724a == ((a) obj).f15724a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f15724a)});
    }
}

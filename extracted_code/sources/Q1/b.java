package Q1;

import android.graphics.drawable.Drawable;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12702a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12703b;

    public b(Object obj, Object obj2) {
        this.f12702a = obj;
        this.f12703b = obj2;
    }

    public static b a(CharSequence charSequence, Drawable drawable) {
        return new b(charSequence, drawable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f12702a, this.f12702a) && Objects.equals(bVar.f12703b, this.f12703b);
    }

    public final int hashCode() {
        Object obj = this.f12702a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f12703b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f12702a + " " + this.f12703b + "}";
    }
}

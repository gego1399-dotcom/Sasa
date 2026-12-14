package T2;

import Rh.C;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f15638a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15639b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15640c;

    public u(String str, boolean z5, boolean z6) {
        this.f15638a = str;
        this.f15639b = z5;
        this.f15640c = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == u.class) {
            u uVar = (u) obj;
            if (TextUtils.equals(this.f15638a, uVar.f15638a) && this.f15639b == uVar.f15639b && this.f15640c == uVar.f15640c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((C.e(31, 31, this.f15638a) + (this.f15639b ? 1231 : 1237)) * 31) + (this.f15640c ? 1231 : 1237);
    }
}

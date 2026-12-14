package io.flutter.view;

import android.view.View;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final View f47614a;

    /* renamed from: b, reason: collision with root package name */
    public final int f47615b;

    public k(View view, int i10) {
        this.f47614a = view;
        this.f47615b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f47615b == kVar.f47615b && this.f47614a.equals(kVar.f47614a);
    }

    public final int hashCode() {
        return ((this.f47614a.hashCode() + 31) * 31) + this.f47615b;
    }
}

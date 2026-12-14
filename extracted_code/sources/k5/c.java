package k5;

import a5.C1130f;
import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f50529a;

    public c(Context context) {
        this.f50529a = context;
    }

    @Override // k5.g
    public final Object a(C1130f c1130f) {
        DisplayMetrics displayMetrics = this.f50529a.getResources().getDisplayMetrics();
        a aVar = new a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new f(aVar, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return Intrinsics.areEqual(this.f50529a, ((c) obj).f50529a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f50529a.hashCode();
    }
}

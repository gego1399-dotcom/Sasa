package V3;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class U extends W {

    /* renamed from: q, reason: collision with root package name */
    public final Class f16623q;

    public U(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.f16623q = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        return Re.j.n(bundle, "bundle", str, "key", str);
    }

    @Override // V3.W
    public final String b() {
        return this.f16623q.getName();
    }

    @Override // V3.W
    public final Object d(String str) {
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        Intrinsics.d(key, "key");
        this.f16623q.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(key, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(key, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(U.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f16623q, ((U) obj).f16623q);
    }

    public final int hashCode() {
        return this.f16623q.hashCode();
    }
}

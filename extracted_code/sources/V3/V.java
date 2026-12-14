package V3;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class V extends W {

    /* renamed from: q, reason: collision with root package name */
    public final Class f16624q;

    public V(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        if (!cls.isEnum()) {
            this.f16624q = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        return (Serializable) Re.j.n(bundle, "bundle", str, "key", str);
    }

    @Override // V3.W
    public String b() {
        return this.f16624q.getName();
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        Serializable value = (Serializable) obj;
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        this.f16624q.cast(value);
        bundle.putSerializable(key, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        return Intrinsics.areEqual(this.f16624q, ((V) obj).f16624q);
    }

    @Override // V3.W
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Serializable d(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.f16624q.hashCode();
    }

    public V(int i10, Class cls) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.f16624q = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
    }
}

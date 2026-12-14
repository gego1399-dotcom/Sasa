package X3;

import Re.j;
import Rh.C;
import V3.W;
import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class c extends W {

    /* renamed from: q, reason: collision with root package name */
    public final Class f18239q;

    /* renamed from: r, reason: collision with root package name */
    public final Class f18240r;

    public c(Class cls) {
        super(true);
        this.f18239q = cls;
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        if (cls.isEnum()) {
            this.f18240r = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        Object n = j.n(bundle, "bundle", str, "key", str);
        if (n instanceof Serializable) {
            return (Serializable) n;
        }
        return null;
    }

    @Override // V3.W
    public final String b() {
        return this.f18240r.getName();
    }

    @Override // V3.W
    public final Object d(String str) {
        Object obj = null;
        if (Intrinsics.areEqual(str, "null")) {
            return null;
        }
        Class cls = this.f18240r;
        Object[] enumConstants = cls.getEnumConstants();
        Intrinsics.checkNotNull(enumConstants);
        int length = enumConstants.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Object obj2 = enumConstants[i10];
            Enum r6 = (Enum) obj2;
            Intrinsics.checkNotNull(r6);
            if (p.e1(r6.name(), str, true)) {
                obj = obj2;
                break;
            }
            i10++;
        }
        Enum r12 = (Enum) obj;
        if (r12 != null) {
            return r12;
        }
        StringBuilder v10 = C.v("Enum value ", str, " not found for type ");
        v10.append(cls.getName());
        v10.append('.');
        throw new IllegalArgumentException(v10.toString());
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        Intrinsics.d(key, "key");
        bundle.putSerializable(key, (Serializable) this.f18239q.cast((Serializable) obj));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return Intrinsics.areEqual(this.f18239q, ((c) obj).f18239q);
    }

    public final int hashCode() {
        return this.f18239q.hashCode();
    }
}

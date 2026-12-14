package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class L implements Serializable, H {

    /* renamed from: a, reason: collision with root package name */
    public final Object f29368a;

    public L(Object obj) {
        this.f29368a = obj;
    }

    @Override // com.google.android.gms.internal.auth.H
    public final Object b() {
        return this.f29368a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof L)) {
            return false;
        }
        Object obj2 = ((L) obj).f29368a;
        Object obj3 = this.f29368a;
        return obj3 == obj2 || obj3.equals(obj2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29368a});
    }

    public final String toString() {
        return A.B.m("Suppliers.ofInstance(", this.f29368a.toString(), ")");
    }
}

package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.UUID;

/* loaded from: classes3.dex */
public final class X7 {

    /* renamed from: a, reason: collision with root package name */
    public final hd.l0 f30077a;

    /* renamed from: b, reason: collision with root package name */
    public final hd.l0 f30078b;

    /* renamed from: c, reason: collision with root package name */
    public final UUID f30079c;

    public X7(hd.l0 l0Var, hd.l0 l0Var2, UUID uuid) {
        this.f30077a = l0Var;
        this.f30078b = l0Var2;
        this.f30079c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X7)) {
            return false;
        }
        X7 x72 = (X7) obj;
        return this.f30077a.equals(x72.f30077a) && this.f30078b.equals(x72.f30078b) && this.f30079c.equals(x72.f30079c);
    }

    public final int hashCode() {
        return ((((((this.f30077a.hashCode() ^ 1000003) * 1000003) ^ this.f30078b.hashCode()) * 1000003) ^ this.f30079c.hashCode()) * 1000003) ^ ((int) (-4294967296L));
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.f30077a);
    }
}

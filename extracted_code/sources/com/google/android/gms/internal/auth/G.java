package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class G extends F {

    /* renamed from: a, reason: collision with root package name */
    public final Object f29353a;

    public G(Object obj) {
        this.f29353a = obj;
    }

    @Override // com.google.android.gms.internal.auth.F
    public final Object a() {
        return this.f29353a;
    }

    @Override // com.google.android.gms.internal.auth.F
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof G) {
            return this.f29353a.equals(((G) obj).f29353a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29353a.hashCode() + 1502476572;
    }

    public final String toString() {
        return A.B.m("Optional.of(", this.f29353a.toString(), ")");
    }
}

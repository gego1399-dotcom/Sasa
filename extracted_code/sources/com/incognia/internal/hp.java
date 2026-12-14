package com.incognia.internal;

/* loaded from: classes4.dex */
public final class hp {

    /* renamed from: W, reason: collision with root package name */
    public final double f37361W;

    /* renamed from: b, reason: collision with root package name */
    public final double f37362b;

    public hp(double d7, double d8) {
        this.f37362b = d7;
        this.f37361W = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp)) {
            return false;
        }
        hp hpVar = (hp) obj;
        return Double.compare(this.f37362b, hpVar.f37362b) == 0 && Double.compare(this.f37361W, hpVar.f37361W) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f37361W) + (Double.hashCode(this.f37362b) * 31);
    }
}

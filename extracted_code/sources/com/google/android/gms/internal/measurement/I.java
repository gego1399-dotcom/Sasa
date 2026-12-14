package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum I implements InterfaceC2265p0 {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f29736a;

    I(int i10) {
        this.f29736a = i10;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2265p0
    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f29736a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f29736a);
    }
}

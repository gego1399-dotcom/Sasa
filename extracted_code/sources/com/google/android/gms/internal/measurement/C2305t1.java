package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2305t1 implements G2 {

    /* renamed from: a, reason: collision with root package name */
    public final Double f30427a;

    public C2305t1(Double d7) {
        if (d7 == null) {
            this.f30427a = Double.valueOf(Double.NaN);
        } else {
            this.f30427a = d7;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        Double d7 = this.f30427a;
        boolean z5 = false;
        if (!Double.isNaN(d7.doubleValue()) && d7.doubleValue() != 0.0d) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        Double d7 = this.f30427a;
        if (Double.isNaN(d7.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d7.doubleValue())) {
            return d7.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal valueOf = BigDecimal.valueOf(d7.doubleValue());
        BigDecimal bigDecimal = valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String format = decimalFormat.format(bigDecimal);
        int indexOf = format.indexOf("E");
        if (indexOf <= 0) {
            return format;
        }
        int parseInt = Integer.parseInt(format.substring(indexOf + 1));
        return ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) ? format.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2305t1) {
            return this.f30427a.equals(((C2305t1) obj).f30427a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        return this.f30427a;
    }

    public final int hashCode() {
        return this.f30427a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new J2(c());
        }
        throw new IllegalArgumentException(A.B.n(c(), ".", str, " is not a function."));
    }

    public final String toString() {
        return c();
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return new C2305t1(this.f30427a);
    }
}

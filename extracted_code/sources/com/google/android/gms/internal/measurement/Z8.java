package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class Z8 {

    /* renamed from: a, reason: collision with root package name */
    public final C2174g f30122a;

    /* renamed from: b, reason: collision with root package name */
    public int f30123b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f30124c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f30125d;

    /* renamed from: e, reason: collision with root package name */
    public final StringBuilder f30126e;

    /* renamed from: f, reason: collision with root package name */
    public int f30127f;

    public Z8(C2174g c2174g, Object[] objArr, StringBuilder sb2) {
        AbstractC2280q5.a(c2174g, "context");
        this.f30122a = c2174g;
        this.f30127f = 0;
        this.f30125d = objArr;
        this.f30126e = sb2;
    }

    public static void b(StringBuilder sb2, Object obj, String str) {
        sb2.append("[INVALID: format=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(obj.getClass().getCanonicalName());
        sb2.append(", value=");
        sb2.append(e9.a(obj));
        sb2.append("]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if ((r9 instanceof java.math.BigDecimal) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003d, code lost:
    
        if ((r9 instanceof java.math.BigInteger) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Object r9, com.google.android.gms.internal.measurement.a9 r10, com.google.android.gms.internal.measurement.b9 r11) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.Z8.a(java.lang.Object, com.google.android.gms.internal.measurement.a9, com.google.android.gms.internal.measurement.b9):void");
    }
}

package com.google.android.gms.internal.measurement;

import java.util.Calendar;
import java.util.Date;

/* renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2353y extends Bd.f {

    /* renamed from: c, reason: collision with root package name */
    public final EnumC2343x f30502c;

    public C2353y(int i10, EnumC2343x enumC2343x, b9 b9Var) {
        super(b9Var, i10);
        this.f30502c = enumC2343x;
        StringBuilder sb2 = new StringBuilder("%");
        b9Var.d(sb2);
        sb2.append(true != b9Var.c() ? 't' : 'T');
        sb2.append(enumC2343x.f30491a);
    }

    public static C2353y A(int i10, EnumC2343x enumC2343x, b9 b9Var) {
        return new C2353y(i10, enumC2343x, b9Var);
    }

    @Override // Bd.f
    public final void z(Z8 z82, Object obj) {
        b9 b9Var = (b9) this.f1953b;
        StringBuilder sb2 = z82.f30126e;
        boolean z5 = obj instanceof Date;
        EnumC2343x enumC2343x = this.f30502c;
        if (z5 || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb3 = new StringBuilder("%");
            b9Var.d(sb3);
            sb3.append(true != b9Var.c() ? 't' : 'T');
            sb3.append(enumC2343x.f30491a);
            sb2.append(String.format(e9.f30197a, sb3.toString(), obj));
            return;
        }
        char c2 = enumC2343x.f30491a;
        StringBuilder sb4 = new StringBuilder(String.valueOf(c2).length() + 2);
        sb4.append("%t");
        sb4.append(c2);
        Z8.b(sb2, obj, sb4.toString());
    }
}

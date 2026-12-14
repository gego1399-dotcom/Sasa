package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2363z extends Bd.f {

    /* renamed from: d, reason: collision with root package name */
    public static final Map f30511d;

    /* renamed from: c, reason: collision with root package name */
    public final a9 f30512c;

    static {
        EnumMap enumMap = new EnumMap(a9.class);
        for (a9 a9Var : a9.values()) {
            C2363z[] c2363zArr = new C2363z[10];
            for (int i10 = 0; i10 < 10; i10++) {
                c2363zArr[i10] = new C2363z(i10, a9Var, b9.f30159e);
            }
            enumMap.put((EnumMap) a9Var, (a9) c2363zArr);
        }
        f30511d = Collections.unmodifiableMap(enumMap);
    }

    public C2363z(int i10, a9 a9Var, b9 b9Var) {
        super(b9Var, i10);
        AbstractC2280q5.a(a9Var, "format char");
        this.f30512c = a9Var;
        if (b9Var.a()) {
            return;
        }
        int i11 = a9Var.f30142a;
        i11 = b9Var.c() ? i11 & 65503 : i11;
        StringBuilder sb2 = new StringBuilder("%");
        b9Var.d(sb2);
        sb2.append((char) i11);
    }

    @Override // Bd.f
    public final void z(Z8 z82, Object obj) {
        z82.a(obj, this.f30512c, (b9) this.f1953b);
    }
}

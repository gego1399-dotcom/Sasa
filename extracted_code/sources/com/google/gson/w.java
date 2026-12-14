package com.google.gson;

import Rh.C;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final s f33345a;

    /* renamed from: b, reason: collision with root package name */
    public static final t f33346b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ w[] f33347c;

    static {
        s sVar = new s();
        f33345a = sVar;
        t tVar = new t();
        f33346b = tVar;
        f33347c = new w[]{sVar, tVar, new w() { // from class: com.google.gson.u
            @Override // com.google.gson.w
            public final Number a(Qe.a aVar) {
                String W02 = aVar.W0();
                try {
                    return Long.valueOf(Long.parseLong(W02));
                } catch (NumberFormatException unused) {
                    try {
                        Double valueOf = Double.valueOf(W02);
                        if (!valueOf.isInfinite()) {
                            if (valueOf.isNaN()) {
                            }
                            return valueOf;
                        }
                        if (!aVar.f12875b) {
                            throw new Qe.c("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar.d(true));
                        }
                        return valueOf;
                    } catch (NumberFormatException e10) {
                        StringBuilder v10 = C.v("Cannot parse ", W02, "; at path ");
                        v10.append(aVar.d(true));
                        throw new p(v10.toString(), e10);
                    }
                }
            }
        }, new w() { // from class: com.google.gson.v
            @Override // com.google.gson.w
            public final Number a(Qe.a aVar) {
                String W02 = aVar.W0();
                try {
                    return new BigDecimal(W02);
                } catch (NumberFormatException e10) {
                    StringBuilder v10 = C.v("Cannot parse ", W02, "; at path ");
                    v10.append(aVar.d(true));
                    throw new p(v10.toString(), e10);
                }
            }
        }};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f33347c.clone();
    }

    public abstract Number a(Qe.a aVar);
}

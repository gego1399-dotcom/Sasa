package com.google.gson.internal.bind;

import A.B;
import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.w;
import com.google.gson.x;
import com.google.gson.y;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class NumberTypeAdapter extends x {

    /* renamed from: b, reason: collision with root package name */
    public static final y f33212b = d(w.f33346b);

    /* renamed from: a, reason: collision with root package name */
    public final w f33213a;

    public NumberTypeAdapter(w wVar) {
        this.f33213a = wVar;
    }

    public static y d(w wVar) {
        return new y() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.y
            public final x create(i iVar, TypeToken typeToken) {
                if (typeToken.getRawType() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        int l10 = aVar.l();
        int d7 = AbstractC3328c.d(l10);
        if (d7 == 5 || d7 == 6) {
            return this.f33213a.a(aVar);
        }
        if (d7 == 8) {
            aVar.i();
            return null;
        }
        throw new r("Expecting number, got: " + B.E(l10) + "; at path " + aVar.d(false));
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        bVar.k((Number) obj);
    }
}

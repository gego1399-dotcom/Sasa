package com.google.gson.internal.bind;

import A.B;
import com.google.gson.i;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.w;
import com.google.gson.x;
import com.google.gson.y;
import g0.AbstractC3328c;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends x {

    /* renamed from: c, reason: collision with root package name */
    public static final y f33215c = new AnonymousClass1(w.f33345a);

    /* renamed from: a, reason: collision with root package name */
    public final i f33216a;

    /* renamed from: b, reason: collision with root package name */
    public final w f33217b;

    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements y {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f33218a;

        public AnonymousClass1(w wVar) {
            this.f33218a = wVar;
        }

        @Override // com.google.gson.y
        public final x create(i iVar, TypeToken typeToken) {
            if (typeToken.getRawType() == Object.class) {
                return new ObjectTypeAdapter(iVar, this.f33218a);
            }
            return null;
        }
    }

    public ObjectTypeAdapter(i iVar, w wVar) {
        this.f33216a = iVar;
        this.f33217b = wVar;
    }

    public static y d(w wVar) {
        return wVar == w.f33345a ? f33215c : new AnonymousClass1(wVar);
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        Object arrayList;
        Serializable arrayList2;
        int l10 = aVar.l();
        int d7 = AbstractC3328c.d(l10);
        if (d7 == 0) {
            aVar.N0();
            arrayList = new ArrayList();
        } else if (d7 != 2) {
            arrayList = null;
        } else {
            aVar.D();
            arrayList = new LinkedTreeMap();
        }
        if (arrayList == null) {
            return e(aVar, l10);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.hasNext()) {
                String l02 = arrayList instanceof Map ? aVar.l0() : null;
                int l11 = aVar.l();
                int d8 = AbstractC3328c.d(l11);
                if (d8 == 0) {
                    aVar.N0();
                    arrayList2 = new ArrayList();
                } else if (d8 != 2) {
                    arrayList2 = null;
                } else {
                    aVar.D();
                    arrayList2 = new LinkedTreeMap();
                }
                boolean z5 = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = e(aVar, l11);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(l02, arrayList2);
                }
                if (z5) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    aVar.I0();
                } else {
                    aVar.F();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        if (obj == null) {
            bVar.e();
            return;
        }
        x e10 = this.f33216a.e(TypeToken.get((Class) obj.getClass()));
        if (!(e10 instanceof ObjectTypeAdapter)) {
            e10.c(bVar, obj);
        } else {
            bVar.D();
            bVar.F();
        }
    }

    public final Serializable e(Qe.a aVar, int i10) {
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 5) {
            return aVar.W0();
        }
        if (d7 == 6) {
            return this.f33217b.a(aVar);
        }
        if (d7 == 7) {
            return Boolean.valueOf(aVar.g());
        }
        if (d7 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(B.E(i10)));
        }
        aVar.i();
        return null;
    }
}

package com.shakebugs.shake.internal.helpers;

import Ne.c;
import Qe.a;
import Qe.b;
import com.google.gson.i;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.d;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import com.shakebugs.shake.internal.q3;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class NullableAdapterFactory implements y {
    @Override // com.google.gson.y
    public x create(i iVar, TypeToken typeToken) {
        Field[] declaredFields = typeToken.getRawType().getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(q3.class)) {
                if (field.getAnnotation(c.class) != null) {
                    arrayList.add(((c) field.getAnnotation(c.class)).value());
                } else {
                    arrayList.add(field.getName());
                }
            } else if (field.getAnnotation(c.class) != null) {
                arrayList2.add(((c) field.getAnnotation(c.class)).value());
            } else {
                arrayList2.add(field.getName());
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        final x f6 = iVar.f(this, typeToken);
        final x e10 = iVar.e(TypeToken.get(l.class));
        return new x() { // from class: com.shakebugs.shake.internal.helpers.NullableAdapterFactory.1
            @Override // com.google.gson.x
            public final Object b(a aVar) {
                return x.this.b(aVar);
            }

            @Override // com.google.gson.x
            public final void c(b bVar, Object obj) {
                x xVar = x.this;
                try {
                    d dVar = new d();
                    xVar.c(dVar, obj);
                    ArrayList arrayList3 = dVar.m;
                    if (!arrayList3.isEmpty()) {
                        throw new IllegalStateException("Expected one JSON element but was " + arrayList3);
                    }
                    l lVar = dVar.f33249o;
                    lVar.getClass();
                    if (!(lVar instanceof o)) {
                        throw new IllegalStateException("Not a JSON Object: " + lVar);
                    }
                    o oVar = (o) lVar;
                    LinkedTreeMap linkedTreeMap = oVar.f33343a;
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (linkedTreeMap.containsKey(str) && (((l) linkedTreeMap.get(str)) instanceof n)) {
                        }
                    }
                    bVar.f12898i = true;
                    e10.c(bVar, oVar);
                } catch (IOException e11) {
                    throw new m(e11);
                }
            }
        };
    }
}

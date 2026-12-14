package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;

/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements y {

    /* renamed from: a, reason: collision with root package name */
    public final Eh.c f33207a;

    public JsonAdapterAnnotationTypeAdapterFactory(Eh.c cVar) {
        this.f33207a = cVar;
    }

    public static x a(Eh.c cVar, i iVar, TypeToken typeToken, Ne.b bVar) {
        x create;
        Object h6 = cVar.c(TypeToken.get(bVar.value())).h();
        boolean nullSafe = bVar.nullSafe();
        if (h6 instanceof x) {
            create = (x) h6;
        } else {
            if (!(h6 instanceof y)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + h6.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            create = ((y) h6).create(iVar, typeToken);
        }
        return (create == null || !nullSafe) ? create : create.a();
    }

    @Override // com.google.gson.y
    public final x create(i iVar, TypeToken typeToken) {
        Ne.b bVar = (Ne.b) typeToken.getRawType().getAnnotation(Ne.b.class);
        if (bVar == null) {
            return null;
        }
        return a(this.f33207a, iVar, typeToken, bVar);
    }
}

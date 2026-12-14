package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;

/* loaded from: classes3.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    public static final class SingleTypeFactory implements y {
        @Override // com.google.gson.y
        public final x create(i iVar, TypeToken typeToken) {
            typeToken.getRawType();
            throw null;
        }
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        throw null;
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        throw null;
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public final x d() {
        throw null;
    }
}

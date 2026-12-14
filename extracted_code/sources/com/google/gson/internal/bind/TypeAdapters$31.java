package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;

/* loaded from: classes.dex */
class TypeAdapters$31 implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f33232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f33233b;

    public TypeAdapters$31(Class cls, x xVar) {
        this.f33232a = cls;
        this.f33233b = xVar;
    }

    @Override // com.google.gson.y
    public final x create(i iVar, TypeToken typeToken) {
        if (typeToken.getRawType() == this.f33232a) {
            return this.f33233b;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f33232a.getName() + ",adapter=" + this.f33233b + "]";
    }
}

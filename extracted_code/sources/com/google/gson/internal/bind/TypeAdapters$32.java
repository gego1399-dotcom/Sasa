package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;

/* loaded from: classes.dex */
class TypeAdapters$32 implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f33234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f33235b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f33236c;

    public TypeAdapters$32(Class cls, Class cls2, x xVar) {
        this.f33234a = cls;
        this.f33235b = cls2;
        this.f33236c = xVar;
    }

    @Override // com.google.gson.y
    public final x create(i iVar, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        if (rawType == this.f33234a || rawType == this.f33235b) {
            return this.f33236c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f33235b.getName() + "+" + this.f33234a.getName() + ",adapter=" + this.f33236c + "]";
    }
}

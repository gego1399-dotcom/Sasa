package Fm;

import C3.c;
import Em.AbstractC0309n;
import Em.InterfaceC0310o;
import Em.Y;
import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class a extends AbstractC0309n {

    /* renamed from: a, reason: collision with root package name */
    public final i f5269a;

    public a(i iVar) {
        this.f5269a = iVar;
    }

    @Override // Em.AbstractC0309n
    public final InterfaceC0310o a(Type type, Annotation[] annotationArr) {
        TypeToken<?> typeToken = TypeToken.get(type);
        i iVar = this.f5269a;
        return new b(iVar, iVar.e(typeToken));
    }

    @Override // Em.AbstractC0309n
    public final InterfaceC0310o b(Type type, Annotation[] annotationArr, Y y6) {
        x e10 = this.f5269a.e(TypeToken.get(type));
        c cVar = new c();
        cVar.f2418a = e10;
        return cVar;
    }
}

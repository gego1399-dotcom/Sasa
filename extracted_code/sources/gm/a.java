package Gm;

import Em.AbstractC0309n;
import Em.InterfaceC0310o;
import Em.Y;
import Ig.M;
import Ig.v;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public final class a extends AbstractC0309n {

    /* renamed from: a, reason: collision with root package name */
    public final M f6031a;

    public a(M m) {
        this.f6031a = m;
    }

    public static Set c(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(v.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : Collections.EMPTY_SET;
    }

    @Override // Em.AbstractC0309n
    public final InterfaceC0310o a(Type type, Annotation[] annotationArr) {
        return new b(this.f6031a.b(type, c(annotationArr), null));
    }

    @Override // Em.AbstractC0309n
    public final InterfaceC0310o b(Type type, Annotation[] annotationArr, Y y6) {
        return new c(this.f6031a.b(type, c(annotationArr), null));
    }
}

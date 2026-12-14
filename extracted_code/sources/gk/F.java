package gk;

import com.google.android.gms.internal.auth.AbstractC2093y;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4669b;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class F extends v implements InterfaceC4669b {

    /* renamed from: a, reason: collision with root package name */
    public final TypeVariable f45482a;

    public F(TypeVariable typeVariable) {
        Intrinsics.d(typeVariable, "typeVariable");
        this.f45482a = typeVariable;
    }

    @Override // qk.InterfaceC4669b
    public final C3411f a(C5432c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.d(fqName, "fqName");
        TypeVariable typeVariable = this.f45482a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC2093y.u(declaredAnnotations, fqName);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof F) {
            return Intrinsics.areEqual(this.f45482a, ((F) obj).f45482a);
        }
        return false;
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.f45482a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? CollectionsKt.emptyList() : AbstractC2093y.y(declaredAnnotations);
    }

    public final int hashCode() {
        return this.f45482a.hashCode();
    }

    public final String toString() {
        return F.class.getName() + ": " + this.f45482a;
    }
}

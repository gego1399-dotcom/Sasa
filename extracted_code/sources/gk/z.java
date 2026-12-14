package gk;

import ak.c0;
import ak.f0;
import ak.i0;
import com.google.android.gms.internal.auth.AbstractC2093y;
import ek.C3219a;
import ek.C3220b;
import ek.C3221c;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4669b;
import qk.InterfaceC4670c;
import zk.AbstractC5437h;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class z extends v implements InterfaceC4669b, InterfaceC4670c {
    @Override // qk.InterfaceC4669b
    public final C3411f a(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        Member b7 = b();
        Intrinsics.b(b7, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) b7).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return AbstractC2093y.u(declaredAnnotations, fqName);
        }
        return null;
    }

    public abstract Member b();

    public final C5435f c() {
        String name = b().getName();
        C5435f e10 = name != null ? C5435f.e(name) : null;
        return e10 == null ? AbstractC5437h.f59218a : e10;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList d(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gk.z.d(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.ArrayList");
    }

    public final i0 e() {
        int modifiers = b().getModifiers();
        return Modifier.isPublic(modifiers) ? f0.f20031c : Modifier.isPrivate(modifiers) ? c0.f20025c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? C3221c.f44241c : C3220b.f44240c : C3219a.f44239c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && Intrinsics.areEqual(b(), ((z) obj).b());
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        Member b7 = b();
        Intrinsics.b(b7, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) b7).getDeclaredAnnotations();
        return declaredAnnotations != null ? AbstractC2093y.y(declaredAnnotations) : CollectionsKt.emptyList();
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}

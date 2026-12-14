package Uj;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0950g extends Cm.l {

    /* renamed from: c, reason: collision with root package name */
    public final List f16317c;

    public C0950g(Class jClass) {
        Intrinsics.d(jClass, "jClass");
        Object[] declaredMethods = jClass.getDeclaredMethods();
        Intrinsics.c(declaredMethods, "jClass.declaredMethods");
        C1.g gVar = new C1.g(6);
        if (declaredMethods.length != 0) {
            declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
            Intrinsics.c(declaredMethods, "copyOf(...)");
            ArraysKt.a0(gVar, declaredMethods);
        }
        this.f16317c = ArraysKt.o(declaredMethods);
    }

    @Override // Cm.l
    public final String k() {
        return CollectionsKt.T(this.f16317c, "", "<init>(", ")V", C0949f.f16309d, 24);
    }
}

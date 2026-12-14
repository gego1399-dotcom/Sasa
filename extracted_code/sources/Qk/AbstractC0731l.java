package Qk;

import B.Z0;
import Rj.InterfaceC0848d;
import bk.C1535g;
import bk.InterfaceC1536h;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0731l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f13043a;

    /* renamed from: b, reason: collision with root package name */
    public static final Z0 f13044b;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f13043a = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.c("descriptors", AbstractC0731l.class), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};
        io.sentry.internal.debugmeta.b bVar = M.f12994b;
        InterfaceC0848d b7 = xVar.b(C0730k.class);
        bVar.getClass();
        int H4 = bVar.H(b7);
        Z0 z02 = new Z0();
        z02.f1104a = H4;
        f13044b = z02;
    }

    public static final InterfaceC1536h a(M m) {
        InterfaceC1536h interfaceC1536h;
        Intrinsics.d(m, "<this>");
        C0730k c0730k = (C0730k) f13044b.getValue(m, f13043a[0]);
        return (c0730k == null || (interfaceC1536h = c0730k.f13042a) == null) ? C1535g.f23178a : interfaceC1536h;
    }
}

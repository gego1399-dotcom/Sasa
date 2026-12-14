package kk;

import Xj.m;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import gk.AbstractC3410e;
import gk.C3411f;
import jk.AbstractC3960B;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import nk.C4446f;
import qk.InterfaceC4669b;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: kk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4055d {

    /* renamed from: a, reason: collision with root package name */
    public static final C5435f f50731a = C5435f.e("message");

    /* renamed from: b, reason: collision with root package name */
    public static final C5435f f50732b = C5435f.e("allowedTargets");

    /* renamed from: c, reason: collision with root package name */
    public static final C5435f f50733c = C5435f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE);

    /* renamed from: d, reason: collision with root package name */
    public static final Object f50734d = y.q(new Pair(m.f18469t, AbstractC3960B.f50159c), new Pair(m.f18471w, AbstractC3960B.f50160d), new Pair(m.f18472x, AbstractC3960B.f50162f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    public static lk.g a(C5432c kotlinName, InterfaceC4669b annotationOwner, Km.f c2) {
        C3411f a2;
        Intrinsics.d(kotlinName, "kotlinName");
        Intrinsics.d(annotationOwner, "annotationOwner");
        Intrinsics.d(c2, "c");
        if (Intrinsics.areEqual(kotlinName, m.m)) {
            C5432c DEPRECATED_ANNOTATION = AbstractC3960B.f50161e;
            Intrinsics.c(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            C3411f a10 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (a10 != null) {
                return new h(a10, c2);
            }
        }
        C5432c c5432c = (C5432c) f50734d.get(kotlinName);
        if (c5432c == null || (a2 = annotationOwner.a(c5432c)) == null) {
            return null;
        }
        return b(c2, a2, false);
    }

    public static lk.g b(Km.f c2, C3411f annotation, boolean z5) {
        Intrinsics.d(annotation, "annotation");
        Intrinsics.d(c2, "c");
        C5431b a2 = AbstractC3410e.a(A2.k.A(A2.k.r(annotation.f45499a)));
        if (Intrinsics.areEqual(a2, C5431b.j(AbstractC3960B.f50159c))) {
            return new k(annotation, c2);
        }
        if (Intrinsics.areEqual(a2, C5431b.j(AbstractC3960B.f50160d))) {
            return new j(annotation, c2);
        }
        if (Intrinsics.areEqual(a2, C5431b.j(AbstractC3960B.f50162f))) {
            return new C4054c(c2, annotation, m.f18472x);
        }
        if (Intrinsics.areEqual(a2, C5431b.j(AbstractC3960B.f50161e))) {
            return null;
        }
        return new C4446f(c2, annotation, z5);
    }
}

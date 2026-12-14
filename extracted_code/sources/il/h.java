package il;

import A.B;
import dl.AbstractC3024A;
import dl.AbstractC3026C;
import dl.AbstractC3043g0;
import dl.C3059o0;
import dl.C3070w;
import dl.H0;
import dl.I0;
import dl.InterfaceC3061p0;
import dl.P0;
import dl.Q;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Od.w f47224a;

    /* renamed from: b, reason: collision with root package name */
    public static final Od.w f47225b;

    /* renamed from: c, reason: collision with root package name */
    public static final Od.w f47226c;

    /* renamed from: d, reason: collision with root package name */
    public static final Aj.h f47227d = new Aj.h(5);

    /* renamed from: e, reason: collision with root package name */
    public static final Aj.h f47228e = new Aj.h(6);

    /* renamed from: f, reason: collision with root package name */
    public static final Aj.h f47229f = new Aj.h(7);

    static {
        int i10 = 3;
        f47224a = new Od.w("UNDEFINED", i10);
        f47225b = new Od.w("REUSABLE_CLAIMED", i10);
        f47226c = new Od.w("NO_THREAD_ELEMENTS", i10);
    }

    public static final void a(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(j0.f.f(i10, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final s b(Object obj) {
        if (obj != AbstractC3773b.f47213a) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final boolean c(Object obj) {
        return obj == AbstractC3773b.f47213a;
    }

    public static final Object d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void e(Aj.k kVar, Object obj) {
        if (obj == f47226c) {
            return;
        }
        if (obj instanceof y) {
            ((y) obj).b(kVar);
            return;
        }
        Object fold = kVar.fold(null, f47228e);
        Intrinsics.b(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((H0) fold).m(obj);
    }

    public static final void f(Object obj, Continuation continuation) {
        if (!(continuation instanceof g)) {
            continuation.resumeWith(obj);
            return;
        }
        g gVar = (g) continuation;
        AbstractC3026C abstractC3026C = gVar.f47220d;
        Cj.c cVar = gVar.f47221e;
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        Object c3070w = m69exceptionOrNullimpl == null ? obj : new C3070w(m69exceptionOrNullimpl, false);
        if (h(abstractC3026C, cVar.getContext())) {
            gVar.f47222f = c3070w;
            gVar.f42968c = 1;
            g(abstractC3026C, cVar.getContext(), gVar);
            return;
        }
        AbstractC3043g0 a2 = I0.a();
        if (a2.f43000b >= 4294967296L) {
            gVar.f47222f = c3070w;
            gVar.f42968c = 1;
            a2.X(gVar);
            return;
        }
        a2.e0(true);
        try {
            InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) cVar.getContext().get(C3059o0.f43021a);
            if (interfaceC3061p0 == null || interfaceC3061p0.i()) {
                Object obj2 = gVar.f47223g;
                Aj.k context = cVar.getContext();
                Object l10 = l(context, obj2);
                P0 c2 = l10 != f47226c ? AbstractC3024A.c(cVar, context, l10) : null;
                try {
                    cVar.resumeWith(obj);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    if (c2 == null || c2.l0()) {
                        e(context, l10);
                    }
                }
            } else {
                gVar.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(interfaceC3061p0.f())));
            }
            while (a2.i0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final void g(AbstractC3026C abstractC3026C, Aj.k kVar, Runnable runnable) {
        try {
            abstractC3026C.o(kVar, runnable);
        } catch (Throwable th2) {
            throw new Q(th2, abstractC3026C, kVar);
        }
    }

    public static final boolean h(AbstractC3026C abstractC3026C, Aj.k kVar) {
        try {
            return abstractC3026C.C(kVar);
        } catch (Throwable th2) {
            throw new Q(th2, abstractC3026C, kVar);
        }
    }

    public static final long i(String str, long j10, long j11, long j12) {
        String str2;
        int i10 = u.f47255a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j10;
        }
        Long p1 = kotlin.text.p.p1(str2);
        if (p1 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = p1.longValue();
        if (j11 <= longValue && longValue <= j12) {
            return longValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j11);
        B.y(sb2, "..", j12, ", but is '");
        sb2.append(longValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static int j(int i10, int i11, String str) {
        return (int) i(str, i10, 1, (i11 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Object k(Aj.k kVar) {
        Object fold = kVar.fold(0, f47227d);
        Intrinsics.checkNotNull(fold);
        return fold;
    }

    public static final Object l(Aj.k kVar, Object obj) {
        if (obj == null) {
            obj = k(kVar);
        }
        if (obj == 0) {
            return f47226c;
        }
        if (obj instanceof Integer) {
            return kVar.fold(new y(((Number) obj).intValue(), kVar), f47229f);
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((H0) obj).v(kVar);
    }
}

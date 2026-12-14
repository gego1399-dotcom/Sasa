package p0;

import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.C3513y;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final StackTraceElement[] f53792a = new StackTraceElement[0];

    /* renamed from: b, reason: collision with root package name */
    public static final j f53793b = new j(0, new long[0], new Object[0]);

    public static final int a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }

    public static final void c(C3507s c3507s, Function2 function2) {
        Intrinsics.b(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        A.e(2, function2);
        function2.invoke(c3507s, 1);
    }

    public static final C4557b d(int i10, kotlin.e eVar, InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        if (K5 == C3498n.f45850a) {
            K5 = new C4557b(true, i10, eVar);
            c3507s.g0(K5);
        }
        C4557b c4557b = (C4557b) K5;
        if (!Intrinsics.areEqual(c4557b.f53779c, eVar)) {
            boolean z5 = c4557b.f53779c == null;
            c4557b.f53779c = eVar;
            if (!z5 && c4557b.f53778b) {
                C3497m0 c3497m0 = c4557b.f53780d;
                if (c3497m0 != null) {
                    C3513y c3513y = c3497m0.f45843a;
                    if (c3513y != null) {
                        c3513y.s(c3497m0, null);
                    }
                    c4557b.f53780d = null;
                }
                ArrayList arrayList = c4557b.f53781e;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        C3497m0 c3497m02 = (C3497m0) arrayList.get(i11);
                        C3513y c3513y2 = c3497m02.f45843a;
                        if (c3513y2 != null) {
                            c3513y2.s(c3497m02, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return c4557b;
    }

    public static final boolean e(C3497m0 c3497m0, C3497m0 c3497m02) {
        if (c3497m0 == null) {
            return true;
        }
        if (c3497m0 instanceof C3497m0) {
            return !c3497m0.b() || Intrinsics.areEqual(c3497m0, c3497m02) || Intrinsics.areEqual(c3497m0.f45845c, c3497m02.f45845c);
        }
        return false;
    }
}

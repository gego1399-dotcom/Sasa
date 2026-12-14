package S4;

import Gl.q;
import O4.y;
import W4.o;
import dl.AbstractC3026C;
import dl.E0;
import dl.J;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15021a = 0;

    static {
        Intrinsics.c(y.d("WorkConstraintsTracker"), "tagWithPrefix(...)");
    }

    public static final E0 a(q qVar, o oVar, AbstractC3026C dispatcher, f listener) {
        Intrinsics.d(qVar, "<this>");
        Intrinsics.d(dispatcher, "dispatcher");
        Intrinsics.d(listener, "listener");
        return J.x(J.b(dispatcher), null, null, new I4.j(qVar, oVar, listener, null, 4), 3);
    }
}

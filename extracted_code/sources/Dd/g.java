package Dd;

import Id.t;
import Id.v;
import dl.J;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g implements Id.e {

    /* renamed from: b, reason: collision with root package name */
    public static final g f3541b = new g(0);

    /* renamed from: c, reason: collision with root package name */
    public static final g f3542c = new g(1);

    /* renamed from: d, reason: collision with root package name */
    public static final g f3543d = new g(2);

    /* renamed from: e, reason: collision with root package name */
    public static final g f3544e = new g(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3545a;

    public /* synthetic */ g(int i10) {
        this.f3545a = i10;
    }

    @Override // Id.e
    public final Object g(v vVar) {
        switch (this.f3545a) {
            case 0:
                Object c2 = vVar.c(new t(Gd.a.class, Executor.class));
                Intrinsics.c(c2, "get(...)");
                return J.n((Executor) c2);
            case 1:
                Object c4 = vVar.c(new t(Gd.c.class, Executor.class));
                Intrinsics.c(c4, "get(...)");
                return J.n((Executor) c4);
            case 2:
                Object c10 = vVar.c(new t(Gd.b.class, Executor.class));
                Intrinsics.c(c10, "get(...)");
                return J.n((Executor) c10);
            default:
                Object c11 = vVar.c(new t(Gd.d.class, Executor.class));
                Intrinsics.c(c11, "get(...)");
                return J.n((Executor) c11);
        }
    }
}

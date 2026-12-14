package Ok;

import Rj.x;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import zk.C5432c;

/* loaded from: classes4.dex */
public class a implements InterfaceC1536h {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ x[] f11480b;

    /* renamed from: a, reason: collision with root package name */
    public final Pk.i f11481a;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f11480b = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public a(Pk.o storageManager, Function0 function0) {
        Intrinsics.d(storageManager, "storageManager");
        this.f11481a = ((Pk.l) storageManager).b(function0);
    }

    @Override // bk.InterfaceC1536h
    public final InterfaceC1530b E0(C5432c c5432c) {
        return Cm.l.v(this, c5432c);
    }

    @Override // bk.InterfaceC1536h
    public boolean isEmpty() {
        return ((List) io.sentry.config.a.M(this.f11481a, f11480b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) io.sentry.config.a.M(this.f11481a, f11480b[0])).iterator();
    }

    @Override // bk.InterfaceC1536h
    public final boolean y0(C5432c c5432c) {
        return Cm.l.C(this, c5432c);
    }
}

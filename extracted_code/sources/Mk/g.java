package Mk;

import A.P;
import ak.InterfaceC1186e;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final Set f10368c = kotlin.collections.o.i(C5431b.j(Xj.m.f18454c.g()));

    /* renamed from: a, reason: collision with root package name */
    public final i f10369a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk.j f10370b;

    public g(i iVar) {
        this.f10369a = iVar;
        this.f10370b = iVar.f10372a.d(new P(11, this));
    }

    public final InterfaceC1186e a(C5431b classId, C0604d c0604d) {
        Intrinsics.d(classId, "classId");
        return (InterfaceC1186e) this.f10370b.invoke(new f(classId, c0604d));
    }
}

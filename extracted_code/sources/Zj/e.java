package Zj;

import Rj.x;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;

/* loaded from: classes4.dex */
public final class e implements Zk.b {

    /* renamed from: a, reason: collision with root package name */
    public static final e f19348a = new e();

    public static InterfaceC1186e a(InterfaceC1186e interfaceC1186e) {
        C5434e g8 = Ck.f.g(interfaceC1186e);
        String str = d.f19336a;
        C5432c c5432c = (C5432c) d.f19346k.get(g8);
        if (c5432c != null) {
            return Gk.e.e(interfaceC1186e).i(c5432c);
        }
        throw new IllegalArgumentException("Given class " + interfaceC1186e + " is not a read-only collection");
    }

    public static InterfaceC1186e b(C5432c c5432c, Xj.h builtIns) {
        Intrinsics.d(builtIns, "builtIns");
        String str = d.f19336a;
        C5431b c5431b = (C5431b) d.f19343h.get(c5432c.i());
        if (c5431b != null) {
            return builtIns.i(c5431b.b());
        }
        return null;
    }

    @Override // Zk.b
    public Iterable d(Object obj) {
        x[] xVarArr = o.f19374g;
        return ((InterfaceC1184c) obj).c3().k();
    }
}

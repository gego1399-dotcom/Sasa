package Ek;

import Qk.AbstractC0744z;
import Qk.F;
import ak.AbstractC1204w;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class i extends g {

    /* renamed from: b, reason: collision with root package name */
    public final C5431b f4299b;

    /* renamed from: c, reason: collision with root package name */
    public final C5435f f4300c;

    public i(C5431b c5431b, C5435f c5435f) {
        super(new Pair(c5431b, c5435f));
        this.f4299b = c5431b;
        this.f4300c = c5435f;
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        Intrinsics.d(module, "module");
        C5431b c5431b = this.f4299b;
        InterfaceC1186e d7 = AbstractC1204w.d(module, c5431b);
        F f6 = null;
        if (d7 != null) {
            if (!Ck.f.n(d7, 3)) {
                d7 = null;
            }
            if (d7 != null) {
                f6 = d7.m();
            }
        }
        if (f6 != null) {
            return f6;
        }
        String c5431b2 = c5431b.toString();
        Intrinsics.c(c5431b2, "enumClassId.toString()");
        String str = this.f4300c.f59215a;
        Intrinsics.c(str, "enumEntryName.toString()");
        return Sk.i.c(Sk.h.ERROR_ENUM_TYPE, c5431b2, str);
    }

    @Override // Ek.g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4299b.i());
        sb2.append('.');
        sb2.append(this.f4300c);
        return sb2.toString();
    }
}

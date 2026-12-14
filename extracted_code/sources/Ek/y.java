package Ek;

import Qk.AbstractC0744z;
import Qk.F;
import ak.AbstractC1204w;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y extends o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4308b = 0;

    public y(byte b7) {
        super(Byte.valueOf(b7));
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        switch (this.f4308b) {
            case 0:
                Intrinsics.d(module, "module");
                InterfaceC1186e d7 = AbstractC1204w.d(module, Xj.m.f18442R);
                F m = d7 != null ? d7.m() : null;
                if (m == null) {
                    return Sk.i.c(Sk.h.NOT_FOUND_UNSIGNED_TYPE, "UByte");
                }
                return m;
            case 1:
                Intrinsics.d(module, "module");
                InterfaceC1186e d8 = AbstractC1204w.d(module, Xj.m.f18444T);
                F m6 = d8 != null ? d8.m() : null;
                if (m6 == null) {
                    return Sk.i.c(Sk.h.NOT_FOUND_UNSIGNED_TYPE, "UInt");
                }
                return m6;
            case 2:
                Intrinsics.d(module, "module");
                InterfaceC1186e d10 = AbstractC1204w.d(module, Xj.m.f18445U);
                F m8 = d10 != null ? d10.m() : null;
                if (m8 == null) {
                    return Sk.i.c(Sk.h.NOT_FOUND_UNSIGNED_TYPE, "ULong");
                }
                return m8;
            default:
                Intrinsics.d(module, "module");
                InterfaceC1186e d11 = AbstractC1204w.d(module, Xj.m.f18443S);
                F m10 = d11 != null ? d11.m() : null;
                if (m10 == null) {
                    return Sk.i.c(Sk.h.NOT_FOUND_UNSIGNED_TYPE, "UShort");
                }
                return m10;
        }
    }

    @Override // Ek.g
    public final String toString() {
        switch (this.f4308b) {
            case 0:
                return ((Number) this.f4298a).intValue() + ".toUByte()";
            case 1:
                return ((Number) this.f4298a).intValue() + ".toUInt()";
            case 2:
                return ((Number) this.f4298a).longValue() + ".toULong()";
            default:
                return ((Number) this.f4298a).intValue() + ".toUShort()";
        }
    }

    public y(short s6) {
        super(Short.valueOf(s6));
    }

    public y(int i10) {
        super(Integer.valueOf(i10));
    }

    public y(long j10) {
        super(Long.valueOf(j10));
    }
}

package pl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: pl.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4610j {
    public static final String a(C4601a c4601a, long j10) {
        if (j10 == 0) {
            return "";
        }
        C4607g c4607g = c4601a.f54032a;
        if (c4607g == null) {
            throw new IllegalStateException("Unreacheable");
        }
        if (c4607g.b() < j10) {
            byte[] d7 = AbstractC4611k.d(c4601a, (int) j10);
            return q1.j.d(0, d7.length, d7);
        }
        byte[] bArr = c4607g.f54047a;
        int i10 = c4607g.f54048b;
        String d8 = q1.j.d(i10, Math.min(c4607g.f54049c, ((int) j10) + i10), bArr);
        c4601a.skip(j10);
        return d8;
    }

    public static final String b(InterfaceC4609i interfaceC4609i) {
        Intrinsics.d(interfaceC4609i, "<this>");
        interfaceC4609i.request(Long.MAX_VALUE);
        return a(interfaceC4609i.y(), interfaceC4609i.y().f54034c);
    }
}

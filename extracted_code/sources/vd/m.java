package vd;

import dc.C2914i0;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import nc.C4415t;
import od.C4501f;
import od.C4505j;
import yd.C5340a;
import yd.C5342c;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final C4415t f56812a = new C4415t(10);

    public static void a(Bd.o oVar) {
        C4501f c4501f;
        C2914i0 a2 = C5342c.a();
        a2.q((C5340a) oVar.f1975d);
        Iterator it = ((ConcurrentMap) oVar.f1973b).values().iterator();
        while (it.hasNext()) {
            for (C4505j c4505j : (List) it.next()) {
                int ordinal = c4505j.f53466c.ordinal();
                if (ordinal == 1) {
                    c4501f = C4501f.f53458b;
                } else if (ordinal == 2) {
                    c4501f = C4501f.f53459c;
                } else {
                    if (ordinal != 3) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    c4501f = C4501f.f53460d;
                }
                a2.c(c4501f, c4505j.f53468e, c4505j.f53469f.b());
            }
        }
        C4505j c4505j2 = (C4505j) oVar.f1974c;
        if (c4505j2 != null) {
            a2.r(c4505j2.f53468e);
        }
        try {
            a2.f();
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int b() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i10 = 0;
        while (i10 == 0) {
            secureRandom.nextBytes(bArr);
            i10 = ((bArr[0] & Byte.MAX_VALUE) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i10;
    }

    public static final Cd.a c(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt < '!' || charAt > '~') {
                throw new q("Not a printable ASCII character: " + charAt);
            }
            bArr[i10] = (byte) charAt;
        }
        return Cd.a.a(bArr);
    }
}

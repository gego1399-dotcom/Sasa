package vd;

import A.s0;
import Ad.C0080b;
import Ad.r0;
import Em.X;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.F;
import com.google.crypto.tink.shaded.protobuf.r;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import wd.AbstractC5103d;
import wd.C5100a;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final h f56802b = new h();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f56803a = new AtomicReference(new p(new X(16)));

    public final C5100a a(l lVar) {
        p pVar = (p) this.f56803a.get();
        pVar.getClass();
        n nVar = new n(l.class, (Cd.a) lVar.f56807b);
        HashMap hashMap = pVar.f56818b;
        if (!hashMap.containsKey(nVar)) {
            throw new GeneralSecurityException("No Key Parser for requested key type " + nVar + " available");
        }
        io.sentry.android.core.performance.d dVar = ((C5053a) hashMap.get(nVar)).f56793b;
        if (!((String) lVar.f56806a).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            C0080b u = C0080b.u((AbstractC2615j) lVar.f56808c, r.a());
            if (u.s() == 0) {
                return C5100a.c(AbstractC5103d.a(u.r(), (r0) lVar.f56810e), s0.z(u.q().w()), (Integer) lVar.f56811f);
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (F | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }
}

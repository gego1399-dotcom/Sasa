package wd;

import Ad.C0084f;
import Ad.r0;
import java.security.GeneralSecurityException;
import vd.C5053a;
import vd.C5054b;
import vd.i;
import vd.j;
import vd.m;

/* renamed from: wd.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5103d {

    /* renamed from: a, reason: collision with root package name */
    public static final j f57022a;

    /* renamed from: b, reason: collision with root package name */
    public static final i f57023b;

    /* renamed from: c, reason: collision with root package name */
    public static final C5054b f57024c;

    /* renamed from: d, reason: collision with root package name */
    public static final C5053a f57025d;

    static {
        Cd.a c2 = m.c("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f57022a = new j();
        f57023b = new i(c2);
        f57024c = new C5054b();
        f57025d = new C5053a(c2, new io.sentry.android.core.performance.d(25));
    }

    public static C5102c a(C0084f c0084f, r0 r0Var) {
        C5101b c5101b;
        int o3 = c0084f.o();
        int ordinal = r0Var.ordinal();
        if (ordinal == 1) {
            c5101b = C5101b.f57015b;
        } else if (ordinal == 2) {
            c5101b = C5101b.f57017d;
        } else if (ordinal == 3) {
            c5101b = C5101b.f57018e;
        } else {
            if (ordinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
            }
            c5101b = C5101b.f57016c;
        }
        if (o3 < 10 || 16 < o3) {
            throw new GeneralSecurityException(j0.f.f(o3, "Invalid tag size for AesCmacParameters: "));
        }
        return new C5102c(o3, c5101b);
    }
}

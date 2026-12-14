package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2235m0 implements O0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2245n0 f30316a;

    static {
        C2155e0 c2155e0 = C2155e0.f30189a;
        int i10 = O.f29847a;
    }

    public C2235m0(AbstractC2245n0 abstractC2245n0) {
        this.f30316a = abstractC2245n0;
    }

    public final AbstractC2245n0 a(InputStream inputStream, C2155e0 c2155e0) {
        Y j10 = Y.j(4096, inputStream);
        int i10 = AbstractC2245n0.zzd;
        AbstractC2245n0 g8 = this.f30316a.g();
        try {
            T0 a2 = Q0.f29935c.a(g8.getClass());
            C2.x xVar = (C2.x) j10.f30083c;
            if (xVar == null) {
                xVar = new C2.x(j10);
            }
            a2.e(g8, xVar, c2155e0);
            a2.d(g8);
            j10.o(0);
            if (AbstractC2245n0.p(g8, true)) {
                return g8;
            }
            throw new X0().a();
        } catch (X0 e10) {
            throw e10.a();
        } catch (C2364z0 e11) {
            if (e11.f30513a) {
                throw new C2364z0(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2364z0) {
                throw ((C2364z0) e12.getCause());
            }
            throw new C2364z0(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C2364z0) {
                throw ((C2364z0) e13.getCause());
            }
            throw e13;
        }
    }
}

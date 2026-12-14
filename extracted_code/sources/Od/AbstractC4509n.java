package od;

import Ad.Z;
import Ad.f0;
import Ad.g0;
import Ad.h0;
import Ad.i0;
import Ad.j0;
import Ad.k0;
import Ad.r0;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;

/* renamed from: od.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4509n {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f53477a = 0;

    static {
        Charset.forName(Constants.ENCODING);
    }

    public static k0 a(g0 g0Var) {
        h0 p10 = k0.p();
        int r5 = g0Var.r();
        p10.c();
        k0.m((k0) p10.f32986b, r5);
        for (f0 f0Var : g0Var.q()) {
            i0 r6 = j0.r();
            String r7 = f0Var.q().r();
            r6.c();
            j0.m((j0) r6.f32986b, r7);
            Z t9 = f0Var.t();
            r6.c();
            j0.o((j0) r6.f32986b, t9);
            r0 s6 = f0Var.s();
            r6.c();
            j0.n((j0) r6.f32986b, s6);
            int r10 = f0Var.r();
            r6.c();
            j0.p((j0) r6.f32986b, r10);
            j0 j0Var = (j0) r6.a();
            p10.c();
            k0.n((k0) p10.f32986b, j0Var);
        }
        return (k0) p10.a();
    }
}

package A0;

import A.s0;
import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;
import z0.C5367e;

/* loaded from: classes3.dex */
public abstract class O extends AbstractC0073q {

    /* renamed from: a, reason: collision with root package name */
    public s0 f262a;

    /* renamed from: b, reason: collision with root package name */
    public long f263b = 9205357640488583168L;

    @Override // A0.AbstractC0073q
    public final void a(float f6, long j10, C0065i c0065i) {
        Paint paint = (Paint) c0065i.f304b;
        s0 s0Var = this.f262a;
        if (s0Var == null || !C5367e.a(this.f263b, j10)) {
            if (C5367e.e(j10)) {
                this.f262a = null;
                this.f263b = 9205357640488583168L;
                s0Var = null;
            } else {
                s0Var = this.f262a;
                if (s0Var == null) {
                    s0Var = new s0(1, false);
                    this.f262a = s0Var;
                }
                s0Var.f200b = b(j10);
                this.f262a = s0Var;
                this.f263b = j10;
            }
        }
        long c2 = M.c(paint.getColor());
        long j11 = C0076u.f320b;
        if (!C0076u.c(c2, j11)) {
            c0065i.i(j11);
        }
        if (!Intrinsics.areEqual((Shader) c0065i.f305c, s0Var != null ? (Shader) s0Var.f200b : null)) {
            c0065i.l(s0Var != null ? (Shader) s0Var.f200b : null);
        }
        if (paint.getAlpha() / 255.0f == f6) {
            return;
        }
        c0065i.g(f6);
    }

    public abstract Shader b(long j10);
}

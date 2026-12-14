package dj;

import aj.EnumC1156b;
import bj.CallableC1527a;
import com.google.android.gms.internal.auth.AbstractC2083t;

/* renamed from: dj.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3000c extends Wi.b {

    /* renamed from: a, reason: collision with root package name */
    public final CallableC1527a f42691a;

    public C3000c(CallableC1527a callableC1527a) {
        this.f42691a = callableC1527a;
    }

    @Override // Wi.b
    public final void b(Wi.d dVar) {
        Object obj;
        try {
            obj = this.f42691a.f23155a;
        } catch (Throwable th2) {
            th = th2;
            AbstractC2083t.O(th);
        }
        if (obj == null) {
            throw fj.c.a("Supplier returned a null Throwable.");
        }
        Throwable th3 = fj.c.f44773a;
        th = (Throwable) obj;
        EnumC1156b.c(th, dVar);
    }
}

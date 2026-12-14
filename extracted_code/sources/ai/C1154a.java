package ai;

import Fi.AbstractC0388m;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ai.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1154a extends AbstractC0388m implements Yd.o {
    @Override // Yd.o
    public void f(Yd.b bVar) {
        s(AppMeasurementSdk.ConditionalUserProperty.VALUE, bVar, null);
    }

    @Override // Yd.o
    public void j(Yd.c error) {
        Intrinsics.d(error, "error");
        int i10 = p.f19980c;
        p s6 = jc.g.s(error);
        ((Sh.h) this.f5236c).error(s6.f19981a, s6.getMessage(), s6.f19982b);
    }
}

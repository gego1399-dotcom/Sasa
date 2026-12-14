package jk;

import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import qd.AbstractC4660e;

/* renamed from: jk.I, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3967I extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3967I f50196c = new C3967I(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z5;
        InterfaceC1184c b7;
        String e10;
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        if (Xj.h.y(it)) {
            int i10 = C3979h.f50237l;
            if (AbstractC3971M.f50209e.contains(it.getName()) && (b7 = Gk.e.b(it, C3978g.f50236c)) != null && (e10 = AbstractC4660e.e(b7)) != null) {
                if (!AbstractC3971M.f50206b.contains(e10)) {
                }
                z5 = true;
                return Boolean.valueOf(z5);
            }
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }
}

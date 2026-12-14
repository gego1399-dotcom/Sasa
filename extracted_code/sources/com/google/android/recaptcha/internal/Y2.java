package com.google.android.recaptcha.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public interface Y2 {
    default V2 a(Exception exc) {
        int i10 = 27;
        if (!(exc instanceof dl.K0) && (!(exc instanceof C2592y3) || !Intrinsics.areEqual(((C2592y3) exc).f32825b, C2583x3.f32762c))) {
            i10 = 2;
        }
        int b7 = b();
        Z1 w6 = C2376a2.w();
        w6.b();
        ((C2376a2) w6.f31925b).x(b7);
        w6.b();
        ((C2376a2) w6.f31925b).y(13);
        w6.b();
        ((C2376a2) w6.f31925b).z(i10);
        return AbstractC2550t6.p(this, (C2376a2) w6.e());
    }

    int b();

    C2557u4 c(C2501o1 c2501o1);

    boolean d();

    default C2557u4 e(C2590y1 c2590y1) {
        return new C2557u4(new Rg.f(2, null, 3));
    }
}

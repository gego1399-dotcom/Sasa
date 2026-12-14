package com.oppwa.mobile.connect.payment.processor.affirm;

import java.util.Map;
import java.util.function.Predicate;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39760a;

    public /* synthetic */ g(int i10) {
        this.f39760a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean b7;
        boolean a2;
        boolean a10;
        boolean b8;
        switch (this.f39760a) {
            case 0:
                b7 = a.b((String) obj);
                return b7;
            case 1:
                a2 = a.a((Double) obj);
                return a2;
            case 2:
                a10 = a.a((Map) obj);
                return a10;
            default:
                b8 = AffirmViewModel.b((String) obj);
                return b8;
        }
    }
}

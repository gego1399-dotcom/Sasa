package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.meta.MbWayConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentType;
import java.util.function.Supplier;

/* loaded from: classes4.dex */
public final /* synthetic */ class p0 implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39214b;

    public /* synthetic */ p0(int i10, Object obj) {
        this.f39213a = i10;
        this.f39214b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        String a2;
        MbWayConfig j10;
        switch (this.f39213a) {
            case 0:
                a2 = c0.a((UiComponentType) this.f39214b);
                return a2;
            default:
                j10 = ((MBWayPaymentInfoFragment) this.f39214b).j();
                return j10;
        }
    }
}

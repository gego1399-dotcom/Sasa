package com.oppwa.mobile.connect.checkout.meta;

import android.os.Bundle;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39368a;

    public /* synthetic */ f(int i10) {
        this.f39368a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Integer a2;
        LinkedHashSet a10;
        switch (this.f39368a) {
            case 0:
                a2 = a.a((List) obj);
                return a2;
            case 1:
                return Integer.valueOf(((CheckoutPaymentBrandConfig) obj).hashCode());
            case 2:
                return Integer.valueOf(((String) obj).hashCode());
            case 3:
                a10 = CheckoutSettings.a((String[]) obj);
                return a10;
            case 4:
                return Integer.valueOf(((AfterpayPacificConfig) obj).hashCode());
            default:
                return Integer.valueOf(Utils.bundleHashCode((Bundle) obj));
        }
    }
}

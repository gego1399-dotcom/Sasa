package com.oppwa.mobile.connect.payment;

import com.oppwa.mobile.connect.payment.BrandsValidation;
import java.util.function.BinaryOperator;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        BrandInfo a2;
        a2 = BrandsValidation.Filter.a((BrandInfo) obj, (BrandInfo) obj2);
        return a2;
    }
}

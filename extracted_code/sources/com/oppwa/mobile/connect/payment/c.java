package com.oppwa.mobile.connect.payment;

import android.os.Bundle;
import com.oppwa.mobile.connect.utils.ParcelUtils;
import java.util.Map;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39703a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f39704b;

    public /* synthetic */ c(int i10, Map map) {
        this.f39703a = i10;
        this.f39704b = map;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Bundle b7;
        Bundle c2;
        Bundle a2;
        switch (this.f39703a) {
            case 0:
                return (BrandInfo) this.f39704b.get((String) obj);
            case 1:
                b7 = ParcelUtils.b(this.f39704b, (Map) obj);
                return b7;
            case 2:
                c2 = ParcelUtils.c(this.f39704b, (Map) obj);
                return c2;
            default:
                a2 = ParcelUtils.a(this.f39704b, (Map) obj);
                return a2;
        }
    }
}

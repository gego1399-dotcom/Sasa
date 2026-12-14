package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.checkout.meta.WpwlOptions;
import java.util.Map;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class s0 implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f39241b;

    public /* synthetic */ s0(String str, int i10) {
        this.f39240a = i10;
        this.f39241b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Boolean b7;
        WpwlOptions a2;
        switch (this.f39240a) {
            case 0:
                b7 = C2714y.b(this.f39241b, (Map) obj);
                return b7;
            default:
                a2 = BaseActivity.a(this.f39241b, (Map) obj);
                return a2;
        }
    }
}

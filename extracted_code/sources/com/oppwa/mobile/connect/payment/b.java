package com.oppwa.mobile.connect.payment;

import com.oppwa.mobile.connect.utils.Logger;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39684a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f39685b;

    public /* synthetic */ b(String str, int i10) {
        this.f39684a = i10;
        this.f39685b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Pattern a2;
        Pattern b7;
        String b8;
        switch (this.f39684a) {
            case 0:
                a2 = BrandsValidation.a(this.f39685b, (Map) obj);
                return a2;
            case 1:
                b7 = BrandsValidation.b(this.f39685b, (Map) obj);
                return b7;
            default:
                b8 = Logger.b(this.f39685b, (String) obj);
                return b8;
        }
    }
}

package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.ThreeDS2Info;
import com.oppwa.mobile.connect.provider.model.response.transaction.DefaultTransactionResponse;
import com.oppwa.mobile.connect.provider.model.response.transaction.Redirect;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39882a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f39883b;

    public /* synthetic */ l(a aVar, int i10) {
        this.f39882a = i10;
        this.f39883b = aVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Type a2;
        String a10;
        ThreeDS2Info a11;
        String a12;
        switch (this.f39882a) {
            case 0:
                a2 = this.f39883b.a((Class<?>) obj);
                return a2;
            case 1:
                a10 = ((d) this.f39883b).a((List<Redirect.Parameter>) obj);
                return a10;
            case 2:
                a11 = ((f) this.f39883b).a((DefaultTransactionResponse.AdditionalAttributes) obj);
                return a11;
            default:
                a12 = ((h) this.f39883b).a((Redirect) obj);
                return a12;
        }
    }
}

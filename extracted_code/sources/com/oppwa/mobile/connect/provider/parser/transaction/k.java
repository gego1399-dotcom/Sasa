package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.ThreeDS2Info;
import com.oppwa.mobile.connect.provider.model.response.transaction.KlarnaTransactionResponse;
import com.oppwa.mobile.connect.provider.model.response.transaction.Redirect;
import java.lang.reflect.Type;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39881a;

    public /* synthetic */ k(int i10) {
        this.f39881a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Type b7;
        switch (this.f39881a) {
            case 0:
                b7 = a.b((Type[]) obj);
                return b7;
            case 1:
                return ((Redirect.Parameter) obj).getValue();
            case 2:
                return ((Redirect) obj).getParameters();
            case 3:
                return ((Redirect) obj).getShortUrl();
            case 4:
                return ThreeDS2Info.AuthStatus.fromString((String) obj);
            default:
                return ((KlarnaTransactionResponse.AdditionalAttributes) obj).getConnectorId();
        }
    }
}

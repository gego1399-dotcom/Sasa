package com.oppwa.mobile.connect.provider.threeds.v2;

import com.nsoftware.ipworks3ds.sdk.AuthenticationRequestParameters;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((AuthenticationRequestParameters) obj).getSDKTransactionID();
    }
}

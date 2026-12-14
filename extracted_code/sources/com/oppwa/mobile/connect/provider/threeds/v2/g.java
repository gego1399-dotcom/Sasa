package com.oppwa.mobile.connect.provider.threeds.v2;

import com.nsoftware.ipworks3ds.sdk.Transaction;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((Transaction) obj).close();
    }
}

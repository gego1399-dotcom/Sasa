package com.oppwa.mobile.connect.payment.processor.affirm;

import com.oppwa.mobile.connect.utils.Logger;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Logger.setCurrentCheckoutId((String) obj);
    }
}

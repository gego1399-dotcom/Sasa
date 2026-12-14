package com.oppwa.mobile.connect.provider;

import com.oppwa.mobile.connect.provider.threeds.v2.ThreeDS2TransactionManager;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39857a;

    public /* synthetic */ g(int i10) {
        this.f39857a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39857a) {
            case 0:
                Logger.setLogLevel((Logger.LogLevel) obj);
                break;
            case 1:
                ((ThreeDS2TransactionManager) obj).cleanUp();
                break;
            default:
                Logger.info("ThreeDS2", (String) obj);
                break;
        }
    }
}

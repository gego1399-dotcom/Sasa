package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import com.iovation.mobile.android.FraudForceConfiguration;
import com.iovation.mobile.android.FraudForceManager;
import com.oppwa.mobile.connect.utils.Logger;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2705o {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39207a;

    @FunctionalInterface
    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.o$a */
    public interface a {
        void a(String str);
    }

    public C2705o(Context context) {
        this.f39207a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(a aVar) {
        try {
            try {
                FraudForceManager fraudForceManager = FraudForceManager.INSTANCE;
                fraudForceManager.initialize(a(), this.f39207a);
                fraudForceManager.refresh(this.f39207a);
                aVar.a(fraudForceManager.getBlackbox(this.f39207a));
            } finally {
                aVar.a(null);
            }
        } catch (Error | Exception e10) {
            Logger.error(e10);
        }
    }

    public void a(a aVar) {
        new Thread(new m0(1, this, aVar)).start();
    }

    public FraudForceConfiguration a() {
        return new FraudForceConfiguration.Builder().build();
    }
}

package com.pairip.application;

import android.content.Context;
import com.pairip.licensecheck.LicenseClient;
import com.talabat.TalabatApplication;

/* loaded from: classes.dex */
public class Application extends TalabatApplication {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}

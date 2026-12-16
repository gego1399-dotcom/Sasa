package com.pairip.application;

import android.content.Context;
import com.pairip.licensecheck.LicenseClient;
import com.sanad.SanadApplication;

/* loaded from: classes.dex */
public class Application extends SanadApplication {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}

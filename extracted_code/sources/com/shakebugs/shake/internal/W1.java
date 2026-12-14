package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeGlobalReportConfiguration;

/* loaded from: classes4.dex */
public final class W1 extends ShakeGlobalReportConfiguration {
    @Override // com.shakebugs.shake.ShakeGlobalReportConfiguration
    public final void onGlobalConfigurationChanged() {
        b8 M8 = t7.M();
        if (M8 != null) {
            M8.a();
        }
        C2801w c2 = t7.c();
        if (c2 != null) {
            c2.a();
        }
    }

    @Override // com.shakebugs.shake.ShakeGlobalReportConfiguration
    public final void onScreenRecordingConfigurationChanged() {
        a7 F5 = t7.F();
        if (F5 != null) {
            if (isAutoVideoRecording()) {
                F5.c();
            } else {
                F5.a((z6) null);
            }
        }
    }

    @Override // com.shakebugs.shake.ShakeGlobalReportConfiguration
    public final void onShakeThresholdConfigurationChanged(int i10) {
        b8 M8 = t7.M();
        if (M8 != null) {
            M8.a(i10);
        }
    }
}

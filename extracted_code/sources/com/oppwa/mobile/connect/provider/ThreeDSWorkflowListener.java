package com.oppwa.mobile.connect.provider;

import android.app.Activity;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;

/* loaded from: classes.dex */
public interface ThreeDSWorkflowListener {
    Activity onThreeDSChallengeRequired();

    default ThreeDSConfig onThreeDSConfigRequired() {
        return new ThreeDSConfig.Builder().build();
    }
}

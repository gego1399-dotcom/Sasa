package com.oppwa.mobile.connect.utils;

/* loaded from: classes4.dex */
public enum FeatureSwitch {
    DEFAULT_UI_COMPONENTS(false),
    THREEDS_FALLBACK(false);


    /* renamed from: a, reason: collision with root package name */
    private final boolean f39937a;

    FeatureSwitch(boolean z5) {
        this.f39937a = z5;
    }

    public static boolean isActivated(FeatureSwitch featureSwitch) {
        return featureSwitch.f39937a;
    }
}

package com.deliveryhero.adtechsdk.data.data_source;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/SettingsDataSource;", "", "_settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;)V", "settings", "getSettings", "()Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "updateSettings", "", "updateSettings$adtechsdk_core_release", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SettingsDataSource {
    private AdtechSDKSettings _settings;

    public SettingsDataSource(AdtechSDKSettings _settings) {
        Intrinsics.d(_settings, "_settings");
        this._settings = _settings;
    }

    /* renamed from: getSettings, reason: from getter */
    public final AdtechSDKSettings get_settings() {
        return this._settings;
    }

    public final void updateSettings$adtechsdk_core_release(AdtechSDKSettings settings) {
        Intrinsics.d(settings, "settings");
        this._settings = settings;
    }
}

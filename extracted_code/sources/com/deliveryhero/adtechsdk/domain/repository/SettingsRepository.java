package com.deliveryhero.adtechsdk.domain.repository;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/repository/SettingsRepository;", "", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "getSettings", "()Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "updateSettings", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface SettingsRepository {
    AdtechSDKSettings getSettings();

    void updateSettings(AdtechSDKSettings settings);
}

package com.deliveryhero.adtechsdk.data.repository;

import com.deliveryhero.adtechsdk.data.data_source.SettingsDataSource;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.repository.SettingsRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/SettingsRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/SettingsRepository;", "settingsDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/SettingsDataSource;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/SettingsDataSource;)V", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "getSettings", "()Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "updateSettings", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SettingsRepositoryImpl implements SettingsRepository {
    private final SettingsDataSource settingsDataSource;

    public SettingsRepositoryImpl(SettingsDataSource settingsDataSource) {
        Intrinsics.d(settingsDataSource, "settingsDataSource");
        this.settingsDataSource = settingsDataSource;
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.SettingsRepository
    public AdtechSDKSettings getSettings() {
        return this.settingsDataSource.get_settings();
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.SettingsRepository
    public void updateSettings(AdtechSDKSettings settings) {
        Intrinsics.d(settings, "settings");
        this.settingsDataSource.updateSettings$adtechsdk_core_release(settings);
    }
}

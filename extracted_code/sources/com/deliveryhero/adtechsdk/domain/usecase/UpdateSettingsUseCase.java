package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.repository.SettingsRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/UpdateSettingsUseCase;", "", "settingsRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/SettingsRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/SettingsRepository;)V", "invoke", "", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class UpdateSettingsUseCase {
    private final SettingsRepository settingsRepository;

    public UpdateSettingsUseCase(SettingsRepository settingsRepository) {
        Intrinsics.d(settingsRepository, "settingsRepository");
        this.settingsRepository = settingsRepository;
    }

    public final void invoke(AdtechSDKSettings settings) {
        Intrinsics.d(settings, "settings");
        this.settingsRepository.updateSettings(settings);
    }
}

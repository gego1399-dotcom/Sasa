package com.deliveryhero.adtechsdk.data.repository;

import com.deliveryhero.adtechsdk.BuildConfig;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.sentry.SentryEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J$\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J,\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/LoggingRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "<init>", "(Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;)V", "baseExtras", "", "", "debug", "", "message", "extras", "info", UiComponentContainer.RESULT_ERROR, "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "isUnexpectedError", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoggingRepositoryImpl implements LoggingRepository {
    private final Map<String, String> baseExtras;
    private final AdtechSDKLogger logger;

    public LoggingRepositoryImpl(AdtechSDKLogger logger) {
        Intrinsics.d(logger, "logger");
        this.logger = logger;
        this.baseExtras = z.m(new Pair(HianalyticsBaseData.SDK_VERSION, BuildConfig.SDK_VERSION));
    }

    private final boolean isUnexpectedError(AdtechSDKError error) {
        return ((error instanceof AdtechSDKError.NetworkTransportError) || (error instanceof AdtechSDKError.OperationCancelledError)) ? false : true;
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.LoggingRepository
    public void debug(String message, Map<String, String> extras) {
        Intrinsics.d(message, "message");
        Intrinsics.d(extras, "extras");
        this.logger.debug(message, extras);
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.LoggingRepository
    public void error(String message, AdtechSDKError error, Map<String, String> extras) {
        Intrinsics.d(message, "message");
        Intrinsics.d(error, "error");
        Intrinsics.d(extras, "extras");
        if (isUnexpectedError(error)) {
            this.logger.error(message, error.getThrowable(), y.t(this.baseExtras, extras));
            return;
        }
        this.logger.debug(message + ": " + error.getMessage(), extras);
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.LoggingRepository
    public void info(String message, Map<String, String> extras) {
        Intrinsics.d(message, "message");
        Intrinsics.d(extras, "extras");
        this.logger.info(message, y.t(this.baseExtras, extras));
    }
}

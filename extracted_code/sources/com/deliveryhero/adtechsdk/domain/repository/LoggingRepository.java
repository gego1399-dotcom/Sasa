package com.deliveryhero.adtechsdk.domain.repository;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.t;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H&J&\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H&J.\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "", "debug", "", "message", "", "extras", "", "info", UiComponentContainer.RESULT_ERROR, "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface LoggingRepository {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void debug$default(LoggingRepository loggingRepository, String str, Map map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
            }
            if ((i10 & 2) != 0) {
                map = t.f50853a;
            }
            loggingRepository.debug(str, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void error$default(LoggingRepository loggingRepository, String str, AdtechSDKError adtechSDKError, Map map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
            }
            if ((i10 & 4) != 0) {
                map = t.f50853a;
            }
            loggingRepository.error(str, adtechSDKError, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void info$default(LoggingRepository loggingRepository, String str, Map map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
            }
            if ((i10 & 2) != 0) {
                map = t.f50853a;
            }
            loggingRepository.info(str, map);
        }
    }

    void debug(String message, Map<String, String> extras);

    void error(String message, AdtechSDKError error, Map<String, String> extras);

    void info(String message, Map<String, String> extras);
}

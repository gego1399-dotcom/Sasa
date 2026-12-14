package com.deliveryhero.adtechsdk.domain.repository;

import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/repository/OpenMeasurementRepository;", "", "createSession", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "creative", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "createWhenMainLooperIsIdle", "", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface OpenMeasurementRepository {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object createSession$default(OpenMeasurementRepository openMeasurementRepository, Creative creative, AdtechSDKSettings adtechSDKSettings, boolean z5, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSession");
            }
            if ((i10 & 4) != 0) {
                z5 = false;
            }
            return openMeasurementRepository.createSession(creative, adtechSDKSettings, z5, continuation);
        }
    }

    Object createSession(Creative creative, AdtechSDKSettings adtechSDKSettings, boolean z5, Continuation<? super AdtechResult<OpenMeasurementSession>> continuation);
}

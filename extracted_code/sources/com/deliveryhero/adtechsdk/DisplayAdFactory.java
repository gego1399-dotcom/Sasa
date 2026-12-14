package com.deliveryhero.adtechsdk;

import com.deliveryhero.adtechsdk.di.Services;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import com.deliveryhero.adtechsdk.tracker.DisplayAdTracker;
import com.deliveryhero.adtechsdk.tracker.InternalAdTracker;
import com.deliveryhero.adtechsdk.tracker.ViewabilityTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/deliveryhero/adtechsdk/DisplayAdFactory;", "", "services", "Lcom/deliveryhero/adtechsdk/di/Services;", "<init>", "(Lcom/deliveryhero/adtechsdk/di/Services;)V", "create", "Lcom/deliveryhero/adtechsdk/DisplayAdImpl;", "session", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DisplayAdFactory {
    private final Services services;

    public DisplayAdFactory(Services services) {
        Intrinsics.d(services, "services");
        this.services = services;
    }

    public final DisplayAdImpl create(OpenMeasurementSession session) {
        Intrinsics.d(session, "session");
        return new DisplayAdImpl(session, new FriendlyObstructionsHandler(session, this.services.getGetFriendlyObstructionsUseCase$adtechsdk_core_release(), this.services.getLoggingRepository$adtechsdk_core_release()), new DisplayAdTracker(new InternalAdTracker(session.getCreative(), this.services.getSdkScope$adtechsdk_core_release(), this.services.getGetSettingsUseCase$adtechsdk_core_release(), this.services.getFireTrackingUseCase$adtechsdk_core_release(), this.services.getSendDebuggerMessageUseCase$adtechsdk_core_release()), new ViewabilityTracker(session), session.getAdEvents(), session.getMediaEvents(), this.services.getLoggingRepository$adtechsdk_core_release()));
    }
}

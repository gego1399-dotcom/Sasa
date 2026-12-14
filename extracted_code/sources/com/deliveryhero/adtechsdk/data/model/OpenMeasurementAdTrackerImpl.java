package com.deliveryhero.adtechsdk.data.model;

import Kf.a;
import Kf.i;
import Kf.l;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementAdTracker;
import com.google.android.gms.internal.auth.AbstractC2083t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/OpenMeasurementAdTrackerImpl;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "LKf/a;", "adEvents", "<init>", "(LKf/a;)V", "", "trackLoaded", "()V", "trackImpression", "LKf/a;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenMeasurementAdTrackerImpl implements OpenMeasurementAdTracker {
    private final a adEvents;

    public OpenMeasurementAdTrackerImpl(a adEvents) {
        Intrinsics.d(adEvents, "adEvents");
        this.adEvents = adEvents;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementAdTracker
    public void trackImpression() {
        a aVar = this.adEvents;
        AbstractC2083t.k(aVar.f9179a);
        l lVar = aVar.f9179a;
        if (i.NATIVE != lVar.f9221b.f9180a) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        if (!lVar.f9225f || lVar.f9226g) {
            try {
                lVar.c();
            } catch (Exception unused) {
            }
        }
        l lVar2 = aVar.f9179a;
        if (!lVar2.f9225f || lVar2.f9226g) {
            return;
        }
        if (lVar2.f9228i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
        Vf.a aVar2 = lVar2.f9224e;
        Ol.l.h(aVar2.f17040d, "publishImpressionEvent", aVar2.f17037a);
        lVar2.f9228i = true;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementAdTracker
    public void trackLoaded() {
        a aVar = this.adEvents;
        AbstractC2083t.e(aVar.f9179a);
        l lVar = aVar.f9179a;
        if (i.NATIVE != lVar.f9221b.f9180a) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        if (lVar.f9229j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
        Vf.a aVar2 = lVar.f9224e;
        Ol.l.h(aVar2.f17040d, "publishLoadedEvent", null, aVar2.f17037a);
        lVar.f9229j = true;
    }
}

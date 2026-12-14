package com.deliveryhero.adtechsdk.data.model;

import G6.g;
import Kf.l;
import Lf.a;
import Lf.b;
import Wf.c;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/OpenMeasurementMediaTrackerImpl;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "LLf/b;", "mediaEvents", "<init>", "(LLf/b;)V", "", Param.DURATION, "volume", "", "trackStart", "(FF)V", "trackFirstQuartile", "()V", "trackMidpoint", "trackThirdQuartile", "trackComplete", "trackClick", "trackPause", "trackResume", "trackBufferPause", "trackBufferResume", "trackSkipped", "trackVolumeChange", "(F)V", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "mode", "trackPresentationModeChange", "(Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)V", "LLf/b;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenMeasurementMediaTrackerImpl implements OpenMeasurementMediaTracker {
    private final b mediaEvents;

    public OpenMeasurementMediaTrackerImpl(b mediaEvents) {
        Intrinsics.d(mediaEvents, "mediaEvents");
        this.mediaEvents = mediaEvents;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackBufferPause() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("bufferStart", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackBufferResume() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("bufferFinish", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackClick() {
        b bVar = this.mediaEvents;
        bVar.getClass();
        l lVar = bVar.f9832a;
        AbstractC2083t.e(lVar);
        JSONObject jSONObject = new JSONObject();
        c.b("interactionType", a.CLICK, jSONObject);
        lVar.f9224e.d("adUserInteraction", jSONObject);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackComplete() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("complete", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackFirstQuartile() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("firstQuartile", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackMidpoint() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("midpoint", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackPause() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("pause", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackPresentationModeChange(PresentationMode mode) {
        Intrinsics.d(mode, "mode");
        b bVar = this.mediaEvents;
        Lf.c oMPlayerState = OpenMeasurementMediaTrackerImplKt.toOMPlayerState(mode);
        bVar.getClass();
        AbstractC2083t.h(oMPlayerState, "PlayerState is null");
        l lVar = bVar.f9832a;
        AbstractC2083t.e(lVar);
        JSONObject jSONObject = new JSONObject();
        c.b("state", oMPlayerState, jSONObject);
        lVar.f9224e.d("playerStateChange", jSONObject);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackResume() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("resume", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackSkipped() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("skipped", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackStart(float duration, float volume) {
        l lVar = this.mediaEvents.f9832a;
        if (duration <= BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
        if (volume < BitmapDescriptorFactory.HUE_RED || volume > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
        AbstractC2083t.e(lVar);
        JSONObject jSONObject = new JSONObject();
        c.b(Param.DURATION, Float.valueOf(duration), jSONObject);
        c.b("mediaPlayerVolume", Float.valueOf(volume), jSONObject);
        c.b("deviceVolume", Float.valueOf(g.b().f5569a), jSONObject);
        lVar.f9224e.d("start", jSONObject);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackThirdQuartile() {
        l lVar = this.mediaEvents.f9832a;
        AbstractC2083t.e(lVar);
        lVar.f9224e.d("thirdQuartile", null);
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker
    public void trackVolumeChange(float volume) {
        b bVar = this.mediaEvents;
        bVar.getClass();
        if (volume < BitmapDescriptorFactory.HUE_RED || volume > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
        l lVar = bVar.f9832a;
        AbstractC2083t.e(lVar);
        JSONObject jSONObject = new JSONObject();
        c.b("mediaPlayerVolume", Float.valueOf(volume), jSONObject);
        c.b("deviceVolume", Float.valueOf(g.b().f5569a), jSONObject);
        lVar.f9224e.d("volumeChange", jSONObject);
    }
}

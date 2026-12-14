package com.deliveryhero.adtechsdk.domain.model;

import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "", "trackStart", "", Param.DURATION, "", "volume", "trackFirstQuartile", "trackMidpoint", "trackThirdQuartile", "trackComplete", "trackClick", "trackPause", "trackResume", "trackBufferPause", "trackBufferResume", "trackSkipped", "trackVolumeChange", "trackPresentationModeChange", "mode", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface OpenMeasurementMediaTracker {
    void trackBufferPause();

    void trackBufferResume();

    void trackClick();

    void trackComplete();

    void trackFirstQuartile();

    void trackMidpoint();

    void trackPause();

    void trackPresentationModeChange(PresentationMode mode);

    void trackResume();

    void trackSkipped();

    void trackStart(float duration, float volume);

    void trackThirdQuartile();

    void trackVolumeChange(float volume);
}

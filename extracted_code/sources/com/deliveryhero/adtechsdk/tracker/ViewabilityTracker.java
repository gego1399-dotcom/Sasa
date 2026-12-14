package com.deliveryhero.adtechsdk.tracker;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\u0011J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/adtechsdk/tracker/ViewabilityTracker;", "", "openMeasurementSession", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;)V", "normalModeViewRef", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "presentationMode", "getPresentationMode", "()Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "setPresentationMode", "(Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)V", "startTracking", "", "view", "mode", "stopTracking", "stopTrackingActiveView", "updateSession", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ViewabilityTracker {
    private WeakReference<View> normalModeViewRef;
    private final OpenMeasurementSession openMeasurementSession;
    private PresentationMode presentationMode;

    public ViewabilityTracker(OpenMeasurementSession openMeasurementSession) {
        Intrinsics.d(openMeasurementSession, "openMeasurementSession");
        this.openMeasurementSession = openMeasurementSession;
        this.presentationMode = PresentationMode.NORMAL;
    }

    private final void stopTrackingActiveView() {
        WeakReference<View> weakReference = this.normalModeViewRef;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.presentationMode != PresentationMode.FULLSCREEN) {
            stopTracking();
        } else {
            updateSession(view, PresentationMode.NORMAL);
            this.normalModeViewRef = null;
        }
    }

    private final void updateSession(View view, PresentationMode mode) {
        this.openMeasurementSession.startTrackingViewability(view);
        setPresentationMode(mode);
    }

    public final PresentationMode getPresentationMode() {
        return this.presentationMode;
    }

    public final void setPresentationMode(PresentationMode value) {
        Intrinsics.d(value, "value");
        if (value != this.presentationMode) {
            this.presentationMode = value;
            this.openMeasurementSession.getMediaEvents().trackPresentationModeChange(value);
        }
    }

    public final void startTracking(View view, PresentationMode mode) {
        Intrinsics.d(view, "view");
        Intrinsics.d(mode, "mode");
        PresentationMode presentationMode = this.presentationMode;
        PresentationMode presentationMode2 = PresentationMode.NORMAL;
        if (presentationMode == presentationMode2 && mode == PresentationMode.FULLSCREEN) {
            View adView = this.openMeasurementSession.getAdView();
            this.normalModeViewRef = adView != null ? new WeakReference<>(adView) : null;
            updateSession(view, mode);
        } else if (presentationMode == PresentationMode.FULLSCREEN && mode == presentationMode2) {
            this.normalModeViewRef = new WeakReference<>(view);
        } else {
            updateSession(view, mode);
        }
    }

    public final void stopTracking(View view) {
        Intrinsics.d(view, "view");
        if (this.openMeasurementSession.getAdView() == view) {
            stopTrackingActiveView();
            return;
        }
        WeakReference<View> weakReference = this.normalModeViewRef;
        if ((weakReference != null ? weakReference.get() : null) == view) {
            this.normalModeViewRef = null;
        }
    }

    public final void stopTracking() {
        this.openMeasurementSession.stopTrackingViewability();
        setPresentationMode(PresentationMode.NORMAL);
        this.normalModeViewRef = null;
    }
}

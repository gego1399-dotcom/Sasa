package com.deliveryhero.adtechsdk.presentation;

import android.view.View;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020\u001dJ\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0005H\u0002J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0002J\u001c\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u00162\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0007H\u0002R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/DisplayAdViewState;", "", "displayAd", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "isViewabilityTrackingEnabled", "", "presentationMode", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "<init>", "(Lcom/deliveryhero/adtechsdk/DisplayAd;ZLcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "()Z", "setViewabilityTrackingEnabled", "(Z)V", "getDisplayAd", "()Lcom/deliveryhero/adtechsdk/DisplayAd;", "setDisplayAd", "(Lcom/deliveryhero/adtechsdk/DisplayAd;)V", "getPresentationMode", "()Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "setPresentationMode", "(Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)V", "Landroid/view/View;", "adView", "getAdView", "()Landroid/view/View;", "setAdView", "(Landroid/view/View;)V", "onStart", "", "onStop", "onDispose", "onIsViewabilityTrackingEnabledChanged", "newValue", "onDisplayAdChanged", "oldAd", "newAd", "onAdViewChanged", "oldView", "newView", "onPresentationModeChanged", "adtechsdk-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DisplayAdViewState {
    public static final int $stable = 8;
    private View adView;
    private DisplayAd displayAd;
    private boolean isViewabilityTrackingEnabled;
    private PresentationMode presentationMode;

    public DisplayAdViewState(DisplayAd displayAd, boolean z5, PresentationMode presentationMode) {
        Intrinsics.d(displayAd, "displayAd");
        Intrinsics.d(presentationMode, "presentationMode");
        this.isViewabilityTrackingEnabled = z5;
        this.displayAd = displayAd;
        this.presentationMode = presentationMode;
    }

    private final void onAdViewChanged(View oldView, View newView) {
        if (this.isViewabilityTrackingEnabled) {
            if (oldView != null) {
                this.displayAd.stopTrackingViewability(oldView);
            }
            if (newView != null) {
                this.displayAd.startTrackingViewability(newView, this.presentationMode);
            }
        }
    }

    private final void onDisplayAdChanged(DisplayAd oldAd, DisplayAd newAd) {
        if (this.isViewabilityTrackingEnabled) {
            View view = this.adView;
            if (view != null) {
                oldAd.stopTrackingViewability(view);
            }
            View view2 = this.adView;
            if (view2 != null) {
                newAd.startTrackingViewability(view2, this.presentationMode);
            }
        }
    }

    private final void onIsViewabilityTrackingEnabledChanged(boolean newValue) {
        if (newValue) {
            View view = this.adView;
            if (view != null) {
                this.displayAd.startTrackingViewability(view, this.presentationMode);
                return;
            }
            return;
        }
        if (newValue) {
            throw new NoWhenBranchMatchedException();
        }
        View view2 = this.adView;
        if (view2 != null) {
            this.displayAd.stopTrackingViewability(view2);
        }
    }

    private final void onPresentationModeChanged(PresentationMode newValue) {
        View view;
        if (!this.isViewabilityTrackingEnabled || (view = this.adView) == null) {
            return;
        }
        this.displayAd.startTrackingViewability(view, newValue);
    }

    public final View getAdView() {
        return this.adView;
    }

    public final DisplayAd getDisplayAd() {
        return this.displayAd;
    }

    public final PresentationMode getPresentationMode() {
        return this.presentationMode;
    }

    /* renamed from: isViewabilityTrackingEnabled, reason: from getter */
    public final boolean getIsViewabilityTrackingEnabled() {
        return this.isViewabilityTrackingEnabled;
    }

    public final void onDispose() {
        View view = this.adView;
        if (view != null) {
            this.displayAd.stopTrackingViewability(view);
        }
    }

    public final void onStart() {
        View view;
        if (!this.isViewabilityTrackingEnabled || (view = this.adView) == null) {
            return;
        }
        this.displayAd.startTrackingViewability(view, this.presentationMode);
    }

    public final void onStop() {
        View view = this.adView;
        if (view != null) {
            this.displayAd.stopTrackingViewability(view);
        }
    }

    public final void setAdView(View view) {
        if (Intrinsics.areEqual(view, this.adView)) {
            return;
        }
        onAdViewChanged(this.adView, view);
        this.adView = view;
    }

    public final void setDisplayAd(DisplayAd value) {
        Intrinsics.d(value, "value");
        if (Intrinsics.areEqual(value, this.displayAd)) {
            return;
        }
        onDisplayAdChanged(this.displayAd, value);
        this.displayAd = value;
    }

    public final void setPresentationMode(PresentationMode value) {
        Intrinsics.d(value, "value");
        if (value != this.presentationMode) {
            onPresentationModeChanged(value);
            this.presentationMode = value;
        }
    }

    public final void setViewabilityTrackingEnabled(boolean z5) {
        if (this.isViewabilityTrackingEnabled != z5) {
            onIsViewabilityTrackingEnabledChanged(z5);
            this.isViewabilityTrackingEnabled = z5;
        }
    }
}

package com.deliveryhero.adtechsdk.presentation;

import Q0.InterfaceC0716w;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0003R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdObstructionState;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/deliveryhero/adtechsdk/presentation/AdObstructionRepresentativeView;", "createObstructionView", "(Landroid/content/Context;)Lcom/deliveryhero/adtechsdk/presentation/AdObstructionRepresentativeView;", "Landroid/view/ViewGroup;", "getRootViewGroup", "(Landroid/content/Context;)Landroid/view/ViewGroup;", "LQ0/w;", "layoutCoordinates", "", "onObstructionPositionChanged", "(LQ0/w;)V", "", "showDebugView", SystemEvent.STATE_FOREGROUND, "(Landroid/content/Context;Z)V", "onDispose", "representativeView", "Lcom/deliveryhero/adtechsdk/presentation/AdObstructionRepresentativeView;", "getRepresentativeView", "()Lcom/deliveryhero/adtechsdk/presentation/AdObstructionRepresentativeView;", "setRepresentativeView", "(Lcom/deliveryhero/adtechsdk/presentation/AdObstructionRepresentativeView;)V", "adtechsdk-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdObstructionState {
    public static final int $stable = 8;
    private AdObstructionRepresentativeView representativeView;

    private final AdObstructionRepresentativeView createObstructionView(Context context) {
        ViewGroup rootViewGroup = getRootViewGroup(context);
        if (rootViewGroup == null) {
            return null;
        }
        AdObstructionRepresentativeView adObstructionRepresentativeView = new AdObstructionRepresentativeView(context);
        rootViewGroup.addView(adObstructionRepresentativeView);
        return adObstructionRepresentativeView;
    }

    private final ViewGroup getRootViewGroup(Context context) {
        if (context instanceof Activity) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            if (decorView instanceof ViewGroup) {
                return (ViewGroup) decorView;
            }
        }
        return null;
    }

    public final AdObstructionRepresentativeView getRepresentativeView() {
        return this.representativeView;
    }

    public final void onDispose() {
        AdObstructionRepresentativeView adObstructionRepresentativeView = this.representativeView;
        if (adObstructionRepresentativeView != null) {
            adObstructionRepresentativeView.dispose();
        }
        this.representativeView = null;
    }

    public final void onObstructionPositionChanged(InterfaceC0716w layoutCoordinates) {
        Intrinsics.d(layoutCoordinates, "layoutCoordinates");
        AdObstructionRepresentativeView adObstructionRepresentativeView = this.representativeView;
        if (adObstructionRepresentativeView != null) {
            adObstructionRepresentativeView.updateLayout(layoutCoordinates);
        }
    }

    public final void onResume(Context context, boolean showDebugView) {
        Intrinsics.d(context, "context");
        if (this.representativeView == null) {
            this.representativeView = createObstructionView(context);
        }
        AdObstructionRepresentativeView adObstructionRepresentativeView = this.representativeView;
        if (adObstructionRepresentativeView != null) {
            adObstructionRepresentativeView.setShowDebugView(showDebugView);
        }
    }

    public final void setRepresentativeView(AdObstructionRepresentativeView adObstructionRepresentativeView) {
        this.representativeView = adObstructionRepresentativeView;
    }
}

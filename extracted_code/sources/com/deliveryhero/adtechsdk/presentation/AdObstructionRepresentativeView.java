package com.deliveryhero.adtechsdk.presentation;

import Q0.InterfaceC0716w;
import Q0.j0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.deliveryhero.adtechsdk.compose.R;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdObstructionRepresentativeView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lz0/c;", Param.BOUNDS, "", "didLayoutChange", "(Lz0/c;)Z", "LQ0/w;", "layoutCoordinates", "", "updateLayout", "(LQ0/w;)V", "dispose", "()V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "showDebugView", "Z", "getShowDebugView", "()Z", "setShowDebugView", "(Z)V", "adtechsdk-compose_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdObstructionRepresentativeView extends View {
    public static final int $stable = 8;
    private boolean showDebugView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdObstructionRepresentativeView(Context context) {
        super(context);
        Intrinsics.d(context, "context");
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    private final boolean didLayoutChange(C5365c bounds) {
        float f6 = bounds.f58661b;
        float f10 = bounds.f58660a;
        return (f6 == getY() && f10 == getX() && ((int) (bounds.f58662c - f10)) == getLayoutParams().width && ((int) (bounds.f58663d - bounds.f58661b)) == getLayoutParams().height) ? false : true;
    }

    public final void dispose() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    public final boolean getShowDebugView() {
        return this.showDebugView;
    }

    public final void setShowDebugView(boolean z5) {
        this.showDebugView = z5;
        if (z5) {
            setBackgroundResource(R.drawable.obstruction_debug_background);
        } else {
            setBackgroundResource(0);
        }
    }

    public final void updateLayout(InterfaceC0716w layoutCoordinates) {
        Intrinsics.d(layoutCoordinates, "layoutCoordinates");
        C5365c f6 = j0.f(layoutCoordinates);
        float f10 = f6.f58660a;
        float f11 = f6.f58661b;
        if (didLayoutChange(f6)) {
            setY(f11);
            setX(f10);
            getLayoutParams().width = (int) (f6.f58662c - f10);
            getLayoutParams().height = (int) (f6.f58663d - f11);
            requestLayout();
        }
    }
}

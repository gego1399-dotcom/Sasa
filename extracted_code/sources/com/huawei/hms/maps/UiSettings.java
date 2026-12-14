package com.huawei.hms.maps;

import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.internal.IUiSettingsDelegate;
import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public class UiSettings {

    /* renamed from: a, reason: collision with root package name */
    private final IUiSettingsDelegate f34522a;

    public UiSettings(IUiSettingsDelegate iUiSettingsDelegate) {
        LogM.d("UISettings", "UISettings: ");
        this.f34522a = iUiSettingsDelegate;
    }

    public boolean isCompassEnabled() {
        try {
            return this.f34522a.isCompassEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isCompassEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isIndoorLevelPickerEnabled() {
        try {
            return this.f34522a.isIndoorLevelPickerEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isIndoorLevelPickerEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isMapToolbarEnabled() {
        try {
            return this.f34522a.isMapToolbarEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isMapToolbarEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isMyLocationButtonEnabled() {
        try {
            return this.f34522a.isMyLocationButtonEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isMyLocationButtonEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isRotateGesturesEnabled() {
        try {
            return this.f34522a.isRotateGesturesEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isRotateGesturesEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isScrollGesturesEnabled() {
        try {
            return this.f34522a.isScrollGesturesEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isScrollGesturesEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isScrollGesturesEnabledDuringRotateOrZoom() {
        try {
            return this.f34522a.isScrollGesturesEnabledDuringRotateOrZoom();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isScrollGesturesEnabledDuringRotateOrZoom RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isTiltGesturesEnabled() {
        try {
            return this.f34522a.isTiltGesturesEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isTiltGesturesEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isZoomControlsEnabled() {
        try {
            return this.f34522a.isZoomControlsEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isZoomControlsEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public boolean isZoomGesturesEnabled() {
        try {
            return this.f34522a.isZoomGesturesEnabled();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isZoomGesturesEnabled RemoteException: "), "UISettings");
            return false;
        }
    }

    public void setAllGesturesEnabled(boolean z5) {
        try {
            this.f34522a.setAllGesturesEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setAllGesturesEnabled RemoteException: "), "UISettings");
        }
    }

    public void setCompassEnabled(boolean z5) {
        try {
            this.f34522a.setCompassEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setCompassEnabled RemoteException: "), "UISettings");
        }
    }

    public void setGestureScaleByMapCenter(boolean z5) {
        try {
            this.f34522a.setGestureScaleByMapCenter(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setGestureScaleByMapCenter RemoteException: "), "UISettings");
        }
    }

    public void setIndoorLevelPickerEnabled(boolean z5) {
        try {
            this.f34522a.setIndoorLevelPickerEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setIndoorLevelPickerEnabled RemoteException: "), "UISettings");
        }
    }

    public void setIndoorLevelPickerPadding(int i10, int i11, int i12, int i13) {
        try {
            this.f34522a.setIndoorLevelPickerPadding(i10, i11, i12, i13);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setIndoorLevelPickerPadding RemoteException: "), "UISettings");
        }
    }

    public void setLogoPadding(int i10, int i11, int i12, int i13) {
        try {
            this.f34522a.setLogoPadding(i10, i11, i12, i13);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setLogoPadding RemoteException: "), "UISettings");
        }
    }

    public void setLogoPosition(int i10) {
        switch (i10) {
            case 81:
            case MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START /* 8388659 */:
            case MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END /* 8388661 */:
            case MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START /* 8388691 */:
            case MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_END /* 8388693 */:
                try {
                    this.f34522a.setLogoPosition(i10);
                    break;
                } catch (RemoteException e10) {
                    AbstractC1704b.t(e10, new StringBuilder("setLogoPosition RemoteException: "), "UISettings");
                    return;
                }
        }
    }

    public void setMapToolbarEnabled(boolean z5) {
        try {
            this.f34522a.setMapToolbarEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setMyLocationButtonEnabled RemoteException: "), "UISettings");
        }
    }

    public void setMarkerClusterColor(int i10) {
        try {
            this.f34522a.setMarkerClusterColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setMarkerClusterColor RemoteException: "), "UISettings");
        }
    }

    public void setMarkerClusterIcon(BitmapDescriptor bitmapDescriptor) {
        try {
            if (bitmapDescriptor == null) {
                this.f34522a.setMarkerClusterIcon(ObjectWrapper.wrap(null));
            } else {
                this.f34522a.setMarkerClusterIcon(bitmapDescriptor.getObject());
            }
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setMarkerClusterIcon RemoteException: "), "UISettings");
        }
    }

    public void setMarkerClusterTextColor(int i10) {
        try {
            this.f34522a.setMarkerClusterTextColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setMarkerClusterColor RemoteException: "), "UISettings");
        }
    }

    public void setMyLocationButtonEnabled(boolean z5) {
        try {
            this.f34522a.setMyLocationButtonEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setMyLocationButtonEnabled RemoteException: "), "UISettings");
        }
    }

    public void setRotateGesturesEnabled(boolean z5) {
        try {
            this.f34522a.setRotateGesturesEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setRotateGesturesEnabled RemoteException: "), "UISettings");
        }
    }

    public void setScaleVisible(boolean z5) {
        try {
            this.f34522a.setScaleVisible(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setScaleVisible RemoteException: "), "UISettings");
        }
    }

    public void setScrollGesturesEnabled(boolean z5) {
        try {
            this.f34522a.setScrollGesturesEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setScrollGesturesEnabled RemoteException: "), "UISettings");
        }
    }

    public void setScrollGesturesEnabledDuringRotateOrZoom(boolean z5) {
        try {
            this.f34522a.setScrollGesturesEnabledDuringRotateOrZoom(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setScrollGesturesEnabledDuringRotateOrZoom RemoteException: "), "UISettings");
        }
    }

    public void setTiltGesturesEnabled(boolean z5) {
        try {
            this.f34522a.setTiltGesturesEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setTiltGesturesEnabled RemoteException: "), "UISettings");
        }
    }

    public void setZoomControlsEnabled(boolean z5) {
        try {
            this.f34522a.setZoomControlsEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setZoomControlsEnabled RemoteException: "), "UISettings");
        }
    }

    public void setZoomGesturesEnabled(boolean z5) {
        try {
            this.f34522a.setZoomGesturesEnabled(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setZoomGesturesEnabled RemoteException: "), "UISettings");
        }
    }
}

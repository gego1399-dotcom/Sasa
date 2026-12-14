package com.huawei.hms.maps.model;

import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.model.internal.IGroundOverlayDelegate;

/* loaded from: classes4.dex */
public final class GroundOverlay {

    /* renamed from: a, reason: collision with root package name */
    private final IGroundOverlayDelegate f34609a;

    public GroundOverlay(IGroundOverlayDelegate iGroundOverlayDelegate) {
        this.f34609a = iGroundOverlayDelegate;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GroundOverlay)) {
            return false;
        }
        try {
            return this.f34609a.equalsRemote(((GroundOverlay) obj).f34609a);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public float getBearing() {
        try {
            return this.f34609a.getBearing();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getBearing RemoteException: "), "GroundOverlay");
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public LatLngBounds getBounds() {
        try {
            return this.f34609a.getBounds();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getBounds RemoteException: "), "GroundOverlay");
            return null;
        }
    }

    public float getHeight() {
        try {
            return this.f34609a.getHeight();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getHeight RemoteException: "), "GroundOverlay");
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public String getId() {
        try {
            return this.f34609a.getId();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getId RemoteException: "), "GroundOverlay");
            return null;
        }
    }

    public LatLng getPosition() {
        try {
            return this.f34609a.getPosition();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getPosition RemoteException: "), "GroundOverlay");
            return null;
        }
    }

    public Object getTag() {
        try {
            return ObjectWrapper.unwrap(this.f34609a.getTag());
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getTag RemoteException: "), "GroundOverlay");
            return null;
        }
    }

    public float getTransparency() {
        try {
            return this.f34609a.getTransparency();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getTransparency RemoteException: "), "GroundOverlay");
            return -1.0f;
        }
    }

    public float getWidth() {
        try {
            return this.f34609a.getWidth();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getWidth RemoteException: "), "GroundOverlay");
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getZIndex() {
        try {
            return this.f34609a.getZIndex();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getZIndex RemoteException: "), "GroundOverlay");
            return -1.0f;
        }
    }

    public int hashCode() {
        try {
            return this.f34609a.hashCodeRemote();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("hashCode RemoteException: "), "GroundOverlay");
            return 0;
        }
    }

    public boolean isClickable() {
        try {
            return this.f34609a.isClickable();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isClickable RemoteException: "), "GroundOverlay");
            return false;
        }
    }

    public boolean isVisible() {
        try {
            return this.f34609a.isVisible();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isVisible RemoteException: "), "GroundOverlay");
            return true;
        }
    }

    public void remove() {
        try {
            IGroundOverlayDelegate iGroundOverlayDelegate = this.f34609a;
            if (iGroundOverlayDelegate != null) {
                iGroundOverlayDelegate.remove();
            }
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("remove RemoteException: "), "GroundOverlay");
        }
    }

    public void setBearing(float f6) {
        try {
            this.f34609a.setBearing(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setBearing RemoteException: "), "GroundOverlay");
        }
    }

    public void setClickable(boolean z5) {
        try {
            this.f34609a.setClickable(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setClickable RemoteException: "), "GroundOverlay");
        }
    }

    public void setDimensions(float f6) {
        try {
            this.f34609a.setDimension(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setDimensions RemoteException: "), "GroundOverlay");
        }
    }

    public void setImage(BitmapDescriptor bitmapDescriptor) {
        Preconditions.checkNotNull(bitmapDescriptor, "you should check image , it can not be null.");
        try {
            this.f34609a.setImage(bitmapDescriptor.getObject());
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setImage RemoteException: "), "GroundOverlay");
        }
    }

    public void setPosition(LatLng latLng) {
        try {
            this.f34609a.setPosition(latLng);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setPosition RemoteException: "), "GroundOverlay");
        }
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        try {
            this.f34609a.setPositionFromBounds(latLngBounds);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setPositionFromBounds RemoteException: "), "GroundOverlay");
        }
    }

    public void setTag(Object obj) {
        try {
            this.f34609a.setTag(ObjectWrapper.wrap(obj));
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setTag RemoteException: "), "GroundOverlay");
        }
    }

    public void setTransparency(float f6) {
        try {
            this.f34609a.setTransparency(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setTransparency RemoteException: "), "GroundOverlay");
        }
    }

    public void setVisible(boolean z5) {
        try {
            this.f34609a.setVisible(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setVisible RemoteException: "), "GroundOverlay");
        }
    }

    public void setZIndex(float f6) {
        try {
            this.f34609a.setZIndex(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setZIndex RemoteException: "), "GroundOverlay");
        }
    }

    public void setDimensions(float f6, float f10) {
        try {
            this.f34609a.setDimensions(f6, f10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setDimensions RemoteException: "), "GroundOverlay");
        }
    }
}

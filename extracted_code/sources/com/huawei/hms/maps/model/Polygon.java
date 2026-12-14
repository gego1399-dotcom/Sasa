package com.huawei.hms.maps.model;

import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.model.internal.IPolygonDelegate;
import com.huawei.hms.maps.utils.LogM;
import java.util.List;

/* loaded from: classes4.dex */
public final class Polygon {

    /* renamed from: a, reason: collision with root package name */
    private IPolygonDelegate f34675a;

    public Polygon(IPolygonDelegate iPolygonDelegate) {
        LogM.d("Polygon", "Polygon: ");
        this.f34675a = iPolygonDelegate;
    }

    public boolean equals(Object obj) {
        try {
            if (obj instanceof Polygon) {
                return this.f34675a.equalsRemote(((Polygon) obj).f34675a);
            }
            return false;
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("equals RemoteException: "), "Polygon");
            return false;
        }
    }

    public int getFillColor() {
        try {
            return this.f34675a.getFillColor();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getFillColor RemoteException: "), "Polygon");
            return 0;
        }
    }

    public List<List<LatLng>> getHoles() {
        try {
            return this.f34675a.getHoles();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getHoles RemoteException: "), "Polygon");
            return null;
        }
    }

    public String getId() {
        try {
            return this.f34675a.getId();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getId RemoteException: "), "Polygon");
            return null;
        }
    }

    public List<LatLng> getPoints() {
        try {
            return this.f34675a.getPoints();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getPoints RemoteException: "), "Polygon");
            return null;
        }
    }

    public int getStrokeColor() {
        try {
            return this.f34675a.getStrokeColor();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getStrokeColor RemoteException: "), "Polygon");
            return 0;
        }
    }

    public int getStrokeJointType() {
        try {
            return this.f34675a.getStrokeJointType();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getStrokeJointType RemoteException: "), "Polygon");
            return 0;
        }
    }

    public List<PatternItem> getStrokePattern() {
        try {
            return this.f34675a.getStrokePattern();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getStrokePattern RemoteException: "), "Polygon");
            return null;
        }
    }

    public float getStrokeWidth() {
        try {
            return this.f34675a.getStrokeWidth();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getStrokeWidth RemoteException: "), "Polygon");
            return -1.0f;
        }
    }

    public Object getTag() {
        try {
            return ObjectWrapper.unwrap(this.f34675a.getTag());
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getTag RemoteException: "), "Polygon");
            return null;
        }
    }

    public float getZIndex() {
        try {
            return this.f34675a.getZIndex();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getZIndex RemoteException: "), "Polygon");
            return -1.0f;
        }
    }

    public int hashCode() {
        try {
            return this.f34675a.hashCodeRemote();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public boolean isClickable() {
        try {
            return this.f34675a.isClickable();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("isClickable RemoteException: "), "Polygon");
            return true;
        }
    }

    public boolean isGeodesic() {
        try {
            return this.f34675a.isGeodesic();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isGeodesic RemoteException: "), "Polygon");
            return true;
        }
    }

    public boolean isVisible() {
        try {
            return this.f34675a.isVisible();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isVisible RemoteException: "), "Polygon");
            return true;
        }
    }

    public void remove() {
        try {
            this.f34675a.remove();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("remove RemoteException: "), "Polygon");
        }
    }

    public void setClickable(boolean z5) {
        try {
            this.f34675a.setClickable(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setClickable RemoteException: "), "Polygon");
        }
    }

    public void setFillColor(int i10) {
        try {
            this.f34675a.setFillColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setFillColor RemoteException: "), "Polygon");
        }
    }

    public void setGeodesic(boolean z5) {
        try {
            this.f34675a.setGeodesic(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setGeodesic RemoteException: "), "Polygon");
        }
    }

    public void setHoles(List<? extends List<LatLng>> list) {
        try {
            this.f34675a.setHoles(list);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setHoles RemoteException: "), "Polygon");
        }
    }

    public void setPoints(List<LatLng> list) {
        try {
            this.f34675a.setPoints(list);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setPoints RemoteException: "), "Polygon");
        }
    }

    public void setStrokeColor(int i10) {
        try {
            this.f34675a.setStrokeColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setStrokeColor RemoteException: "), "Polygon");
        }
    }

    public void setStrokeJointType(int i10) {
        try {
            this.f34675a.setStrokeJointType(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setStrokeJointType RemoteException: "), "Polygon");
        }
    }

    public void setStrokePattern(List<PatternItem> list) {
        try {
            this.f34675a.setStrokePattern(list);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setStrokePattern RemoteException: "), "Polygon");
        }
    }

    public void setStrokeWidth(float f6) {
        try {
            this.f34675a.setStrokeWidth(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setStrokeWidth RemoteException: "), "Polygon");
        }
    }

    public void setTag(Object obj) {
        try {
            this.f34675a.setTag(ObjectWrapper.wrap(obj));
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setTag RemoteException: "), "Polygon");
        }
    }

    public void setVisible(boolean z5) {
        try {
            this.f34675a.setVisible(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setVisible RemoteException: "), "Polygon");
        }
    }

    public void setZIndex(float f6) {
        try {
            this.f34675a.setZIndex(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setZIndex RemoteException: "), "Polygon");
        }
    }
}

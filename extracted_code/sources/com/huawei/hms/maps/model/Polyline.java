package com.huawei.hms.maps.model;

import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.model.internal.IPolylineDelegate;
import com.huawei.hms.maps.utils.LogM;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class Polyline {

    /* renamed from: a, reason: collision with root package name */
    private IPolylineDelegate f34687a;

    public Polyline(IPolylineDelegate iPolylineDelegate) {
        this.f34687a = iPolylineDelegate;
    }

    public boolean equals(Object obj) {
        try {
            if (obj instanceof Polyline) {
                return this.f34687a.equalsRemote(((Polyline) obj).f34687a);
            }
            return false;
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("equals RemoteException: "), "Polyline");
            return false;
        }
    }

    public int getColor() {
        try {
            return this.f34687a.getColor();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getId RemoteException: "), "Polyline");
            return 0;
        }
    }

    public List<Integer> getColorValues() {
        try {
            List colorValues = this.f34687a.getColorValues();
            ArrayList arrayList = new ArrayList();
            for (Object obj : colorValues) {
                if (obj instanceof Integer) {
                    arrayList.add((Integer) obj);
                }
            }
            return arrayList;
        } catch (RemoteException e10) {
            LogM.e("Polyline", "getId RemoteException: " + e10.toString());
            return new ArrayList(0);
        }
    }

    public Cap getEndCap() {
        try {
            return this.f34687a.getEndCap();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getEndCap RemoteException: "), "Polyline");
            return null;
        }
    }

    public String getId() {
        try {
            return this.f34687a.getId();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getId RemoteException: "), "Polyline");
            return null;
        }
    }

    public int getJointType() {
        try {
            return this.f34687a.getJointType();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getJointType RemoteException: "), "Polyline");
            return -1;
        }
    }

    public List<PatternItem> getPattern() {
        try {
            return this.f34687a.getPattern();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getPattern RemoteException: "), "Polyline");
            return null;
        }
    }

    public List<LatLng> getPoints() {
        try {
            return this.f34687a.getPoints();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getPoints RemoteException: "), "Polyline");
            return null;
        }
    }

    public Cap getStartCap() {
        try {
            return this.f34687a.getStartCap();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getStartCap RemoteException: "), "Polyline");
            return null;
        }
    }

    public Object getTag() {
        try {
            return ObjectWrapper.unwrap(this.f34687a.getTag());
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getTag RemoteException: "), "Polyline");
            return null;
        }
    }

    public float getWidth() {
        try {
            return this.f34687a.getWidth();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getId RemoteException: "), "Polyline");
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getZIndex() {
        try {
            return this.f34687a.getZIndex();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getZIndex RemoteException: "), "Polyline");
            return -1.0f;
        }
    }

    public int hashCode() {
        try {
            return this.f34687a.hashCodeRemote();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public boolean isClickable() {
        try {
            return this.f34687a.isClickable();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isClickable RemoteException: "), "Polyline");
            return true;
        }
    }

    public boolean isGeodesic() {
        try {
            return this.f34687a.isGeodesic();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isGeodesic RemoteException: "), "Polyline");
            return true;
        }
    }

    public boolean isGradient() {
        try {
            return this.f34687a.isGradient();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isGradient RemoteException: "), "Polyline");
            return false;
        }
    }

    public boolean isVisible() {
        try {
            return this.f34687a.isVisible();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isVisible RemoteException: "), "Polyline");
            return true;
        }
    }

    public void remove() {
        try {
            this.f34687a.remove();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("remove RemoteException: "), "Polyline");
        }
    }

    public void setClickable(boolean z5) {
        try {
            this.f34687a.setClickable(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setClickable RemoteException: "), "Polyline");
        }
    }

    public void setColor(int i10) {
        try {
            this.f34687a.setColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setColor RemoteException: "), "Polyline");
        }
    }

    public void setColorValues(List<Integer> list) {
        try {
            this.f34687a.setColorValues(list);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setColorValues RemoteException: "), "Polyline");
        }
    }

    public void setEndCap(Cap cap) {
        try {
            this.f34687a.setEndCap(cap);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setEndCap RemoteException: "), "Polyline");
        }
    }

    public void setGeodesic(boolean z5) {
        try {
            this.f34687a.setGeodesic(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setGeodesic RemoteException: "), "Polyline");
        }
    }

    public void setGradient(boolean z5) {
        try {
            this.f34687a.setGradient(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setGradient RemoteException: "), "Polyline");
        }
    }

    public void setJointType(int i10) {
        try {
            this.f34687a.setJointType(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setJointType RemoteException: "), "Polyline");
        }
    }

    public void setPattern(List<PatternItem> list) {
        try {
            this.f34687a.setPattern(list);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setPattern RemoteException: "), "Polyline");
        }
    }

    public void setPoints(List<LatLng> list) {
        try {
            this.f34687a.setPoints(list);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setPoints RemoteException: "), "Polyline");
        }
    }

    public void setStartCap(Cap cap) {
        try {
            this.f34687a.setStartCap(cap);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setStartCap RemoteException: "), "Polyline");
        }
    }

    public void setTag(Object obj) {
        try {
            this.f34687a.setTag(ObjectWrapper.wrap(obj));
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setTag RemoteException: "), "Polyline");
        }
    }

    public void setVisible(boolean z5) {
        try {
            this.f34687a.setVisible(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setVisible RemoteException: "), "Polyline");
        }
    }

    public void setWidth(float f6) {
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("Polyline width value is illegal ,this value must be non-negative");
        }
        try {
            this.f34687a.setWidth(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setWidth RemoteException: "), "Polyline");
        }
    }

    public void setZIndex(float f6) {
        try {
            this.f34687a.setZIndex(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setZIndex RemoteException: "), "Polyline");
        }
    }
}

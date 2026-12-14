package com.huawei.hms.maps.model;

import android.content.Context;
import android.os.RemoteException;
import com.huawei.hms.maps.model.HeatMapOptions;
import com.huawei.hms.maps.model.internal.IHeatMapDelegate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class HeatMap {

    /* renamed from: a, reason: collision with root package name */
    private IHeatMapDelegate f34622a;

    public HeatMap(IHeatMapDelegate iHeatMapDelegate) {
        if (iHeatMapDelegate == null) {
            throw new NullPointerException("Object is null");
        }
        this.f34622a = iHeatMapDelegate;
    }

    private Map<String, String> a(Map<Float, Float> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Float, Float> entry : map.entrySet()) {
            hashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
        }
        return hashMap;
    }

    private Map<String, String> b(Map<Float, Integer> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Float, Integer> entry : map.entrySet()) {
            hashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
        }
        return hashMap;
    }

    public void changeDataSet(Context context, int i10) {
        try {
            this.f34622a.changeDataSetFromRes(i10);
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public String getId() {
        try {
            return this.f34622a.getId();
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public HeatMapOptions.RadiusUnit getRadiusUnit() {
        try {
            return this.f34622a.getRadiusUnit() == 2 ? HeatMapOptions.RadiusUnit.METER : HeatMapOptions.RadiusUnit.PIXEL;
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void remove() {
        try {
            this.f34622a.remove();
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setColor(Map<Float, Integer> map) {
        if (map == null) {
            return;
        }
        try {
            this.f34622a.setColor(b(map));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setIntensity(Float f6) {
        try {
            this.f34622a.setIntensity(String.valueOf(f6));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setOpacity(Float f6) {
        if (f6.floatValue() < BitmapDescriptorFactory.HUE_RED || f6.floatValue() > 1.0f) {
            throw new IllegalArgumentException("Opacity must be in the range [0..1]");
        }
        try {
            this.f34622a.setOpacity(String.valueOf(f6));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setRadius(Float f6) {
        try {
            this.f34622a.setRadius(String.valueOf(f6));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setRadiusUnit(HeatMapOptions.RadiusUnit radiusUnit) {
        try {
            this.f34622a.setRadiusUnit(radiusUnit.equals(HeatMapOptions.RadiusUnit.METER) ? 2 : 1);
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setVisible(boolean z5) {
        try {
            this.f34622a.setVisible(z5);
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void changeDataSet(String str) {
        try {
            this.f34622a.changeDataSet(str);
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setIntensity(Map<Float, Float> map) {
        if (map == null) {
            return;
        }
        try {
            this.f34622a.setIntensityMap(a(map));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setOpacity(Map<Float, Float> map) {
        if (map == null) {
            return;
        }
        try {
            this.f34622a.setOpacityMap(a(map));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }

    public void setRadius(Map<Float, Float> map) {
        if (map == null) {
            return;
        }
        try {
            this.f34622a.setRadiusMap(a(map));
        } catch (RemoteException e10) {
            throw new com.huawei.hms.feature.dynamic.RuntimeRemoteException(e10);
        }
    }
}

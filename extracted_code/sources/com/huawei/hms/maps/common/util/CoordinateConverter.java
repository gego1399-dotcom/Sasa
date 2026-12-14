package com.huawei.hms.maps.common.util;

import android.util.Log;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.utils.MapClientUtil;

/* loaded from: classes4.dex */
public class CoordinateConverter {
    private LatLng a(double d7, double d8) {
        if (MapClientUtil.isOutOfChina(d7, d8)) {
            return new LatLng(d8, d7);
        }
        double[] b7 = b(d7, d8);
        return new LatLng(d8 + b7[1], d7 + b7[0]);
    }

    private double[] b(double d7, double d8) {
        double d10 = d7 - 105.0d;
        double d11 = d8 - 35.0d;
        double c2 = c(d10, d11);
        double d12 = d(d10, d11);
        double d13 = (d8 / 180.0d) * 3.141592653589793d;
        double sin = Math.sin(d13);
        double d14 = 1.0d - ((0.006693421622965943d * sin) * sin);
        double sqrt = Math.sqrt(d14);
        return new double[]{(c2 * 180.0d) / ((Math.cos(d13) * (6378245.0d / sqrt)) * 3.141592653589793d), (d12 * 180.0d) / ((6335552.717000426d / (d14 * sqrt)) * 3.141592653589793d)};
    }

    private double c(double d7, double d8) {
        double d10 = d7 * 0.1d;
        double d11 = d10 * d7;
        double d12 = d10 * d8;
        return ((((Math.sin((d7 / 30.0d) * 3.141592653589793d) * 300.0d) + (Math.sin((d7 / 12.0d) * 3.141592653589793d) * 150.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d7 / 3.0d) * 3.141592653589793d) * 40.0d) + (Math.sin(d7 * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d7 * 2.0d) * 3.141592653589793d) * 20.0d) + (Math.sin((6.0d * d7) * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + (Math.sqrt(Math.abs(d7)) * 0.1d) + d12 + d11 + (d8 * 2.0d) + d7 + 300.0d;
    }

    private double d(double d7, double d8) {
        double d10 = d7 * 2.0d;
        double d11 = d8 * 0.2d * d8;
        double sin = ((((Math.sin(d10 * 3.141592653589793d) * 20.0d) + (Math.sin((6.0d * d7) * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + (Math.sqrt(Math.abs(d7)) * 0.2d) + (0.1d * d7 * d8) + d11 + (d8 * 3.0d) + (-100.0d) + d10;
        double d12 = d8 * 3.141592653589793d;
        return ((((Math.sin(d12 / 30.0d) * 320.0d) + (Math.sin((d8 / 12.0d) * 3.141592653589793d) * 160.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d8 / 3.0d) * 3.141592653589793d) * 40.0d) + (Math.sin(d12) * 20.0d)) * 2.0d) / 3.0d) + sin;
    }

    public LatLng convert(LatLng latLng) {
        if (latLng != null) {
            return a(latLng.longitude, latLng.latitude);
        }
        Log.e("CoordinateConverter", "LatLng is null.");
        return null;
    }

    public LatLng[] convert(LatLng[] latLngArr) {
        String str;
        if (latLngArr == null) {
            str = "LatLng is null.";
        } else {
            if (latLngArr.length <= 512) {
                for (int i10 = 0; i10 < latLngArr.length; i10++) {
                    LatLng latLng = latLngArr[i10];
                    latLngArr[i10] = a(latLng.longitude, latLng.latitude);
                }
                return latLngArr;
            }
            str = "The points of convert cannot exceed 512 points.";
        }
        Log.e("CoordinateConverter", str);
        return null;
    }
}

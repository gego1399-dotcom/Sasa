package com.huawei.hms.flutter.map.tileoverlay;

import com.huawei.hms.maps.model.TileProvider;

/* loaded from: classes4.dex */
public interface TileOverlayMethods {
    void clearTileCache();

    void delete();

    boolean isVisible();

    void setFadeIn(boolean z5);

    void setTileProvider(TileProvider tileProvider);

    void setTransparency(float f6);

    void setVisible(boolean z5);

    void setZIndex(float f6);
}

package com.huawei.hms.maps.model;

/* loaded from: classes4.dex */
public interface TileProvider {
    public static final int DEFAULT_HEIGHT = -1;
    public static final int DEFAULT_WIDTH = -1;
    public static final Tile NO_TILE = new Tile(-1, -1, null);

    Tile getTile(int i10, int i11, int i12);
}

package com.shakebugs.shake.internal.domain.models.deviceinfo;

import com.huawei.hms.android.SystemUtils;

/* loaded from: classes4.dex */
public enum Density {
    LDPI("ldpi"),
    MDPI("mdpi"),
    HDPI("hdpi"),
    XHDPI("xhdpi"),
    XXHDPI("xxhdpi"),
    XXXHDPI("xxxhdpi"),
    UNKNOWN(SystemUtils.UNKNOWN);

    private final String value;

    Density(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}

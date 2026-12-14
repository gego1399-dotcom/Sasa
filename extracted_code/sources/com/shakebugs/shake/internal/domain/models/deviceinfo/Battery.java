package com.shakebugs.shake.internal.domain.models.deviceinfo;

import com.huawei.hms.android.SystemUtils;

/* loaded from: classes4.dex */
public enum Battery {
    CHARGING("charging"),
    DISCHARGING("discharging"),
    UNPLUGGED("unplugged"),
    FULL("full"),
    UNKNOWN(SystemUtils.UNKNOWN);

    private final String value;

    Battery(String str) {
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

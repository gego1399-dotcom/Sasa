package com.shakebugs.shake.internal.domain.models.deviceinfo;

/* loaded from: classes4.dex */
public enum CellularNetworkType {
    RTTx1("1xRTT"),
    CDMA1X("CDMA1x"),
    EDGE("Edge"),
    CDMAEVDOREV0("CDMAEVDORev0"),
    CDMAEVDOREVA("CDMAEVDORevA"),
    GPRS("GPRS"),
    HSDPA("HSDPA"),
    HSPA("HSPA"),
    HSUPA("HSUPA"),
    UMTS("UMTS"),
    HRPD("HRPD"),
    CDMAEVDOREVB("CDMAEVDORevB"),
    HSPAP("HSPAP"),
    IDEN("IDEN"),
    LTE("LTE"),
    NR("NR");

    private final String value;

    CellularNetworkType(String str) {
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

package com.adjust.sdk.meta;

/* loaded from: classes3.dex */
public class MetaInstallReferrerDetails {
    public long actualTimestampInSec;
    public String installReferrer;
    public boolean isClick;

    public MetaInstallReferrerDetails(String str, long j10, boolean z5) {
        this.installReferrer = str;
        this.actualTimestampInSec = j10;
        this.isClick = z5;
    }

    public String toString() {
        return com.adjust.sdk.Util.formatString(" installReferrer : %s actualTimestampInSec : %d isClick : %b", this.installReferrer, Long.valueOf(this.actualTimestampInSec), Boolean.valueOf(this.isClick));
    }
}

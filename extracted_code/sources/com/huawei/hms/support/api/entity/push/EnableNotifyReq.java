package com.huawei.hms.support.api.entity.push;

import A.AbstractC0032a;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* loaded from: classes4.dex */
public class EnableNotifyReq implements IMessageEntity {

    @Packed
    private boolean enable;

    @Packed
    private String packageName;

    public String getPackageName() {
        return this.packageName;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z5) {
        this.enable = z5;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EnableNotifyReq{packageName='");
        sb2.append(this.packageName);
        sb2.append("', enable=");
        return AbstractC0032a.h(sb2, this.enable, '}');
    }
}

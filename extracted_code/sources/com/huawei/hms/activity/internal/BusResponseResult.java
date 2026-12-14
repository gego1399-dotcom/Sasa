package com.huawei.hms.activity.internal;

import android.content.Intent;

/* loaded from: classes4.dex */
public class BusResponseResult {

    /* renamed from: a, reason: collision with root package name */
    private Intent f33574a;

    /* renamed from: b, reason: collision with root package name */
    private int f33575b;

    public int getCode() {
        return this.f33575b;
    }

    public Intent getIntent() {
        return this.f33574a;
    }

    public void setCode(int i10) {
        this.f33575b = i10;
    }

    public void setIntent(Intent intent) {
        this.f33574a = intent;
    }
}

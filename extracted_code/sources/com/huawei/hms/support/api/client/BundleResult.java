package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* loaded from: classes4.dex */
public class BundleResult {

    /* renamed from: a, reason: collision with root package name */
    private int f34970a;

    /* renamed from: b, reason: collision with root package name */
    private Bundle f34971b;

    public BundleResult(int i10, Bundle bundle) {
        this.f34970a = i10;
        this.f34971b = bundle;
    }

    public int getResultCode() {
        return this.f34970a;
    }

    public Bundle getRspBody() {
        return this.f34971b;
    }

    public void setResultCode(int i10) {
        this.f34970a = i10;
    }

    public void setRspBody(Bundle bundle) {
        this.f34971b = bundle;
    }
}

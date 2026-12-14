package com.oppwa.mobile.connect.utils;

import android.os.Bundle;
import java.util.HashMap;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f39981b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f39982c;

    public /* synthetic */ f(Bundle bundle, HashMap hashMap) {
        this.f39980a = 1;
        this.f39981b = bundle;
        this.f39982c = hashMap;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39980a) {
            case 0:
                ParcelUtils.b(this.f39982c, this.f39981b, (String) obj);
                break;
            case 1:
                ParcelUtils.a(this.f39981b, this.f39982c, (String) obj);
                break;
            default:
                ParcelUtils.a(this.f39982c, this.f39981b, (String) obj);
                break;
        }
    }

    public /* synthetic */ f(HashMap hashMap, Bundle bundle, int i10) {
        this.f39980a = i10;
        this.f39982c = hashMap;
        this.f39981b = bundle;
    }
}

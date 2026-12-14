package com.adjust.sdk.network;

import com.adjust.sdk.ActivityPackage;
import com.adjust.sdk.network.IActivityPackageSender;
import java.util.Map;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IActivityPackageSender.ResponseDataCallbackSubscriber f24238a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityPackage f24239b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f24240c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityPackageSender f24241d;

    public a(ActivityPackageSender activityPackageSender, IActivityPackageSender.ResponseDataCallbackSubscriber responseDataCallbackSubscriber, ActivityPackage activityPackage, Map map) {
        this.f24241d = activityPackageSender;
        this.f24238a = responseDataCallbackSubscriber;
        this.f24239b = activityPackage;
        this.f24240c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f24238a.onResponseDataCallback(this.f24241d.sendActivityPackageSync(this.f24239b, this.f24240c));
    }
}

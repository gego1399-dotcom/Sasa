package com.adjust.sdk;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class b0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f24203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24204c;

    public /* synthetic */ b0(Context context, int i10, Object obj) {
        this.f24202a = i10;
        this.f24203b = context;
        this.f24204c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f24202a) {
            case 0:
                return Reflection.getPlayAdId(this.f24203b, this.f24204c);
            default:
                return Reflection.isPlayTrackingEnabled(this.f24203b, this.f24204c);
        }
    }
}

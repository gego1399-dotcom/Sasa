package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class CallableC2114a implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30128a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30129b;

    public /* synthetic */ CallableC2114a(int i10, Object obj) {
        this.f30128a = i10;
        this.f30129b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f30128a) {
            case 0:
                return new C2200i5(((W2) this.f30129b).f30042c);
            case 1:
                return new C2200i5(((W2) this.f30129b).f30043d);
            default:
                M2 m22 = (M2) this.f30129b;
                synchronized (((K7) m22.f29821c).f29792g) {
                    m22.f29820b = null;
                }
                return null;
        }
    }
}

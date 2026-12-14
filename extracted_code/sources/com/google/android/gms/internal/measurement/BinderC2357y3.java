package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import dc.RunnableC2926o0;

/* renamed from: com.google.android.gms.internal.measurement.y3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2357y3 extends Q2 implements InterfaceC2188h3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RunnableC2926o0 f30506a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2357y3(C2307t3 c2307t3, RunnableC2926o0 runnableC2926o0) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f30506a = runnableC2926o0;
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        a();
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2188h3
    public final void a() {
        this.f30506a.run();
    }
}

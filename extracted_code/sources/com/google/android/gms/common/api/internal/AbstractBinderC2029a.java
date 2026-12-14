package com.google.android.gms.common.api.internal;

import ac.AbstractBinderC1140a;
import ac.AbstractC1141b;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.common.api.internal.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC2029a extends AbstractBinderC1140a implements InterfaceC2030b {
    public AbstractBinderC2029a() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
    }

    @Override // ac.AbstractBinderC1140a
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) AbstractC1141b.a(parcel, Status.CREATOR);
        AbstractC1141b.b(parcel);
        onResult(status);
        return true;
    }
}

package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class IsReadyToPayRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<IsReadyToPayRequest> CREATOR = new x1(23);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f30951a;

    /* renamed from: b, reason: collision with root package name */
    public String f30952b;

    /* renamed from: c, reason: collision with root package name */
    public String f30953c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f30954d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f30955e;

    /* renamed from: f, reason: collision with root package name */
    public String f30956f;

    public static IsReadyToPayRequest f(String str) {
        IsReadyToPayRequest isReadyToPayRequest = new IsReadyToPayRequest();
        isReadyToPayRequest.f30956f = (String) Preconditions.checkNotNull(str, "isReadyToPayRequestJson cannot be null!");
        return isReadyToPayRequest;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.L0(parcel, 2, this.f30951a);
        f.P0(parcel, 4, this.f30952b, false);
        f.P0(parcel, 5, this.f30953c, false);
        f.L0(parcel, 6, this.f30954d);
        boolean z5 = this.f30955e;
        f.U0(parcel, 7, 4);
        parcel.writeInt(z5 ? 1 : 0);
        f.P0(parcel, 8, this.f30956f, false);
        f.W0(V0, parcel);
    }
}

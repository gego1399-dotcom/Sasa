package com.google.android.gms.cloudmessaging;

import Eb.b;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes3.dex */
public final class CloudMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CloudMessage> CREATOR = new b(0);

    /* renamed from: a, reason: collision with root package name */
    public final Intent f28680a;

    public CloudMessage(Intent intent) {
        this.f28680a = intent;
    }

    public final String R() {
        Intent intent = this.f28680a;
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    public final Integer c0() {
        Intent intent = this.f28680a;
        if (intent.hasExtra("google.product_id")) {
            return Integer.valueOf(intent.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    public final Intent f() {
        return this.f28680a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 1, this.f28680a, i10);
        f.W0(V0, parcel);
    }
}

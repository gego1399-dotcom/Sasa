package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2258o3 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30341a;

    public /* synthetic */ C2258o3(int i10) {
        this.f30341a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f30341a) {
            case 0:
                int V1 = androidx.room.I.V1(parcel);
                Bundle bundle = null;
                String str = null;
                boolean z5 = false;
                long j10 = 0;
                long j11 = 0;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    char c2 = (char) readInt;
                    if (c2 == 1) {
                        j10 = androidx.room.I.D1(parcel, readInt);
                    } else if (c2 == 2) {
                        j11 = androidx.room.I.D1(parcel, readInt);
                    } else if (c2 == 3) {
                        z5 = androidx.room.I.w1(parcel, readInt);
                    } else if (c2 == 7) {
                        bundle = androidx.room.I.c0(parcel, readInt);
                    } else if (c2 != '\b') {
                        androidx.room.I.K1(parcel, readInt);
                    } else {
                        str = androidx.room.I.t0(parcel, readInt);
                    }
                }
                androidx.room.I.U0(parcel, V1);
                return new zzdb(j10, j11, z5, bundle, str);
            default:
                int V12 = androidx.room.I.V1(parcel);
                String str2 = null;
                int i10 = 0;
                Intent intent = null;
                while (parcel.dataPosition() < V12) {
                    int readInt2 = parcel.readInt();
                    char c4 = (char) readInt2;
                    if (c4 == 1) {
                        i10 = androidx.room.I.C1(parcel, readInt2);
                    } else if (c4 == 2) {
                        str2 = androidx.room.I.t0(parcel, readInt2);
                    } else if (c4 != 3) {
                        androidx.room.I.K1(parcel, readInt2);
                    } else {
                        intent = (Intent) androidx.room.I.q0(parcel, readInt2, Intent.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V12);
                return new zzdd(i10, str2, intent);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        switch (this.f30341a) {
            case 0:
                return new zzdb[i10];
            default:
                return new zzdd[i10];
        }
    }
}

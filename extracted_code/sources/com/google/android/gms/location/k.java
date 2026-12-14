package com.google.android.gms.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.room.I;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.zzek;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class k implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30640a;

    public /* synthetic */ k(int i10) {
        this.f30640a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f30640a) {
            case 0:
                int V1 = I.V1(parcel);
                List list = LocationResult.zza;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        I.K1(parcel, readInt);
                    } else {
                        list = I.x0(parcel, readInt, Location.CREATOR);
                    }
                }
                I.U0(parcel, V1);
                return new LocationResult(list);
            case 1:
                int V12 = I.V1(parcel);
                ClientIdentity clientIdentity = null;
                int i10 = 0;
                boolean z5 = false;
                long j10 = Long.MAX_VALUE;
                while (parcel.dataPosition() < V12) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 1) {
                        j10 = I.D1(parcel, readInt2);
                    } else if (c2 == 2) {
                        i10 = I.C1(parcel, readInt2);
                    } else if (c2 == 3) {
                        z5 = I.w1(parcel, readInt2);
                    } else if (c2 != 5) {
                        I.K1(parcel, readInt2);
                    } else {
                        clientIdentity = (ClientIdentity) I.q0(parcel, readInt2, ClientIdentity.CREATOR);
                    }
                }
                I.U0(parcel, V12);
                return new LastLocationRequest(j10, i10, z5, clientIdentity);
            case 2:
                int V13 = I.V1(parcel);
                boolean z6 = false;
                zzal[] zzalVarArr = null;
                long j11 = 0;
                int i11 = 1;
                int i12 = 1;
                int i13 = 1000;
                while (parcel.dataPosition() < V13) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i11 = I.C1(parcel, readInt3);
                            break;
                        case 2:
                            i12 = I.C1(parcel, readInt3);
                            break;
                        case 3:
                            j11 = I.D1(parcel, readInt3);
                            break;
                        case 4:
                            i13 = I.C1(parcel, readInt3);
                            break;
                        case 5:
                            zzalVarArr = (zzal[]) I.w0(parcel, readInt3, zzal.CREATOR);
                            break;
                        case 6:
                            z6 = I.w1(parcel, readInt3);
                            break;
                        default:
                            I.K1(parcel, readInt3);
                            break;
                    }
                }
                I.U0(parcel, V13);
                return new LocationAvailability(i13, i11, i12, j11, zzalVarArr, z6);
            case 3:
                int V14 = I.V1(parcel);
                ClientIdentity clientIdentity2 = null;
                boolean z10 = false;
                while (parcel.dataPosition() < V14) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 1) {
                        z10 = I.w1(parcel, readInt4);
                    } else if (c4 != 2) {
                        I.K1(parcel, readInt4);
                    } else {
                        clientIdentity2 = (ClientIdentity) I.q0(parcel, readInt4, ClientIdentity.CREATOR);
                    }
                }
                I.U0(parcel, V14);
                return new zzad(z10, clientIdentity2);
            case 4:
                int V15 = I.V1(parcel);
                WorkSource workSource = new WorkSource();
                ClientIdentity clientIdentity3 = null;
                boolean z11 = false;
                int i14 = 0;
                int i15 = 0;
                boolean z12 = false;
                long j12 = -1;
                float f6 = 0.0f;
                int i16 = Integer.MAX_VALUE;
                long j13 = Long.MAX_VALUE;
                long j14 = Long.MAX_VALUE;
                long j15 = 0;
                long j16 = 600000;
                long j17 = 3600000;
                int i17 = 102;
                while (parcel.dataPosition() < V15) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            i17 = I.C1(parcel, readInt5);
                            break;
                        case 2:
                            j17 = I.D1(parcel, readInt5);
                            break;
                        case 3:
                            j16 = I.D1(parcel, readInt5);
                            break;
                        case 4:
                        case 14:
                        default:
                            I.K1(parcel, readInt5);
                            break;
                        case 5:
                            j13 = I.D1(parcel, readInt5);
                            break;
                        case 6:
                            i16 = I.C1(parcel, readInt5);
                            break;
                        case 7:
                            f6 = I.z1(parcel, readInt5);
                            break;
                        case '\b':
                            j15 = I.D1(parcel, readInt5);
                            break;
                        case '\t':
                            z11 = I.w1(parcel, readInt5);
                            break;
                        case '\n':
                            j14 = I.D1(parcel, readInt5);
                            break;
                        case 11:
                            j12 = I.D1(parcel, readInt5);
                            break;
                        case '\f':
                            i14 = I.C1(parcel, readInt5);
                            break;
                        case '\r':
                            i15 = I.C1(parcel, readInt5);
                            break;
                        case 15:
                            z12 = I.w1(parcel, readInt5);
                            break;
                        case 16:
                            workSource = (WorkSource) I.q0(parcel, readInt5, WorkSource.CREATOR);
                            break;
                        case 17:
                            clientIdentity3 = (ClientIdentity) I.q0(parcel, readInt5, ClientIdentity.CREATOR);
                            break;
                    }
                }
                I.U0(parcel, V15);
                return new LocationRequest(i17, j17, j16, j15, j13, j14, i16, f6, z11, j12, i14, i15, z12, workSource, clientIdentity3);
            case 5:
                int V16 = I.V1(parcel);
                boolean z13 = false;
                ArrayList arrayList = null;
                boolean z14 = false;
                while (parcel.dataPosition() < V16) {
                    int readInt6 = parcel.readInt();
                    char c10 = (char) readInt6;
                    if (c10 == 1) {
                        arrayList = I.x0(parcel, readInt6, LocationRequest.CREATOR);
                    } else if (c10 == 2) {
                        z13 = I.w1(parcel, readInt6);
                    } else if (c10 != 3) {
                        I.K1(parcel, readInt6);
                    } else {
                        z14 = I.w1(parcel, readInt6);
                    }
                }
                I.U0(parcel, V16);
                return new LocationSettingsRequest(arrayList, z13, z14);
            case 6:
                int V17 = I.V1(parcel);
                Status status = null;
                LocationSettingsStates locationSettingsStates = null;
                while (parcel.dataPosition() < V17) {
                    int readInt7 = parcel.readInt();
                    char c11 = (char) readInt7;
                    if (c11 == 1) {
                        status = (Status) I.q0(parcel, readInt7, Status.CREATOR);
                    } else if (c11 != 2) {
                        I.K1(parcel, readInt7);
                    } else {
                        locationSettingsStates = (LocationSettingsStates) I.q0(parcel, readInt7, LocationSettingsStates.CREATOR);
                    }
                }
                I.U0(parcel, V17);
                return new LocationSettingsResult(status, locationSettingsStates);
            case 7:
                int V18 = I.V1(parcel);
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                boolean z19 = false;
                boolean z20 = false;
                while (parcel.dataPosition() < V18) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            z15 = I.w1(parcel, readInt8);
                            break;
                        case 2:
                            z16 = I.w1(parcel, readInt8);
                            break;
                        case 3:
                            z17 = I.w1(parcel, readInt8);
                            break;
                        case 4:
                            z18 = I.w1(parcel, readInt8);
                            break;
                        case 5:
                            z19 = I.w1(parcel, readInt8);
                            break;
                        case 6:
                            z20 = I.w1(parcel, readInt8);
                            break;
                        default:
                            I.K1(parcel, readInt8);
                            break;
                    }
                }
                I.U0(parcel, V18);
                return new LocationSettingsStates(z15, z16, z17, z18, z19, z20);
            case 8:
                int V19 = I.V1(parcel);
                long j18 = -1;
                long j19 = -1;
                int i18 = 1;
                int i19 = 1;
                while (parcel.dataPosition() < V19) {
                    int readInt9 = parcel.readInt();
                    char c12 = (char) readInt9;
                    if (c12 == 1) {
                        i18 = I.C1(parcel, readInt9);
                    } else if (c12 == 2) {
                        i19 = I.C1(parcel, readInt9);
                    } else if (c12 == 3) {
                        j18 = I.D1(parcel, readInt9);
                    } else if (c12 != 4) {
                        I.K1(parcel, readInt9);
                    } else {
                        j19 = I.D1(parcel, readInt9);
                    }
                }
                I.U0(parcel, V19);
                return new zzal(i18, i19, j18, j19);
            case 9:
                int V110 = I.V1(parcel);
                int i20 = 0;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < V110) {
                    int readInt10 = parcel.readInt();
                    char c13 = (char) readInt10;
                    if (c13 == 1) {
                        arrayList2 = I.x0(parcel, readInt10, zzas.CREATOR);
                    } else if (c13 != 2) {
                        I.K1(parcel, readInt10);
                    } else {
                        i20 = I.C1(parcel, readInt10);
                    }
                }
                I.U0(parcel, V110);
                return new SleepSegmentRequest(i20, arrayList2);
            case 10:
                int V111 = I.V1(parcel);
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < V111) {
                    int readInt11 = parcel.readInt();
                    char c14 = (char) readInt11;
                    if (c14 == 1) {
                        i21 = I.C1(parcel, readInt11);
                    } else if (c14 == 2) {
                        i22 = I.C1(parcel, readInt11);
                    } else if (c14 == 3) {
                        i23 = I.C1(parcel, readInt11);
                    } else if (c14 != 4) {
                        I.K1(parcel, readInt11);
                    } else {
                        i24 = I.C1(parcel, readInt11);
                    }
                }
                I.U0(parcel, V111);
                return new zzas(i21, i22, i23, i24);
            case 11:
                int V112 = I.V1(parcel);
                WorkSource workSource2 = null;
                String str = null;
                int[] iArr = null;
                String str2 = null;
                String str3 = null;
                long j20 = 0;
                long j21 = 0;
                boolean z21 = false;
                boolean z22 = false;
                while (parcel.dataPosition() < V112) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 1:
                            j20 = I.D1(parcel, readInt12);
                            break;
                        case 2:
                            z21 = I.w1(parcel, readInt12);
                            break;
                        case 3:
                            workSource2 = (WorkSource) I.q0(parcel, readInt12, WorkSource.CREATOR);
                            break;
                        case 4:
                            str = I.t0(parcel, readInt12);
                            break;
                        case 5:
                            iArr = I.m0(parcel, readInt12);
                            break;
                        case 6:
                            z22 = I.w1(parcel, readInt12);
                            break;
                        case 7:
                            str2 = I.t0(parcel, readInt12);
                            break;
                        case '\b':
                            j21 = I.D1(parcel, readInt12);
                            break;
                        case '\t':
                            str3 = I.t0(parcel, readInt12);
                            break;
                        default:
                            I.K1(parcel, readInt12);
                            break;
                    }
                }
                I.U0(parcel, V112);
                return new zzb(j20, z21, workSource2, str, iArr, z22, str2, j21, str3);
            case 12:
                int V113 = I.V1(parcel);
                ArrayList arrayList3 = null;
                Bundle bundle = null;
                int i25 = 0;
                long j22 = 0;
                long j23 = 0;
                while (parcel.dataPosition() < V113) {
                    int readInt13 = parcel.readInt();
                    char c15 = (char) readInt13;
                    if (c15 == 1) {
                        arrayList3 = I.x0(parcel, readInt13, DetectedActivity.CREATOR);
                    } else if (c15 == 2) {
                        j22 = I.D1(parcel, readInt13);
                    } else if (c15 == 3) {
                        j23 = I.D1(parcel, readInt13);
                    } else if (c15 == 4) {
                        i25 = I.C1(parcel, readInt13);
                    } else if (c15 != 5) {
                        I.K1(parcel, readInt13);
                    } else {
                        bundle = I.c0(parcel, readInt13);
                    }
                }
                I.U0(parcel, V113);
                return new ActivityRecognitionResult(arrayList3, j22, j23, i25, bundle);
            case 13:
                int V114 = I.V1(parcel);
                int i26 = 0;
                int i27 = 0;
                while (parcel.dataPosition() < V114) {
                    int readInt14 = parcel.readInt();
                    char c16 = (char) readInt14;
                    if (c16 == 1) {
                        i26 = I.C1(parcel, readInt14);
                    } else if (c16 != 2) {
                        I.K1(parcel, readInt14);
                    } else {
                        i27 = I.C1(parcel, readInt14);
                    }
                }
                I.U0(parcel, V114);
                return new ActivityTransition(i26, i27);
            case 14:
                int V115 = I.V1(parcel);
                long j24 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < V115) {
                    int readInt15 = parcel.readInt();
                    char c17 = (char) readInt15;
                    if (c17 == 1) {
                        i28 = I.C1(parcel, readInt15);
                    } else if (c17 == 2) {
                        i29 = I.C1(parcel, readInt15);
                    } else if (c17 != 3) {
                        I.K1(parcel, readInt15);
                    } else {
                        j24 = I.D1(parcel, readInt15);
                    }
                }
                I.U0(parcel, V115);
                return new ActivityTransitionEvent(i28, i29, j24);
            case 15:
                int V116 = I.V1(parcel);
                ArrayList arrayList4 = null;
                String str4 = null;
                ArrayList arrayList5 = null;
                String str5 = null;
                while (parcel.dataPosition() < V116) {
                    int readInt16 = parcel.readInt();
                    char c18 = (char) readInt16;
                    if (c18 == 1) {
                        arrayList4 = I.x0(parcel, readInt16, ActivityTransition.CREATOR);
                    } else if (c18 == 2) {
                        str4 = I.t0(parcel, readInt16);
                    } else if (c18 == 3) {
                        arrayList5 = I.x0(parcel, readInt16, com.google.android.gms.common.internal.ClientIdentity.CREATOR);
                    } else if (c18 != 4) {
                        I.K1(parcel, readInt16);
                    } else {
                        str5 = I.t0(parcel, readInt16);
                    }
                }
                I.U0(parcel, V116);
                return new ActivityTransitionRequest(arrayList4, str4, arrayList5, str5);
            case 16:
                int V117 = I.V1(parcel);
                ArrayList arrayList6 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < V117) {
                    int readInt17 = parcel.readInt();
                    char c19 = (char) readInt17;
                    if (c19 == 1) {
                        arrayList6 = I.x0(parcel, readInt17, ActivityTransitionEvent.CREATOR);
                    } else if (c19 != 2) {
                        I.K1(parcel, readInt17);
                    } else {
                        bundle2 = I.c0(parcel, readInt17);
                    }
                }
                I.U0(parcel, V117);
                return new ActivityTransitionResult(arrayList6, bundle2);
            case 17:
                int V118 = I.V1(parcel);
                WorkSource workSource3 = new WorkSource();
                ClientIdentity clientIdentity4 = null;
                int i30 = 0;
                boolean z23 = false;
                int i31 = 0;
                long j25 = Long.MAX_VALUE;
                long j26 = Long.MAX_VALUE;
                int i32 = 102;
                while (parcel.dataPosition() < V118) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 1:
                            j25 = I.D1(parcel, readInt18);
                            break;
                        case 2:
                            i30 = I.C1(parcel, readInt18);
                            break;
                        case 3:
                            i32 = I.C1(parcel, readInt18);
                            break;
                        case 4:
                            j26 = I.D1(parcel, readInt18);
                            break;
                        case 5:
                            z23 = I.w1(parcel, readInt18);
                            break;
                        case 6:
                            workSource3 = (WorkSource) I.q0(parcel, readInt18, WorkSource.CREATOR);
                            break;
                        case 7:
                            i31 = I.C1(parcel, readInt18);
                            break;
                        case '\b':
                        default:
                            I.K1(parcel, readInt18);
                            break;
                        case '\t':
                            clientIdentity4 = (ClientIdentity) I.q0(parcel, readInt18, ClientIdentity.CREATOR);
                            break;
                    }
                }
                I.U0(parcel, V118);
                return new CurrentLocationRequest(j25, i30, i32, j26, z23, i31, workSource3, clientIdentity4);
            case 18:
                int V119 = I.V1(parcel);
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < V119) {
                    int readInt19 = parcel.readInt();
                    char c20 = (char) readInt19;
                    if (c20 == 1) {
                        i33 = I.C1(parcel, readInt19);
                    } else if (c20 != 2) {
                        I.K1(parcel, readInt19);
                    } else {
                        i34 = I.C1(parcel, readInt19);
                    }
                }
                I.U0(parcel, V119);
                return new DetectedActivity(i33, i34);
            case 19:
                int V120 = I.V1(parcel);
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = 0.0f;
                byte b7 = 0;
                long j27 = 0;
                while (true) {
                    float[] fArr = null;
                    while (parcel.dataPosition() < V120) {
                        int readInt20 = parcel.readInt();
                        char c21 = (char) readInt20;
                        if (c21 != 1) {
                            switch (c21) {
                                case 4:
                                    f10 = I.z1(parcel, readInt20);
                                    break;
                                case 5:
                                    f11 = I.z1(parcel, readInt20);
                                    break;
                                case 6:
                                    j27 = I.D1(parcel, readInt20);
                                    break;
                                case 7:
                                    b7 = I.x1(parcel, readInt20);
                                    break;
                                case '\b':
                                    f12 = I.z1(parcel, readInt20);
                                    break;
                                case '\t':
                                    f13 = I.z1(parcel, readInt20);
                                    break;
                                default:
                                    I.K1(parcel, readInt20);
                                    break;
                            }
                        } else {
                            int F12 = I.F1(parcel, readInt20);
                            int dataPosition = parcel.dataPosition();
                            if (F12 == 0) {
                                break;
                            }
                            float[] createFloatArray = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition + F12);
                            fArr = createFloatArray;
                        }
                    }
                    I.U0(parcel, V120);
                    return new DeviceOrientation(fArr, f10, f11, j27, b7, f12, f13);
                    break;
                }
            case 20:
                int V121 = I.V1(parcel);
                boolean z24 = false;
                long j28 = 0;
                while (parcel.dataPosition() < V121) {
                    int readInt21 = parcel.readInt();
                    char c22 = (char) readInt21;
                    if (c22 == 2) {
                        j28 = I.D1(parcel, readInt21);
                    } else if (c22 != 6) {
                        I.K1(parcel, readInt21);
                    } else {
                        z24 = I.w1(parcel, readInt21);
                    }
                }
                I.U0(parcel, V121);
                return new DeviceOrientationRequest(j28, z24);
            default:
                int V122 = I.V1(parcel);
                ArrayList arrayList7 = null;
                int i35 = 0;
                String str6 = null;
                while (parcel.dataPosition() < V122) {
                    int readInt22 = parcel.readInt();
                    char c23 = (char) readInt22;
                    if (c23 == 1) {
                        arrayList7 = I.x0(parcel, readInt22, zzek.CREATOR);
                    } else if (c23 == 2) {
                        i35 = I.C1(parcel, readInt22);
                    } else if (c23 != 4) {
                        I.K1(parcel, readInt22);
                    } else {
                        str6 = I.t0(parcel, readInt22);
                    }
                }
                I.U0(parcel, V122);
                return new GeofencingRequest(arrayList7, i35, str6);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        switch (this.f30640a) {
            case 0:
                return new LocationResult[i10];
            case 1:
                return new LastLocationRequest[i10];
            case 2:
                return new LocationAvailability[i10];
            case 3:
                return new zzad[i10];
            case 4:
                return new LocationRequest[i10];
            case 5:
                return new LocationSettingsRequest[i10];
            case 6:
                return new LocationSettingsResult[i10];
            case 7:
                return new LocationSettingsStates[i10];
            case 8:
                return new zzal[i10];
            case 9:
                return new SleepSegmentRequest[i10];
            case 10:
                return new zzas[i10];
            case 11:
                return new zzb[i10];
            case 12:
                return new ActivityRecognitionResult[i10];
            case 13:
                return new ActivityTransition[i10];
            case 14:
                return new ActivityTransitionEvent[i10];
            case 15:
                return new ActivityTransitionRequest[i10];
            case 16:
                return new ActivityTransitionResult[i10];
            case 17:
                return new CurrentLocationRequest[i10];
            case 18:
                return new DetectedActivity[i10];
            case 19:
                return new DeviceOrientation[i10];
            case 20:
                return new DeviceOrientationRequest[i10];
            default:
                return new GeofencingRequest[i10];
        }
    }
}

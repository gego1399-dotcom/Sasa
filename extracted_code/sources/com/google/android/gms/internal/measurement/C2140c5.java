package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2140c5 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30167a;

    public /* synthetic */ C2140c5(int i10) {
        this.f30167a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f30167a) {
            case 0:
                int V1 = androidx.room.I.V1(parcel);
                zzjo[] zzjoVarArr = null;
                int i10 = 0;
                String[] strArr = null;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    char c2 = (char) readInt;
                    if (c2 == 2) {
                        i10 = androidx.room.I.C1(parcel, readInt);
                    } else if (c2 == 3) {
                        zzjoVarArr = (zzjo[]) androidx.room.I.w0(parcel, readInt, zzjo.CREATOR);
                    } else if (c2 != 4) {
                        androidx.room.I.K1(parcel, readInt);
                    } else {
                        strArr = androidx.room.I.u0(parcel, readInt);
                    }
                }
                androidx.room.I.U0(parcel, V1);
                return new zzjf(i10, zzjoVarArr, strArr);
            case 1:
                int V12 = androidx.room.I.V1(parcel);
                long j10 = 0;
                String str = null;
                String str2 = null;
                zzjf[] zzjfVarArr = null;
                byte[] bArr = null;
                boolean z5 = false;
                while (parcel.dataPosition() < V12) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            str = androidx.room.I.t0(parcel, readInt2);
                            break;
                        case 3:
                            str2 = androidx.room.I.t0(parcel, readInt2);
                            break;
                        case 4:
                            zzjfVarArr = (zzjf[]) androidx.room.I.w0(parcel, readInt2, zzjf.CREATOR);
                            break;
                        case 5:
                            z5 = androidx.room.I.w1(parcel, readInt2);
                            break;
                        case 6:
                            bArr = androidx.room.I.d0(parcel, readInt2);
                            break;
                        case 7:
                            j10 = androidx.room.I.D1(parcel, readInt2);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt2);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V12);
                return new zzjh(str, str2, zzjfVarArr, z5, bArr, j10);
            case 2:
                int V13 = androidx.room.I.V1(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < V13) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        androidx.room.I.K1(parcel, readInt3);
                    } else {
                        bArr2 = androidx.room.I.d0(parcel, readInt3);
                    }
                }
                androidx.room.I.U0(parcel, V13);
                return new zzjj(bArr2);
            case 3:
                int V14 = androidx.room.I.V1(parcel);
                String str3 = null;
                byte[] bArr3 = null;
                byte[][] bArr4 = null;
                byte[][] bArr5 = null;
                byte[][] bArr6 = null;
                byte[][] bArr7 = null;
                int[] iArr = null;
                byte[][] bArr8 = null;
                int[] iArr2 = null;
                byte[][] bArr9 = null;
                while (parcel.dataPosition() < V14) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            str3 = androidx.room.I.t0(parcel, readInt4);
                            break;
                        case 3:
                            bArr3 = androidx.room.I.d0(parcel, readInt4);
                            break;
                        case 4:
                            bArr4 = androidx.room.I.f0(parcel, readInt4);
                            break;
                        case 5:
                            bArr5 = androidx.room.I.f0(parcel, readInt4);
                            break;
                        case 6:
                            bArr6 = androidx.room.I.f0(parcel, readInt4);
                            break;
                        case 7:
                            bArr7 = androidx.room.I.f0(parcel, readInt4);
                            break;
                        case '\b':
                            iArr = androidx.room.I.m0(parcel, readInt4);
                            break;
                        case '\t':
                            bArr8 = androidx.room.I.f0(parcel, readInt4);
                            break;
                        case '\n':
                            iArr2 = androidx.room.I.m0(parcel, readInt4);
                            break;
                        case 11:
                            bArr9 = androidx.room.I.f0(parcel, readInt4);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt4);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V14);
                return new zzjl(str3, bArr3, bArr4, bArr5, bArr6, bArr7, iArr, bArr8, iArr2, bArr9);
            case 4:
                int V15 = androidx.room.I.V1(parcel);
                boolean z6 = false;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                String str4 = null;
                String str5 = null;
                byte[] bArr10 = null;
                double d7 = 0.0d;
                long j11 = 0;
                while (parcel.dataPosition() < V15) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 2:
                            str4 = androidx.room.I.t0(parcel, readInt5);
                            break;
                        case 3:
                            j11 = androidx.room.I.D1(parcel, readInt5);
                            break;
                        case 4:
                            z6 = androidx.room.I.w1(parcel, readInt5);
                            break;
                        case 5:
                            d7 = androidx.room.I.y1(parcel, readInt5);
                            break;
                        case 6:
                            str5 = androidx.room.I.t0(parcel, readInt5);
                            break;
                        case 7:
                            bArr10 = androidx.room.I.d0(parcel, readInt5);
                            break;
                        case '\b':
                            i11 = androidx.room.I.C1(parcel, readInt5);
                            break;
                        case '\t':
                            i12 = androidx.room.I.C1(parcel, readInt5);
                            break;
                        case '\n':
                            i13 = androidx.room.I.C1(parcel, readInt5);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt5);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V15);
                return new zzjo(str4, j11, z6, d7, str5, bArr10, i11, i12, i13);
            case 5:
                int V16 = androidx.room.I.V1(parcel);
                boolean z10 = false;
                String str6 = null;
                String str7 = null;
                zzjo zzjoVar = null;
                while (parcel.dataPosition() < V16) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        str6 = androidx.room.I.t0(parcel, readInt6);
                    } else if (c4 == 3) {
                        str7 = androidx.room.I.t0(parcel, readInt6);
                    } else if (c4 == 4) {
                        zzjoVar = (zzjo) androidx.room.I.q0(parcel, readInt6, zzjo.CREATOR);
                    } else if (c4 != 5) {
                        androidx.room.I.K1(parcel, readInt6);
                    } else {
                        z10 = androidx.room.I.w1(parcel, readInt6);
                    }
                }
                androidx.room.I.U0(parcel, V16);
                return new zzjq(str6, str7, zzjoVar, z10);
            case 6:
                int V17 = androidx.room.I.V1(parcel);
                ArrayList arrayList = null;
                while (parcel.dataPosition() < V17) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        androidx.room.I.K1(parcel, readInt7);
                    } else {
                        arrayList = androidx.room.I.x0(parcel, readInt7, zzjq.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V17);
                return new zzjs(arrayList);
            default:
                int V18 = androidx.room.I.V1(parcel);
                int i14 = 0;
                int i15 = 0;
                while (parcel.dataPosition() < V18) {
                    int readInt8 = parcel.readInt();
                    char c10 = (char) readInt8;
                    if (c10 == 1) {
                        i14 = androidx.room.I.C1(parcel, readInt8);
                    } else if (c10 != 2) {
                        androidx.room.I.K1(parcel, readInt8);
                    } else {
                        i15 = androidx.room.I.C1(parcel, readInt8);
                    }
                }
                androidx.room.I.U0(parcel, V18);
                return new zzju(i14, i15);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        switch (this.f30167a) {
            case 0:
                return new zzjf[i10];
            case 1:
                return new zzjh[i10];
            case 2:
                return new zzjj[i10];
            case 3:
                return new zzjl[i10];
            case 4:
                return new zzjo[i10];
            case 5:
                return new zzjq[i10];
            case 6:
                return new zzjs[i10];
            default:
                return new zzju[i10];
        }
    }
}

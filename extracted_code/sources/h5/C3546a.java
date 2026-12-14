package h5;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.RemoteViews;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.room.I;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.internal.wallet.zze;
import com.google.android.gms.internal.wallet.zzg;
import com.google.android.gms.internal.wallet.zzi;
import com.google.android.gms.internal.wallet.zzk;
import com.google.android.gms.internal.wallet.zzm;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.StampStyle;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzao;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzoh;
import com.google.android.gms.measurement.internal.zzom;
import com.google.android.gms.measurement.internal.zzpl;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import ec.p;
import ec.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import lc.C4151b;
import lc.l;

/* renamed from: h5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3546a implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46145a;

    public /* synthetic */ C3546a(int i10) {
        this.f46145a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        q pVar;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z5 = false;
        int i13 = 0;
        switch (this.f46145a) {
            case 0:
                String readString = parcel.readString();
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                for (int i14 = 0; i14 != readInt; i14++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new MemoryCache$Key(readString, linkedHashMap);
            case 1:
                Intrinsics.d(parcel, "parcel");
                return new ActivityResult(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 2:
                Intrinsics.d(parcel, "inParcel");
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                Intrinsics.checkNotNull(readParcelable);
                return new IntentSenderRequest((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 3:
                int V1 = I.V1(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < V1) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 2) {
                        I.K1(parcel, readInt2);
                    } else {
                        bArr = I.d0(parcel, readInt2);
                    }
                }
                I.U0(parcel, V1);
                return new zze(bArr);
            case 4:
                int V12 = I.V1(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < V12) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        I.K1(parcel, readInt3);
                    } else {
                        bArr2 = I.d0(parcel, readInt3);
                    }
                }
                I.U0(parcel, V12);
                return new zzg(bArr2);
            case 5:
                int V13 = I.V1(parcel);
                byte[] bArr3 = null;
                while (parcel.dataPosition() < V13) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        I.K1(parcel, readInt4);
                    } else {
                        bArr3 = I.d0(parcel, readInt4);
                    }
                }
                I.U0(parcel, V13);
                return new zzi(bArr3);
            case 6:
                int V14 = I.V1(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < V14) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        I.K1(parcel, readInt5);
                    } else {
                        pendingIntent = (PendingIntent) I.q0(parcel, readInt5, PendingIntent.CREATOR);
                    }
                }
                I.U0(parcel, V14);
                return new zzk(pendingIntent);
            case 7:
                int[] iArr = null;
                int V15 = I.V1(parcel);
                RemoteViews remoteViews = null;
                String[] strArr = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < V15) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        strArr = I.u0(parcel, readInt6);
                    } else if (c2 == 2) {
                        iArr = I.m0(parcel, readInt6);
                    } else if (c2 == 3) {
                        remoteViews = (RemoteViews) I.q0(parcel, readInt6, RemoteViews.CREATOR);
                    } else if (c2 != 4) {
                        I.K1(parcel, readInt6);
                    } else {
                        bArr4 = I.d0(parcel, readInt6);
                    }
                }
                I.U0(parcel, V15);
                zzm zzmVar = new zzm();
                zzmVar.f30585a = strArr;
                zzmVar.f30586b = iArr;
                zzmVar.f30587c = remoteViews;
                zzmVar.f30588d = bArr4;
                return zzmVar;
            case 8:
                int V16 = I.V1(parcel);
                int i15 = 0;
                int i16 = 0;
                CameraPosition cameraPosition = null;
                Float f6 = null;
                Float f10 = null;
                LatLngBounds latLngBounds = null;
                Integer num = null;
                String str = null;
                byte b7 = -1;
                byte b8 = -1;
                byte b10 = -1;
                byte b11 = -1;
                byte b12 = -1;
                byte b13 = -1;
                byte b14 = -1;
                byte b15 = -1;
                byte b16 = -1;
                byte b17 = -1;
                byte b18 = -1;
                byte b19 = -1;
                while (parcel.dataPosition() < V16) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 2:
                            b7 = I.x1(parcel, readInt7);
                            break;
                        case 3:
                            b8 = I.x1(parcel, readInt7);
                            break;
                        case 4:
                            i16 = I.C1(parcel, readInt7);
                            break;
                        case 5:
                            cameraPosition = (CameraPosition) I.q0(parcel, readInt7, CameraPosition.CREATOR);
                            break;
                        case 6:
                            b10 = I.x1(parcel, readInt7);
                            break;
                        case 7:
                            b11 = I.x1(parcel, readInt7);
                            break;
                        case '\b':
                            b12 = I.x1(parcel, readInt7);
                            break;
                        case '\t':
                            b13 = I.x1(parcel, readInt7);
                            break;
                        case '\n':
                            b14 = I.x1(parcel, readInt7);
                            break;
                        case 11:
                            b15 = I.x1(parcel, readInt7);
                            break;
                        case '\f':
                            b16 = I.x1(parcel, readInt7);
                            break;
                        case '\r':
                        case 22:
                        default:
                            I.K1(parcel, readInt7);
                            break;
                        case 14:
                            b17 = I.x1(parcel, readInt7);
                            break;
                        case 15:
                            b18 = I.x1(parcel, readInt7);
                            break;
                        case 16:
                            f6 = I.A1(parcel, readInt7);
                            break;
                        case 17:
                            f10 = I.A1(parcel, readInt7);
                            break;
                        case 18:
                            latLngBounds = (LatLngBounds) I.q0(parcel, readInt7, LatLngBounds.CREATOR);
                            break;
                        case 19:
                            b19 = I.x1(parcel, readInt7);
                            break;
                        case 20:
                            int F12 = I.F1(parcel, readInt7);
                            if (F12 == 0) {
                                num = null;
                                break;
                            } else {
                                I.Z1(parcel, F12, 4);
                                num = Integer.valueOf(parcel.readInt());
                                break;
                            }
                        case 21:
                            str = I.t0(parcel, readInt7);
                            break;
                        case 23:
                            i15 = I.C1(parcel, readInt7);
                            break;
                    }
                }
                I.U0(parcel, V16);
                GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                googleMapOptions.f30675c = -1;
                googleMapOptions.n = null;
                googleMapOptions.f30685o = null;
                googleMapOptions.f30686p = null;
                googleMapOptions.f30688r = null;
                googleMapOptions.f30689s = null;
                googleMapOptions.f30673a = AbstractC2205j0.L(b7);
                googleMapOptions.f30674b = AbstractC2205j0.L(b8);
                googleMapOptions.f30675c = i16;
                googleMapOptions.f30676d = cameraPosition;
                googleMapOptions.f30677e = AbstractC2205j0.L(b10);
                googleMapOptions.f30678f = AbstractC2205j0.L(b11);
                googleMapOptions.f30679g = AbstractC2205j0.L(b12);
                googleMapOptions.f30680h = AbstractC2205j0.L(b13);
                googleMapOptions.f30681i = AbstractC2205j0.L(b14);
                googleMapOptions.f30682j = AbstractC2205j0.L(b15);
                googleMapOptions.f30683k = AbstractC2205j0.L(b16);
                googleMapOptions.f30684l = AbstractC2205j0.L(b17);
                googleMapOptions.m = AbstractC2205j0.L(b18);
                googleMapOptions.n = f6;
                googleMapOptions.f30685o = f10;
                googleMapOptions.f30686p = latLngBounds;
                googleMapOptions.f30687q = AbstractC2205j0.L(b19);
                googleMapOptions.f30688r = num;
                googleMapOptions.f30689s = str;
                googleMapOptions.f30690t = i15;
                return googleMapOptions;
            case 9:
                float f11 = BitmapDescriptorFactory.HUE_RED;
                int V17 = I.V1(parcel);
                float f12 = 0.0f;
                float f13 = 0.0f;
                LatLng latLng = null;
                while (parcel.dataPosition() < V17) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        latLng = (LatLng) I.q0(parcel, readInt8, LatLng.CREATOR);
                    } else if (c4 == 3) {
                        f13 = I.z1(parcel, readInt8);
                    } else if (c4 == 4) {
                        f11 = I.z1(parcel, readInt8);
                    } else if (c4 != 5) {
                        I.K1(parcel, readInt8);
                    } else {
                        f12 = I.z1(parcel, readInt8);
                    }
                }
                I.U0(parcel, V17);
                return new CameraPosition(latLng, f13, f11, f12);
            case 10:
                int V18 = I.V1(parcel);
                int i17 = 0;
                int i18 = 0;
                boolean z6 = false;
                float f14 = 0.0f;
                StampStyle stampStyle = null;
                while (parcel.dataPosition() < V18) {
                    int readInt9 = parcel.readInt();
                    char c10 = (char) readInt9;
                    if (c10 == 2) {
                        f14 = I.z1(parcel, readInt9);
                    } else if (c10 == 3) {
                        i17 = I.C1(parcel, readInt9);
                    } else if (c10 == 4) {
                        i18 = I.C1(parcel, readInt9);
                    } else if (c10 == 5) {
                        z6 = I.w1(parcel, readInt9);
                    } else if (c10 != 6) {
                        I.K1(parcel, readInt9);
                    } else {
                        stampStyle = (StampStyle) I.q0(parcel, readInt9, StampStyle.CREATOR);
                    }
                }
                I.U0(parcel, V18);
                return new StrokeStyle(f14, i17, i18, z6, stampStyle);
            case 11:
                int V19 = I.V1(parcel);
                double d7 = 0.0d;
                StrokeStyle strokeStyle = null;
                while (parcel.dataPosition() < V19) {
                    int readInt10 = parcel.readInt();
                    char c11 = (char) readInt10;
                    if (c11 == 2) {
                        strokeStyle = (StrokeStyle) I.q0(parcel, readInt10, StrokeStyle.CREATOR);
                    } else if (c11 != 3) {
                        I.K1(parcel, readInt10);
                    } else {
                        d7 = I.y1(parcel, readInt10);
                    }
                }
                I.U0(parcel, V19);
                return new StyleSpan(strokeStyle, d7);
            case 12:
                int i19 = 0;
                int V110 = I.V1(parcel);
                byte[] bArr5 = null;
                while (parcel.dataPosition() < V110) {
                    int readInt11 = parcel.readInt();
                    char c12 = (char) readInt11;
                    if (c12 == 2) {
                        i13 = I.C1(parcel, readInt11);
                    } else if (c12 == 3) {
                        i19 = I.C1(parcel, readInt11);
                    } else if (c12 != 4) {
                        I.K1(parcel, readInt11);
                    } else {
                        bArr5 = I.d0(parcel, readInt11);
                    }
                }
                I.U0(parcel, V110);
                return new Tile(i13, i19, bArr5);
            case 13:
                int V111 = I.V1(parcel);
                boolean z10 = true;
                IBinder iBinder = null;
                float f15 = BitmapDescriptorFactory.HUE_RED;
                float f16 = BitmapDescriptorFactory.HUE_RED;
                while (parcel.dataPosition() < V111) {
                    int readInt12 = parcel.readInt();
                    char c13 = (char) readInt12;
                    if (c13 == 2) {
                        iBinder = I.B1(parcel, readInt12);
                    } else if (c13 == 3) {
                        z5 = I.w1(parcel, readInt12);
                    } else if (c13 == 4) {
                        f15 = I.z1(parcel, readInt12);
                    } else if (c13 == 5) {
                        z10 = I.w1(parcel, readInt12);
                    } else if (c13 != 6) {
                        I.K1(parcel, readInt12);
                    } else {
                        f16 = I.z1(parcel, readInt12);
                    }
                }
                I.U0(parcel, V111);
                TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
                tileOverlayOptions.f30788b = true;
                tileOverlayOptions.f30790d = true;
                tileOverlayOptions.f30791e = BitmapDescriptorFactory.HUE_RED;
                int i20 = l.f51377q;
                if (iBinder == null) {
                    pVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
                    pVar = queryLocalInterface instanceof q ? (q) queryLocalInterface : new p(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate", 3);
                }
                tileOverlayOptions.f30787a = pVar;
                tileOverlayOptions.f30788b = z5;
                tileOverlayOptions.f30789c = f15;
                tileOverlayOptions.f30790d = z10;
                tileOverlayOptions.f30791e = f16;
                return tileOverlayOptions;
            case 14:
                int V112 = I.V1(parcel);
                LatLng latLng2 = null;
                LatLng latLng3 = null;
                LatLng latLng4 = null;
                LatLng latLng5 = null;
                LatLngBounds latLngBounds2 = null;
                while (parcel.dataPosition() < V112) {
                    int readInt13 = parcel.readInt();
                    char c14 = (char) readInt13;
                    if (c14 == 2) {
                        latLng2 = (LatLng) I.q0(parcel, readInt13, LatLng.CREATOR);
                    } else if (c14 == 3) {
                        latLng3 = (LatLng) I.q0(parcel, readInt13, LatLng.CREATOR);
                    } else if (c14 == 4) {
                        latLng4 = (LatLng) I.q0(parcel, readInt13, LatLng.CREATOR);
                    } else if (c14 == 5) {
                        latLng5 = (LatLng) I.q0(parcel, readInt13, LatLng.CREATOR);
                    } else if (c14 != 6) {
                        I.K1(parcel, readInt13);
                    } else {
                        latLngBounds2 = (LatLngBounds) I.q0(parcel, readInt13, LatLngBounds.CREATOR);
                    }
                }
                I.U0(parcel, V112);
                return new VisibleRegion(latLng2, latLng3, latLng4, latLng5, latLngBounds2);
            case 15:
                int V113 = I.V1(parcel);
                IBinder iBinder2 = null;
                Float f17 = null;
                while (parcel.dataPosition() < V113) {
                    int readInt14 = parcel.readInt();
                    char c15 = (char) readInt14;
                    if (c15 == 2) {
                        i12 = I.C1(parcel, readInt14);
                    } else if (c15 == 3) {
                        iBinder2 = I.B1(parcel, readInt14);
                    } else if (c15 != 4) {
                        I.K1(parcel, readInt14);
                    } else {
                        f17 = I.A1(parcel, readInt14);
                    }
                }
                I.U0(parcel, V113);
                return new Cap(i12, iBinder2 == null ? null : new C4151b(ObjectWrapper.G0(iBinder2)), f17);
            case 16:
                int V114 = I.V1(parcel);
                int i21 = 0;
                boolean z11 = false;
                boolean z12 = false;
                int i22 = 0;
                ArrayList arrayList = null;
                float f18 = BitmapDescriptorFactory.HUE_RED;
                LatLng latLng6 = null;
                double d8 = 0.0d;
                float f19 = BitmapDescriptorFactory.HUE_RED;
                while (parcel.dataPosition() < V114) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            latLng6 = (LatLng) I.q0(parcel, readInt15, LatLng.CREATOR);
                            break;
                        case 3:
                            d8 = I.y1(parcel, readInt15);
                            break;
                        case 4:
                            f19 = I.z1(parcel, readInt15);
                            break;
                        case 5:
                            i22 = I.C1(parcel, readInt15);
                            break;
                        case 6:
                            i21 = I.C1(parcel, readInt15);
                            break;
                        case 7:
                            f18 = I.z1(parcel, readInt15);
                            break;
                        case '\b':
                            z11 = I.w1(parcel, readInt15);
                            break;
                        case '\t':
                            z12 = I.w1(parcel, readInt15);
                            break;
                        case '\n':
                            arrayList = I.x0(parcel, readInt15, PatternItem.CREATOR);
                            break;
                        default:
                            I.K1(parcel, readInt15);
                            break;
                    }
                }
                I.U0(parcel, V114);
                CircleOptions circleOptions = new CircleOptions();
                circleOptions.f30698a = latLng6;
                circleOptions.f30699b = d8;
                circleOptions.f30700c = f19;
                circleOptions.f30701d = i22;
                circleOptions.f30702e = i21;
                circleOptions.f30703f = f18;
                circleOptions.f30704g = z11;
                circleOptions.f30705h = z12;
                circleOptions.f30706i = arrayList;
                return circleOptions;
            case 17:
                int V115 = I.V1(parcel);
                boolean z13 = false;
                boolean z14 = false;
                LatLng latLng7 = null;
                IBinder iBinder3 = null;
                LatLngBounds latLngBounds3 = null;
                float f20 = BitmapDescriptorFactory.HUE_RED;
                float f21 = BitmapDescriptorFactory.HUE_RED;
                float f22 = BitmapDescriptorFactory.HUE_RED;
                float f23 = BitmapDescriptorFactory.HUE_RED;
                float f24 = BitmapDescriptorFactory.HUE_RED;
                float f25 = BitmapDescriptorFactory.HUE_RED;
                float f26 = BitmapDescriptorFactory.HUE_RED;
                while (parcel.dataPosition() < V115) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            iBinder3 = I.B1(parcel, readInt16);
                            break;
                        case 3:
                            latLng7 = (LatLng) I.q0(parcel, readInt16, LatLng.CREATOR);
                            break;
                        case 4:
                            f20 = I.z1(parcel, readInt16);
                            break;
                        case 5:
                            f21 = I.z1(parcel, readInt16);
                            break;
                        case 6:
                            latLngBounds3 = (LatLngBounds) I.q0(parcel, readInt16, LatLngBounds.CREATOR);
                            break;
                        case 7:
                            f22 = I.z1(parcel, readInt16);
                            break;
                        case '\b':
                            f23 = I.z1(parcel, readInt16);
                            break;
                        case '\t':
                            z13 = I.w1(parcel, readInt16);
                            break;
                        case '\n':
                            f24 = I.z1(parcel, readInt16);
                            break;
                        case 11:
                            f25 = I.z1(parcel, readInt16);
                            break;
                        case '\f':
                            f26 = I.z1(parcel, readInt16);
                            break;
                        case '\r':
                            z14 = I.w1(parcel, readInt16);
                            break;
                        default:
                            I.K1(parcel, readInt16);
                            break;
                    }
                }
                I.U0(parcel, V115);
                GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
                groundOverlayOptions.f30718h = true;
                groundOverlayOptions.f30719i = BitmapDescriptorFactory.HUE_RED;
                groundOverlayOptions.f30720j = 0.5f;
                groundOverlayOptions.f30721k = 0.5f;
                groundOverlayOptions.f30722l = false;
                groundOverlayOptions.f30711a = new C4151b(ObjectWrapper.G0(iBinder3));
                groundOverlayOptions.f30712b = latLng7;
                groundOverlayOptions.f30713c = f20;
                groundOverlayOptions.f30714d = f21;
                groundOverlayOptions.f30715e = latLngBounds3;
                groundOverlayOptions.f30716f = f22;
                groundOverlayOptions.f30717g = f23;
                groundOverlayOptions.f30718h = z13;
                groundOverlayOptions.f30719i = f24;
                groundOverlayOptions.f30720j = f25;
                groundOverlayOptions.f30721k = f26;
                groundOverlayOptions.f30722l = z14;
                return groundOverlayOptions;
            case 18:
                int V116 = I.V1(parcel);
                LatLng latLng8 = null;
                LatLng latLng9 = null;
                while (parcel.dataPosition() < V116) {
                    int readInt17 = parcel.readInt();
                    char c16 = (char) readInt17;
                    if (c16 == 2) {
                        latLng9 = (LatLng) I.q0(parcel, readInt17, LatLng.CREATOR);
                    } else if (c16 != 3) {
                        I.K1(parcel, readInt17);
                    } else {
                        latLng8 = (LatLng) I.q0(parcel, readInt17, LatLng.CREATOR);
                    }
                }
                I.U0(parcel, V116);
                return new LatLngBounds(latLng9, latLng8);
            case 19:
                int V117 = I.V1(parcel);
                double d10 = 0.0d;
                double d11 = 0.0d;
                while (parcel.dataPosition() < V117) {
                    int readInt18 = parcel.readInt();
                    char c17 = (char) readInt18;
                    if (c17 == 2) {
                        d11 = I.y1(parcel, readInt18);
                    } else if (c17 != 3) {
                        I.K1(parcel, readInt18);
                    } else {
                        d10 = I.y1(parcel, readInt18);
                    }
                }
                I.U0(parcel, V117);
                return new LatLng(d11, d10);
            case 20:
                int V118 = I.V1(parcel);
                String str2 = null;
                while (parcel.dataPosition() < V118) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 2) {
                        I.K1(parcel, readInt19);
                    } else {
                        str2 = I.t0(parcel, readInt19);
                    }
                }
                I.U0(parcel, V118);
                return new MapStyleOptions(str2);
            case 21:
                int V119 = I.V1(parcel);
                float f27 = 0.5f;
                float f28 = 1.0f;
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                int i23 = 0;
                int i24 = 0;
                LatLng latLng10 = null;
                String str3 = null;
                String str4 = null;
                IBinder iBinder4 = null;
                float f29 = BitmapDescriptorFactory.HUE_RED;
                float f30 = BitmapDescriptorFactory.HUE_RED;
                IBinder iBinder5 = null;
                float f31 = BitmapDescriptorFactory.HUE_RED;
                float f32 = BitmapDescriptorFactory.HUE_RED;
                float f33 = BitmapDescriptorFactory.HUE_RED;
                String str5 = null;
                while (parcel.dataPosition() < V119) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 2:
                            latLng10 = (LatLng) I.q0(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 3:
                            str3 = I.t0(parcel, readInt20);
                            break;
                        case 4:
                            str4 = I.t0(parcel, readInt20);
                            break;
                        case 5:
                            iBinder4 = I.B1(parcel, readInt20);
                            break;
                        case 6:
                            f29 = I.z1(parcel, readInt20);
                            break;
                        case 7:
                            f30 = I.z1(parcel, readInt20);
                            break;
                        case '\b':
                            z15 = I.w1(parcel, readInt20);
                            break;
                        case '\t':
                            z16 = I.w1(parcel, readInt20);
                            break;
                        case '\n':
                            z17 = I.w1(parcel, readInt20);
                            break;
                        case 11:
                            f31 = I.z1(parcel, readInt20);
                            break;
                        case '\f':
                            f27 = I.z1(parcel, readInt20);
                            break;
                        case '\r':
                            f32 = I.z1(parcel, readInt20);
                            break;
                        case 14:
                            f28 = I.z1(parcel, readInt20);
                            break;
                        case 15:
                            f33 = I.z1(parcel, readInt20);
                            break;
                        case 16:
                        default:
                            I.K1(parcel, readInt20);
                            break;
                        case 17:
                            i23 = I.C1(parcel, readInt20);
                            break;
                        case 18:
                            iBinder5 = I.B1(parcel, readInt20);
                            break;
                        case 19:
                            i24 = I.C1(parcel, readInt20);
                            break;
                        case 20:
                            str5 = I.t0(parcel, readInt20);
                            break;
                    }
                }
                I.U0(parcel, V119);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.f30732e = 0.5f;
                markerOptions.f30733f = 1.0f;
                markerOptions.f30735h = true;
                markerOptions.f30736i = false;
                markerOptions.f30737j = BitmapDescriptorFactory.HUE_RED;
                markerOptions.f30738k = 0.5f;
                markerOptions.f30739l = BitmapDescriptorFactory.HUE_RED;
                markerOptions.m = 1.0f;
                markerOptions.f30740o = 0;
                markerOptions.f30728a = latLng10;
                markerOptions.f30729b = str3;
                markerOptions.f30730c = str4;
                if (iBinder4 == null) {
                    markerOptions.f30731d = null;
                } else {
                    markerOptions.f30731d = new C4151b(ObjectWrapper.G0(iBinder4));
                }
                markerOptions.f30732e = f29;
                markerOptions.f30733f = f30;
                markerOptions.f30734g = z15;
                markerOptions.f30735h = z16;
                markerOptions.f30736i = z17;
                markerOptions.f30737j = f31;
                markerOptions.f30738k = f27;
                markerOptions.f30739l = f32;
                markerOptions.m = f28;
                markerOptions.n = f33;
                markerOptions.f30742q = i24;
                markerOptions.f30740o = i23;
                Ub.c G02 = ObjectWrapper.G0(iBinder5);
                markerOptions.f30741p = G02 == null ? null : (View) ObjectWrapper.unwrap(G02);
                markerOptions.f30743r = str5;
                return markerOptions;
            case 22:
                int V120 = I.V1(parcel);
                Float f34 = null;
                while (parcel.dataPosition() < V120) {
                    int readInt21 = parcel.readInt();
                    char c18 = (char) readInt21;
                    if (c18 == 2) {
                        i11 = I.C1(parcel, readInt21);
                    } else if (c18 != 3) {
                        I.K1(parcel, readInt21);
                    } else {
                        f34 = I.A1(parcel, readInt21);
                    }
                }
                I.U0(parcel, V120);
                return new PatternItem(i11, f34);
            case 23:
                int V121 = I.V1(parcel);
                int i25 = 0;
                boolean z18 = false;
                boolean z19 = false;
                boolean z20 = false;
                int i26 = 0;
                ArrayList arrayList2 = null;
                float f35 = BitmapDescriptorFactory.HUE_RED;
                float f36 = BitmapDescriptorFactory.HUE_RED;
                Cap cap = null;
                Cap cap2 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                while (parcel.dataPosition() < V121) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            arrayList2 = I.x0(parcel, readInt22, LatLng.CREATOR);
                            break;
                        case 3:
                            f35 = I.z1(parcel, readInt22);
                            break;
                        case 4:
                            i25 = I.C1(parcel, readInt22);
                            break;
                        case 5:
                            f36 = I.z1(parcel, readInt22);
                            break;
                        case 6:
                            z18 = I.w1(parcel, readInt22);
                            break;
                        case 7:
                            z19 = I.w1(parcel, readInt22);
                            break;
                        case '\b':
                            z20 = I.w1(parcel, readInt22);
                            break;
                        case '\t':
                            cap = (Cap) I.q0(parcel, readInt22, Cap.CREATOR);
                            break;
                        case '\n':
                            cap2 = (Cap) I.q0(parcel, readInt22, Cap.CREATOR);
                            break;
                        case 11:
                            i26 = I.C1(parcel, readInt22);
                            break;
                        case '\f':
                            arrayList3 = I.x0(parcel, readInt22, PatternItem.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = I.x0(parcel, readInt22, StyleSpan.CREATOR);
                            break;
                        default:
                            I.K1(parcel, readInt22);
                            break;
                    }
                }
                I.U0(parcel, V121);
                return new PolylineOptions(arrayList2, f35, i25, f36, z18, z19, z20, cap, cap2, i26, arrayList3, arrayList4);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                int V122 = I.V1(parcel);
                IBinder iBinder6 = null;
                while (parcel.dataPosition() < V122) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 2) {
                        I.K1(parcel, readInt23);
                    } else {
                        iBinder6 = I.B1(parcel, readInt23);
                    }
                }
                I.U0(parcel, V122);
                return new StampStyle(iBinder6);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                int V123 = I.V1(parcel);
                long j11 = 0;
                long j12 = 0;
                int i27 = 0;
                while (parcel.dataPosition() < V123) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 1) {
                        j11 = I.D1(parcel, readInt24);
                    } else if (c19 == 2) {
                        i27 = I.C1(parcel, readInt24);
                    } else if (c19 != 3) {
                        I.K1(parcel, readInt24);
                    } else {
                        j12 = I.D1(parcel, readInt24);
                    }
                }
                I.U0(parcel, V123);
                return new zzaf(i27, j11, j12);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                int V124 = I.V1(parcel);
                long j13 = 0;
                long j14 = 0;
                long j15 = 0;
                boolean z21 = false;
                String str6 = null;
                String str7 = null;
                zzpl zzplVar = null;
                String str8 = null;
                zzbh zzbhVar = null;
                zzbh zzbhVar2 = null;
                zzbh zzbhVar3 = null;
                while (parcel.dataPosition() < V124) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 2:
                            str6 = I.t0(parcel, readInt25);
                            break;
                        case 3:
                            str7 = I.t0(parcel, readInt25);
                            break;
                        case 4:
                            zzplVar = (zzpl) I.q0(parcel, readInt25, zzpl.CREATOR);
                            break;
                        case 5:
                            j13 = I.D1(parcel, readInt25);
                            break;
                        case 6:
                            z21 = I.w1(parcel, readInt25);
                            break;
                        case 7:
                            str8 = I.t0(parcel, readInt25);
                            break;
                        case '\b':
                            zzbhVar = (zzbh) I.q0(parcel, readInt25, zzbh.CREATOR);
                            break;
                        case '\t':
                            j14 = I.D1(parcel, readInt25);
                            break;
                        case '\n':
                            zzbhVar2 = (zzbh) I.q0(parcel, readInt25, zzbh.CREATOR);
                            break;
                        case 11:
                            j15 = I.D1(parcel, readInt25);
                            break;
                        case '\f':
                            zzbhVar3 = (zzbh) I.q0(parcel, readInt25, zzbh.CREATOR);
                            break;
                        default:
                            I.K1(parcel, readInt25);
                            break;
                    }
                }
                I.U0(parcel, V124);
                return new zzah(str6, str7, zzplVar, j13, z21, str8, zzbhVar, j14, zzbhVar2, j15, zzbhVar3);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                int V125 = I.V1(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < V125) {
                    int readInt26 = parcel.readInt();
                    if (((char) readInt26) != 1) {
                        I.K1(parcel, readInt26);
                    } else {
                        bundle = I.c0(parcel, readInt26);
                    }
                }
                I.U0(parcel, V125);
                return new zzao(bundle);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                int V126 = I.V1(parcel);
                String str9 = null;
                while (parcel.dataPosition() < V126) {
                    int readInt27 = parcel.readInt();
                    char c20 = (char) readInt27;
                    if (c20 == 1) {
                        str9 = I.t0(parcel, readInt27);
                    } else if (c20 == 2) {
                        j10 = I.D1(parcel, readInt27);
                    } else if (c20 != 3) {
                        I.K1(parcel, readInt27);
                    } else {
                        i10 = I.C1(parcel, readInt27);
                    }
                }
                I.U0(parcel, V126);
                return new zzoh(i10, j10, str9);
            default:
                int V127 = I.V1(parcel);
                long j16 = 0;
                long j17 = 0;
                int i28 = 0;
                byte[] bArr6 = null;
                String str10 = null;
                Bundle bundle2 = null;
                String str11 = null;
                while (parcel.dataPosition() < V127) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 1:
                            j16 = I.D1(parcel, readInt28);
                            break;
                        case 2:
                            bArr6 = I.d0(parcel, readInt28);
                            break;
                        case 3:
                            str10 = I.t0(parcel, readInt28);
                            break;
                        case 4:
                            bundle2 = I.c0(parcel, readInt28);
                            break;
                        case 5:
                            i28 = I.C1(parcel, readInt28);
                            break;
                        case 6:
                            j17 = I.D1(parcel, readInt28);
                            break;
                        case 7:
                            str11 = I.t0(parcel, readInt28);
                            break;
                        default:
                            I.K1(parcel, readInt28);
                            break;
                    }
                }
                I.U0(parcel, V127);
                return new zzom(j16, bArr6, str10, bundle2, i28, j17, str11);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f46145a) {
            case 0:
                return new MemoryCache$Key[i10];
            case 1:
                return new ActivityResult[i10];
            case 2:
                return new IntentSenderRequest[i10];
            case 3:
                return new zze[i10];
            case 4:
                return new zzg[i10];
            case 5:
                return new zzi[i10];
            case 6:
                return new zzk[i10];
            case 7:
                return new zzm[i10];
            case 8:
                return new GoogleMapOptions[i10];
            case 9:
                return new CameraPosition[i10];
            case 10:
                return new StrokeStyle[i10];
            case 11:
                return new StyleSpan[i10];
            case 12:
                return new Tile[i10];
            case 13:
                return new TileOverlayOptions[i10];
            case 14:
                return new VisibleRegion[i10];
            case 15:
                return new Cap[i10];
            case 16:
                return new CircleOptions[i10];
            case 17:
                return new GroundOverlayOptions[i10];
            case 18:
                return new LatLngBounds[i10];
            case 19:
                return new LatLng[i10];
            case 20:
                return new MapStyleOptions[i10];
            case 21:
                return new MarkerOptions[i10];
            case 22:
                return new PatternItem[i10];
            case 23:
                return new PolylineOptions[i10];
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new StampStyle[i10];
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new zzaf[i10];
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new zzah[i10];
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new zzao[i10];
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new zzoh[i10];
            default:
                return new zzom[i10];
        }
    }
}

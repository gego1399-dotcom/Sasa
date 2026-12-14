package A0;

import B.InterfaceC0171y;
import C2.InterfaceC0220m;
import I2.C0493k;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class x implements InterfaceC0171y, B0.i, OnFailureListener, InterfaceC0220m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    public /* synthetic */ x(int i10) {
        this.f331a = i10;
    }

    @Override // B.InterfaceC0171y
    public float a(float f6) {
        return f6;
    }

    @Override // B0.i
    public double b(double d7) {
        switch (this.f331a) {
            case 2:
                double d8 = d7 < 0.0d ? -d7 : d7;
                return Math.copySign(d8 >= 0.0031308049535603718d ? (Math.pow(d8, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d8 / 0.07739938080495357d, d7);
            case 3:
                double d10 = d7 < 0.0d ? -d7 : d7;
                return Math.copySign(d10 >= 0.04045d ? Math.pow((0.9478672985781991d * d10) + 0.05213270142180095d, 2.4d) : d10 * 0.07739938080495357d, d7);
            case 4:
                float[] fArr = B0.d.f1337a;
                return B0.d.b(B0.d.f1339c, d7);
            case 5:
                float[] fArr2 = B0.d.f1337a;
                return B0.d.a(B0.d.f1339c, d7);
            case 6:
                float[] fArr3 = B0.d.f1337a;
                return B0.d.d(B0.d.f1340d, d7);
            case 7:
                float[] fArr4 = B0.d.f1337a;
                return B0.d.c(B0.d.f1340d, d7);
            default:
                return d7;
        }
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        switch (this.f331a) {
            case 15:
                ((z2.K) obj).onPlayerError(C0493k.d(new I2.S("Player release timed out."), 1003));
                break;
            case 16:
                ((z2.K) obj).onRenderedFirstFrame();
                break;
            case 17:
                ((J2.b) obj).getClass();
                break;
            case 18:
                ((J2.b) obj).getClass();
                break;
            case 19:
                ((J2.b) obj).getClass();
                break;
            case 20:
                ((J2.b) obj).getClass();
                break;
            case 21:
                ((J2.b) obj).getClass();
                break;
            case 22:
                ((J2.b) obj).getClass();
                break;
            case 23:
                ((J2.b) obj).getClass();
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                ((J2.b) obj).getClass();
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                ((J2.b) obj).getClass();
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((J2.b) obj).getClass();
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                ((J2.b) obj).getClass();
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                ((J2.b) obj).getClass();
                break;
            default:
                ((J2.b) obj).getClass();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        switch (this.f331a) {
            case 9:
                Intrinsics.d(e10, "e");
                Log.e("CountryGeofencePlugin", "Failed to remove geofences: " + e10.getMessage());
                break;
            default:
                Intrinsics.d(e10, "e");
                Log.e("CountryGeofencePlugin", "Failed to register geofences: " + e10.getMessage());
                break;
        }
    }

    public /* synthetic */ x(J2.a aVar, float f6) {
        this.f331a = 18;
    }

    public /* synthetic */ x(J2.a aVar, int i10) {
        this.f331a = 24;
    }

    public /* synthetic */ x(J2.a aVar, Object obj, int i10) {
        this.f331a = i10;
    }

    public /* synthetic */ x(J2.a aVar, boolean z5) {
        this.f331a = 21;
    }

    public /* synthetic */ x(J2.a aVar, boolean z5, int i10) {
        this.f331a = 27;
    }
}

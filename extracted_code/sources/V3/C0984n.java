package V3;

import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.os.ResultReceiver;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.navigation.NavBackStackEntryState;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.zzee;
import com.google.android.gms.internal.identity.zzeg;
import com.google.android.gms.internal.identity.zzei;
import com.google.android.gms.internal.identity.zzek;
import com.google.android.gms.internal.identity.zzem;
import com.google.android.gms.internal.identity.zzh;
import com.google.android.gms.internal.identity.zzj;
import com.google.android.gms.internal.identity.zzl;
import com.google.firebase.messaging.RemoteMessage;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;

/* renamed from: V3.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0984n implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16681a;

    public /* synthetic */ C0984n(int i10) {
        this.f16681a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:550:0x0595  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createFromParcel(final android.os.Parcel r27) {
        /*
            Method dump skipped, instructions count: 1818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.C0984n.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f16681a) {
            case 0:
                return new NavBackStackEntryState[i10];
            case 1:
                return new UserAddress[i10];
            case 2:
                return new Requirements[i10];
            case 3:
                return new MediaBrowserCompat$MediaItem[i10];
            case 4:
                return new MediaDescriptionCompat[i10];
            case 5:
                return new MediaMetadataCompat[i10];
            case 6:
                return new RatingCompat[i10];
            case 7:
                return new MediaSessionCompat$QueueItem[i10];
            case 8:
                return new MediaSessionCompat$ResultReceiverWrapper[i10];
            case 9:
                return new MediaSessionCompat$Token[i10];
            case 10:
                return new ParcelableVolumeInfo[i10];
            case 11:
                return new PlaybackStateCompat[i10];
            case 12:
                return new GoogleSignInOptionsExtensionParcelable[i10];
            case 13:
                return new SignInConfiguration[i10];
            case 14:
                return new BitmapTeleporter[i10];
            case 15:
                return new DataHolder[i10];
            case 16:
                return new zzp[i10];
            case 17:
                return new zzr[i10];
            case 18:
                return new zzt[i10];
            case 19:
                return new zzee[i10];
            case 20:
                return new zzeg[i10];
            case 21:
                return new zzei[i10];
            case 22:
                return new zzek[i10];
            case 23:
                return new zzem[i10];
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new ClientIdentity[i10];
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new zzh[i10];
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new zzj[i10];
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new zzl[i10];
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new RemoteMessage[i10];
            default:
                return new ResultReceiver[i10];
        }
    }
}

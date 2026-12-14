package pg;

import S0.C0867f0;
import android.media.MediaFormat;
import android.os.Build;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import kg.C4044d;
import kotlin.jvm.internal.k;
import mg.C4254a;
import mg.InterfaceC4255b;

/* loaded from: classes4.dex */
public final class b extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53970a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f53971b;

    public b(int i10) {
        this.f53970a = i10;
        switch (i10) {
            case 1:
                this.f53971b = new int[]{6600, 8850, 12650, 14250, 15850, 18250, 19850, 23050, 23850};
                break;
            case 2:
                this.f53971b = new int[]{JosStatusCodes.RTN_CODE_COMMON_ERROR, 11025, 22050, 44100, 48000};
                break;
            case 3:
                this.f53971b = new int[]{JosStatusCodes.RTN_CODE_COMMON_ERROR, 12000, 16000, 24000, 48000};
                break;
            default:
                this.f53971b = new int[]{4750, 5150, 5900, 6700, 7400, 7950, 10200, 12200};
                break;
        }
    }

    @Override // kotlin.jvm.internal.k
    public final InterfaceC4255b B(String str) {
        switch (this.f53970a) {
            case 0:
                if (str != null) {
                    return new C0867f0(2, str, false);
                }
                throw new IllegalArgumentException("Path not provided. Stream is not supported.");
            case 1:
                if (str != null) {
                    return new C0867f0(2, str, false);
                }
                throw new IllegalArgumentException("Path not provided. Stream is not supported.");
            case 2:
                if (str != null) {
                    return new C4254a(str);
                }
                throw new IllegalArgumentException("Path not provided. Stream is not supported.");
            default:
                if (str == null) {
                    throw new IllegalArgumentException("Path not provided. Stream is not supported.");
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    return new C0867f0(4, str, false);
                }
                throw new IllegalAccessException("Opus requires min API version: 29");
        }
    }

    @Override // kotlin.jvm.internal.k
    public final MediaFormat D(C4044d c4044d) {
        switch (this.f53970a) {
            case 0:
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", "audio/3gpp");
                mediaFormat.setInteger("sample-rate", JosStatusCodes.RTN_CODE_COMMON_ERROR);
                mediaFormat.setInteger("channel-count", 1);
                mediaFormat.setInteger("bitrate", k.L(c4044d.f50685b, this.f53971b));
                return mediaFormat;
            case 1:
                MediaFormat mediaFormat2 = new MediaFormat();
                mediaFormat2.setString("mime", "audio/amr-wb");
                mediaFormat2.setInteger("sample-rate", 16000);
                mediaFormat2.setInteger("channel-count", 1);
                mediaFormat2.setInteger("bitrate", k.L(c4044d.f50685b, this.f53971b));
                return mediaFormat2;
            case 2:
                MediaFormat mediaFormat3 = new MediaFormat();
                mediaFormat3.setString("mime", "audio/flac");
                mediaFormat3.setInteger("sample-rate", k.L(c4044d.f50686c, this.f53971b));
                mediaFormat3.setInteger("channel-count", c4044d.f50697p);
                mediaFormat3.setInteger("bitrate", 0);
                mediaFormat3.setInteger("flac-compression-level", 8);
                return mediaFormat3;
            default:
                MediaFormat mediaFormat4 = new MediaFormat();
                mediaFormat4.setString("mime", "audio/opus");
                mediaFormat4.setInteger("sample-rate", k.L(c4044d.f50686c, this.f53971b));
                mediaFormat4.setInteger("channel-count", c4044d.f50697p);
                mediaFormat4.setInteger("bitrate", c4044d.f50685b);
                return mediaFormat4;
        }
    }

    @Override // kotlin.jvm.internal.k
    public final String E() {
        switch (this.f53970a) {
            case 0:
                return "audio/3gpp";
            case 1:
                return "audio/amr-wb";
            case 2:
                return "audio/flac";
            default:
                return "audio/opus";
        }
    }

    @Override // kotlin.jvm.internal.k
    public final boolean F() {
        switch (this.f53970a) {
        }
        return false;
    }
}

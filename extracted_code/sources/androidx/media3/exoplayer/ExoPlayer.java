package androidx.media3.exoplayer;

import C2.P;
import android.os.Build;
import androidx.media3.exoplayer.image.ImageOutput;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.HwBuildEx;
import z2.M;
import za.f;

/* loaded from: classes.dex */
public interface ExoPlayer extends M {

    /* renamed from: a, reason: collision with root package name */
    public static final int f21820a;

    static {
        String str = P.f2293a;
        String C02 = f.C0(Build.DEVICE);
        f21820a = (C02.contains("emulator") || C02.contains("emu64a") || C02.contains("emu64x") || C02.contains("generic")) ? Constants.CONNECTION_TIMEOUT_VERIFY : HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    }

    boolean isScrubbingModeEnabled();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z5);
}

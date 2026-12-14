package a5;

import C3.h;
import Vl.A;
import Vl.p;
import Vl.w;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.StatFs;
import androidx.room.I;
import c5.C1587f;
import com.google.android.gms.auth.api.signin.internal.i;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.recaptcha.internal.I7;
import dl.W;
import h5.C3548c;
import h5.C3550e;
import io.sentry.SentryReplayEvent;
import java.io.File;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import n5.j;

/* renamed from: a5.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1128d extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19817c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f19818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1128d(i iVar, int i10) {
        super(0);
        this.f19817c = i10;
        this.f19818d = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10;
        C2111q c2111q;
        int i11;
        C1587f c1587f;
        switch (this.f19817c) {
            case 0:
                Context context = (Context) this.f19818d.f28677b;
                Bitmap.Config[] configArr = n5.f.f52153a;
                double d7 = 0.2d;
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    Intrinsics.checkNotNull(systemService);
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d7 = 0.15d;
                    }
                } catch (Exception unused) {
                }
                h hVar = new h(10);
                if (d7 > 0.0d) {
                    Bitmap.Config[] configArr2 = n5.f.f52153a;
                    try {
                        Object systemService2 = context.getSystemService((Class<Object>) ActivityManager.class);
                        Intrinsics.checkNotNull(systemService2);
                        ActivityManager activityManager = (ActivityManager) systemService2;
                        i11 = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    } catch (Exception unused2) {
                        i11 = 256;
                    }
                    double d8 = d7 * i11;
                    double d10 = 1024;
                    i10 = (int) (d8 * d10 * d10);
                } else {
                    i10 = 0;
                }
                if (i10 > 0) {
                    I7 i72 = new I7();
                    i72.f31782a = hVar;
                    i72.f31783b = new C3550e(i10, i72);
                    c2111q = i72;
                } else {
                    c2111q = new C2111q(21, hVar);
                }
                return new C3548c(c2111q, hVar);
            default:
                j jVar = j.f52162a;
                Context context2 = (Context) this.f19818d.f28677b;
                synchronized (jVar) {
                    c1587f = j.f52163b;
                    if (c1587f == null) {
                        w wVar = p.f17179a;
                        C4061e c4061e = W.f42970a;
                        ExecutorC4060d executorC4060d = ExecutorC4060d.f50774b;
                        Bitmap.Config[] configArr3 = n5.f.f52153a;
                        File cacheDir = context2.getCacheDir();
                        cacheDir.mkdirs();
                        File e02 = FilesKt.e0(cacheDir, "image_cache");
                        String str = A.f17101b;
                        A l10 = V2.f.l(e02);
                        long j10 = SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE;
                        try {
                            StatFs statFs = new StatFs(l10.toFile().getAbsolutePath());
                            j10 = I.V((long) (0.02d * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE, 262144000L);
                        } catch (Exception unused3) {
                        }
                        C1587f c1587f2 = new C1587f(j10, wVar, l10, executorC4060d);
                        j.f52163b = c1587f2;
                        c1587f = c1587f2;
                    }
                }
                return c1587f;
        }
    }
}

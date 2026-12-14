package ki;

import C2.U;
import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.sentry.android.core.w0;
import ji.AbstractC3945A;
import ji.C3946B;
import ji.h;
import ji.y;

/* renamed from: ki.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4050d extends AbstractC3945A {
    public static C4050d e(Context context, C3946B c3946b, y yVar, U u) {
        return new C4050d(c3946b, yVar.i(), u, null, new w0(4, context, yVar));
    }

    @Override // ji.AbstractC3945A
    public final h a(ExoPlayer exoPlayer, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer) {
        return new C4049c(exoPlayer, this.f50069b);
    }
}

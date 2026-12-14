package ki;

import I2.I;
import android.content.Context;
import android.os.Build;
import android.view.SurfaceView;
import android.view.View;
import androidx.media3.exoplayer.ExoPlayer;
import io.flutter.plugin.platform.h;

/* renamed from: ki.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4048b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50714a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final View f50715b;

    public C4048b(Context context, ExoPlayer exoPlayer) {
        SurfaceView surfaceView = new SurfaceView(context);
        this.f50715b = surfaceView;
        if (Build.VERSION.SDK_INT == 28) {
            surfaceView.getHolder().addCallback(new SurfaceHolderCallbackC4047a(exoPlayer));
        } else {
            ((I) exoPlayer).f0(surfaceView);
        }
    }

    private final void a() {
    }

    @Override // io.flutter.plugin.platform.h
    public final void dispose() {
        switch (this.f50714a) {
            case 0:
                ((SurfaceView) this.f50715b).getHolder().getSurface().release();
                break;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final View getView() {
        switch (this.f50714a) {
            case 0:
                return (SurfaceView) this.f50715b;
            default:
                return this.f50715b;
        }
    }

    public C4048b(View view) {
        this.f50715b = view;
    }
}

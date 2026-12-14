package Hg;

import android.hardware.display.VirtualDisplay;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.view.Surface;
import com.shakebugs.shake.internal.shake.recording.ScreenRecordingService;

/* loaded from: classes4.dex */
public final class a extends MediaProjection.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Surface f6512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScreenRecordingService f6513b;

    public a(ScreenRecordingService screenRecordingService, Surface surface) {
        this.f6513b = screenRecordingService;
        this.f6512a = surface;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        VirtualDisplay virtualDisplay;
        MediaRecorder mediaRecorder;
        super.onStop();
        this.f6512a.release();
        ScreenRecordingService screenRecordingService = this.f6513b;
        virtualDisplay = screenRecordingService.f41102c;
        virtualDisplay.release();
        mediaRecorder = screenRecordingService.f41103d;
        mediaRecorder.release();
    }
}

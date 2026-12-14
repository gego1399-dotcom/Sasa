package Hg;

import android.media.MediaRecorder;
import com.shakebugs.shake.internal.shake.recording.ScreenRecordingService;

/* loaded from: classes4.dex */
public final class b implements MediaRecorder.OnInfoListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScreenRecordingService f6514a;

    public b(ScreenRecordingService screenRecordingService) {
        this.f6514a = screenRecordingService;
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i10, int i11) {
        if (i10 == 800) {
            ScreenRecordingService screenRecordingService = this.f6514a;
            screenRecordingService.d();
            screenRecordingService.b();
        }
    }
}

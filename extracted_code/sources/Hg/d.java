package Hg;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import com.shakebugs.shake.internal.shake.recording.ScreenRecordingService;

/* loaded from: classes4.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScreenRecordingService f6517a;

    public d(ScreenRecordingService screenRecordingService) {
        this.f6517a = screenRecordingService;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10;
        Intent intent;
        ScreenRecordingService screenRecordingService = this.f6517a;
        i10 = screenRecordingService.f41108i;
        intent = screenRecordingService.f41109j;
        screenRecordingService.a(i10, intent);
    }
}

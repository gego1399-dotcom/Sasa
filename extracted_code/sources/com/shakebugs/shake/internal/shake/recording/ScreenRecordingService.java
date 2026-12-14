package com.shakebugs.shake.internal.shake.recording;

import Hg.a;
import Hg.b;
import Hg.c;
import Hg.d;
import android.app.Service;
import android.content.Intent;
import android.content.res.Resources;
import android.hardware.display.VirtualDisplay;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.view.Surface;
import com.shakebugs.shake.internal.C2767m2;
import com.shakebugs.shake.internal.a7;
import com.shakebugs.shake.internal.b7;
import com.shakebugs.shake.internal.c7;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.d6;
import com.shakebugs.shake.internal.f7;
import com.shakebugs.shake.internal.t7;

/* loaded from: classes4.dex */
public class ScreenRecordingService extends Service {

    /* renamed from: a, reason: collision with root package name */
    private d f41100a;

    /* renamed from: b, reason: collision with root package name */
    private MediaProjection f41101b;

    /* renamed from: c, reason: collision with root package name */
    private VirtualDisplay f41102c;

    /* renamed from: d, reason: collision with root package name */
    private MediaRecorder f41103d;

    /* renamed from: e, reason: collision with root package name */
    private C2767m2 f41104e;

    /* renamed from: f, reason: collision with root package name */
    private f7 f41105f;

    /* renamed from: g, reason: collision with root package name */
    private b7 f41106g;

    /* renamed from: h, reason: collision with root package name */
    private a7 f41107h;

    /* renamed from: i, reason: collision with root package name */
    private int f41108i;

    /* renamed from: j, reason: collision with root package name */
    private Intent f41109j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f41110k = false;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d4.a("Recording service onDestroy()");
        if (this.f41110k) {
            d();
            a();
            stopSelf();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        this.f41108i = intent.getIntExtra("EXTRA_RESULT_CODE", 0);
        this.f41109j = (Intent) intent.getParcelableExtra("EXTRA_DATA");
        this.f41105f = (f7) intent.getSerializableExtra("EXTRA_DIRECTORY");
        this.f41100a = new d(this);
        this.f41104e = new C2767m2(this);
        this.f41106g = new b7(this.f41105f);
        this.f41107h = t7.F();
        Message obtainMessage = this.f41100a.obtainMessage();
        obtainMessage.arg1 = i11;
        this.f41100a.sendMessage(obtainMessage);
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        AsyncTask.execute(new c(this, 0));
    }

    private void c() {
        c7 c7Var = new c7(this);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            try {
                startForeground(23, c7Var.a(), 32);
            } catch (SecurityException unused) {
                d4.d("Screen recording feature requires android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION permission for Android version 14 or later");
                stopSelf();
                return;
            }
        } else if (i10 >= 29) {
            startForeground(23, c7Var.a(), 32);
        } else {
            startForeground(23, c7Var.a());
        }
        this.f41110k = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            MediaRecorder mediaRecorder = this.f41103d;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
            }
            MediaProjection mediaProjection = this.f41101b;
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
            MediaRecorder mediaRecorder2 = this.f41103d;
            if (mediaRecorder2 != null) {
                mediaRecorder2.release();
            }
            VirtualDisplay virtualDisplay = this.f41102c;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Exception e10) {
            d4.a("Failed to stop recording", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Intent intent) {
        if (this.f41110k) {
            d4.a("Started recording");
            try {
                MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getApplicationContext().getSystemService("media_projection");
                this.f41103d = new MediaRecorder();
                int i11 = Resources.getSystem().getDisplayMetrics().densityDpi;
                d6 d6Var = new d6(this);
                int b7 = d6Var.b();
                int a2 = d6Var.a();
                String b8 = this.f41105f.b();
                this.f41103d.setVideoSource(2);
                this.f41103d.setOutputFormat(2);
                this.f41103d.setVideoEncoder(2);
                this.f41103d.setVideoEncodingBitRate(2000000);
                this.f41103d.setVideoSize(b7, a2);
                this.f41103d.setVideoFrameRate(30);
                this.f41103d.setMaxDuration(15000);
                this.f41103d.setOutputFile(b8);
                this.f41103d.prepare();
                Surface surface = this.f41103d.getSurface();
                MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(i10, intent);
                this.f41101b = mediaProjection;
                mediaProjection.registerCallback(new a(this, surface), null);
                this.f41102c = this.f41101b.createVirtualDisplay("SCREEN_RECORDING_DISPLAY", b7, a2, i11, 2, surface, null, null);
                this.f41103d.setOnInfoListener(new b(this));
                this.f41103d.start();
            } catch (Exception e10) {
                d4.a("Start failed", e10);
            }
        }
    }

    private void a() {
        AsyncTask.execute(new c(this, 1));
    }
}

package ph;

import E1.AbstractC0262b;
import Sh.f;
import Sh.g;
import Sh.h;
import Sh.i;
import Sh.j;
import Sh.r;
import android.app.Activity;
import android.content.Context;
import android.media.AudioRecord;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lph/b;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "LSh/r;", "LSh/i;", "<init>", "()V", "mic_stream_recorder_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: ph.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4589b implements Oh.b, io.flutter.plugin.common.d, Ph.a, r, i {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f53975a;

    /* renamed from: b, reason: collision with root package name */
    public j f53976b;

    /* renamed from: c, reason: collision with root package name */
    public Context f53977c;

    /* renamed from: d, reason: collision with root package name */
    public ActivityPluginBinding f53978d;

    /* renamed from: e, reason: collision with root package name */
    public MediaRecorder f53979e;

    /* renamed from: f, reason: collision with root package name */
    public AudioRecord f53980f;

    /* renamed from: g, reason: collision with root package name */
    public MediaPlayer f53981g;

    /* renamed from: h, reason: collision with root package name */
    public final d f53982h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f53983i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f53984j;

    /* renamed from: k, reason: collision with root package name */
    public h f53985k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f53986l;
    public Thread m;
    public MethodChannel.Result n;

    /* renamed from: o, reason: collision with root package name */
    public final int f53987o;

    /* renamed from: p, reason: collision with root package name */
    public String f53988p;

    public C4589b() {
        c cVar = c.f53992e;
        d dVar = new d();
        dVar.f53996a = 44100;
        dVar.f53997b = 1;
        dVar.f53998c = 1024;
        dVar.f53999d = cVar;
        this.f53982h = dVar;
        this.f53986l = new Handler(Looper.getMainLooper());
        this.f53987o = 1001;
    }

    @Override // Sh.r
    public final boolean a(int i10, String[] permissions, int[] grantResults) {
        Intrinsics.d(permissions, "permissions");
        Intrinsics.d(grantResults, "grantResults");
        if (i10 != this.f53987o) {
            return false;
        }
        if (grantResults.length != 0 && grantResults[0] == 0) {
            MethodChannel.Result result = this.n;
            if (result != null) {
                e(result);
            }
        } else {
            MethodChannel.Result result2 = this.n;
            if (result2 != null) {
                result2.error("PERMISSION_DENIED", "Microphone permission denied", null);
            }
        }
        this.n = null;
        return true;
    }

    public final String b() {
        String str = this.f53988p;
        if (str != null) {
            return str;
        }
        Context context = this.f53977c;
        if (context == null) {
            Intrinsics.k("context");
            throw null;
        }
        String absolutePath = new File(context.getCacheDir(), "mic_stream_recording.m4a").getAbsolutePath();
        Intrinsics.c(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final void c() {
        Context context = this.f53977c;
        if (context == null) {
            Intrinsics.k("context");
            throw null;
        }
        new File(context.getCacheDir(), "mic_stream_recording.m4a");
        MediaRecorder mediaRecorder = new MediaRecorder();
        mediaRecorder.setAudioSource(1);
        mediaRecorder.setOutputFormat(2);
        mediaRecorder.setAudioEncoder(3);
        d dVar = this.f53982h;
        mediaRecorder.setAudioSamplingRate(dVar.f53996a);
        mediaRecorder.setAudioChannels(dVar.f53997b);
        mediaRecorder.setAudioEncodingBitRate(dVar.f53999d.f53995a);
        mediaRecorder.setOutputFile(b());
        mediaRecorder.prepare();
        mediaRecorder.start();
        this.f53979e = mediaRecorder;
    }

    public final void d() {
        d dVar = this.f53982h;
        if (this.f53984j) {
            return;
        }
        try {
            int max = Math.max(AudioRecord.getMinBufferSize(dVar.f53996a, dVar.f53997b == 1 ? 16 : 12, 2), dVar.f53998c);
            AudioRecord audioRecord = new AudioRecord(1, dVar.f53996a, dVar.f53997b == 1 ? 16 : 12, 2, max);
            this.f53980f = audioRecord;
            audioRecord.startRecording();
            this.f53984j = true;
            Thread thread = new Thread(new H1.j(max, this));
            this.m = thread;
            thread.start();
        } catch (Exception unused) {
            this.f53984j = false;
        }
    }

    public final void e(MethodChannel.Result result) {
        Activity activity;
        if (this.f53983i) {
            result.error("ALREADY_RECORDING", "Recording is already in progress", null);
            return;
        }
        Context context = this.f53977c;
        if (context == null) {
            Intrinsics.k("context");
            throw null;
        }
        if (F1.b.c(context, "android.permission.RECORD_AUDIO") == 0) {
            try {
                c();
                d();
                this.f53983i = true;
                result.success(null);
                return;
            } catch (Exception e10) {
                result.error("RECORDING_ERROR", "Failed to start recording: " + e10.getMessage(), null);
                return;
            }
        }
        this.n = result;
        ActivityPluginBinding activityPluginBinding = this.f53978d;
        if (activityPluginBinding != null && (activity = activityPluginBinding.getActivity()) != null) {
            AbstractC0262b.k(activity, new String[]{"android.permission.RECORD_AUDIO"}, this.f53987o);
            return;
        }
        MethodChannel.Result result2 = this.n;
        if (result2 != null) {
            result2.error("NO_ACTIVITY", "No activity available for permission request", null);
        }
        this.n = null;
    }

    public final void f() {
        this.f53984j = false;
        Thread thread = this.m;
        if (thread != null) {
            thread.interrupt();
            try {
                thread.join(1000L);
            } catch (InterruptedException unused) {
            }
        }
        this.m = null;
        AudioRecord audioRecord = this.f53980f;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
                audioRecord.release();
            } catch (Exception unused2) {
            }
        }
        this.f53980f = null;
    }

    public final String g() {
        if (this.f53983i) {
            try {
                MediaRecorder mediaRecorder = this.f53979e;
                if (mediaRecorder != null) {
                    mediaRecorder.stop();
                    mediaRecorder.release();
                }
                this.f53979e = null;
                f();
                this.f53983i = false;
                return b();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f53978d = binding;
        binding.a(this);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f53977c = context;
        f fVar = flutterPluginBinding.f47278c;
        MethodChannel methodChannel = new MethodChannel(fVar, "mic_stream_recorder");
        this.f53975a = methodChannel;
        methodChannel.b(this);
        j jVar = new j(fVar, "mic_stream_recorder/amplitude");
        this.f53976b = jVar;
        jVar.a(this);
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f53985k = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f53978d;
        if (activityPluginBinding != null) {
            activityPluginBinding.e(this);
        }
        this.f53978d = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        ActivityPluginBinding activityPluginBinding = this.f53978d;
        if (activityPluginBinding != null) {
            activityPluginBinding.e(this);
        }
        this.f53978d = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f53975a;
        if (methodChannel == null) {
            Intrinsics.k("methodChannel");
            throw null;
        }
        methodChannel.b(null);
        j jVar = this.f53976b;
        if (jVar == null) {
            Intrinsics.k("eventChannel");
            throw null;
        }
        jVar.a(null);
        g();
        f();
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        this.f53985k = (h) gVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        Object obj = call.f47338b;
        String str = call.f47337a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1073342556:
                    if (str.equals("isPlaying")) {
                        MediaPlayer mediaPlayer = this.f53981g;
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(mediaPlayer != null ? mediaPlayer.isPlaying() : false));
                        return;
                    }
                    break;
                case 133681:
                    if (str.equals("pausePlayback")) {
                        try {
                            MediaPlayer mediaPlayer2 = this.f53981g;
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.pause();
                            }
                            ((io.flutter.plugin.common.a) result).success(null);
                            return;
                        } catch (Exception e10) {
                            ((io.flutter.plugin.common.a) result).error("PAUSE_ERROR", "Failed to pause playback: " + e10.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 3443508:
                    if (str.equals("play")) {
                        String str2 = obj instanceof String ? (String) obj : null;
                        if (str2 == null || str2.length() == 0) {
                            ((io.flutter.plugin.common.a) result).error("MISSING_ARGUMENT", "File path is required for playback", null);
                            return;
                        }
                        File file = new File(str2);
                        if (!file.exists()) {
                            ((io.flutter.plugin.common.a) result).error("FILE_NOT_FOUND", "Audio file does not exist at " + file.getAbsolutePath(), null);
                            return;
                        }
                        try {
                            MediaPlayer mediaPlayer3 = this.f53981g;
                            if (mediaPlayer3 != null) {
                                mediaPlayer3.release();
                            }
                            final MediaPlayer mediaPlayer4 = new MediaPlayer();
                            mediaPlayer4.setDataSource(file.getAbsolutePath());
                            mediaPlayer4.prepare();
                            mediaPlayer4.start();
                            mediaPlayer4.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: ph.a
                                @Override // android.media.MediaPlayer.OnCompletionListener
                                public final void onCompletion(MediaPlayer mediaPlayer5) {
                                    mediaPlayer4.release();
                                    this.f53981g = null;
                                }
                            });
                            this.f53981g = mediaPlayer4;
                            ((io.flutter.plugin.common.a) result).success(null);
                            return;
                        } catch (Exception e11) {
                            ((io.flutter.plugin.common.a) result).error("PLAYBACK_ERROR", "Failed to play recording: " + e11.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 3540994:
                    if (str.equals("stop")) {
                        ((io.flutter.plugin.common.a) result).success(g());
                        return;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        this.f53988p = obj instanceof String ? (String) obj : null;
                        e(result);
                        return;
                    }
                    break;
                case 705896509:
                    if (str.equals("stopPlayback")) {
                        try {
                            MediaPlayer mediaPlayer5 = this.f53981g;
                            if (mediaPlayer5 != null) {
                                mediaPlayer5.stop();
                                mediaPlayer5.release();
                            }
                            this.f53981g = null;
                            ((io.flutter.plugin.common.a) result).success(null);
                            return;
                        } catch (Exception e12) {
                            ((io.flutter.plugin.common.a) result).error("STOP_PLAYBACK_ERROR", "Failed to stop playback: " + e12.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 948379051:
                    if (str.equals("configureRecording")) {
                        if (obj == null) {
                            ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENTS", "Configuration arguments are required", null);
                            return;
                        }
                        try {
                            Map map = obj instanceof Map ? (Map) obj : null;
                            if (map == null) {
                                return;
                            }
                            Object obj2 = map.get("sampleRate");
                            d dVar = this.f53982h;
                            if (obj2 != null) {
                                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                                int intValue = number != null ? number.intValue() : dVar.f53996a;
                                if (CollectionsKt.listOf(Integer.valueOf(JosStatusCodes.RTN_CODE_COMMON_ERROR), 16000, 22050, 44100, 48000).contains(Integer.valueOf(intValue))) {
                                    dVar.f53996a = intValue;
                                }
                            }
                            Object obj3 = map.get("channels");
                            if (obj3 != null) {
                                Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                                dVar.f53997b = Math.max(1, Math.min(2, number2 != null ? number2.intValue() : dVar.f53997b));
                            }
                            Object obj4 = map.get("bufferSize");
                            if (obj4 != null) {
                                Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
                                int intValue2 = number3 != null ? number3.intValue() : dVar.f53998c;
                                if (CollectionsKt.listOf(128, 256, 512, 1024, 2048, 4096).contains(Integer.valueOf(intValue2))) {
                                    dVar.f53998c = intValue2;
                                }
                            }
                            Object obj5 = map.get("audioQuality");
                            if (obj5 != null) {
                                Number number4 = obj5 instanceof Number ? (Number) obj5 : null;
                                int intValue3 = number4 != null ? number4.intValue() : 3;
                                c cVar = intValue3 != 0 ? intValue3 != 1 ? intValue3 != 2 ? intValue3 != 3 ? intValue3 != 4 ? c.f53992e : c.f53993f : c.f53992e : c.f53991d : c.f53990c : c.f53989b;
                                dVar.getClass();
                                dVar.f53999d = cVar;
                            }
                            ((io.flutter.plugin.common.a) result).success(null);
                            return;
                        } catch (Exception e13) {
                            ((io.flutter.plugin.common.a) result).error("CONFIGURATION_ERROR", "Failed to configure recording: " + e13.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1385449135:
                    if (str.equals("getPlatformVersion")) {
                        ((io.flutter.plugin.common.a) result).success("Android " + Build.VERSION.RELEASE);
                        return;
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f53978d = binding;
        binding.a(this);
    }
}

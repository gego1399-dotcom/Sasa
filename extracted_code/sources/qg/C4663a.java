package qg;

import A2.e;
import Cm.l;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import f4.C3271a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.C4043c;
import kg.C4044d;
import kg.EnumC4042b;
import kg.EnumC4045e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import og.InterfaceC4519a;
import q9.j;
import rg.C4720a;
import rg.C4721b;

/* renamed from: qg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4663a implements InterfaceC4664b {

    /* renamed from: a, reason: collision with root package name */
    public final C4721b f54393a;

    /* renamed from: b, reason: collision with root package name */
    public final C4720a f54394b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f54395c;

    /* renamed from: d, reason: collision with root package name */
    public C3271a f54396d;

    /* renamed from: e, reason: collision with root package name */
    public double f54397e;

    /* renamed from: f, reason: collision with root package name */
    public C4044d f54398f;

    /* renamed from: g, reason: collision with root package name */
    public Function1 f54399g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f54400h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer[] f54401i;

    /* renamed from: j, reason: collision with root package name */
    public final int f54402j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f54403k;

    /* renamed from: l, reason: collision with root package name */
    public e f54404l;
    public AudioFocusRequest m;

    public C4663a(C4721b recorderStateStreamHandler, C4720a recorderRecordStreamHandler, Context appContext) {
        Intrinsics.d(recorderStateStreamHandler, "recorderStateStreamHandler");
        Intrinsics.d(recorderRecordStreamHandler, "recorderRecordStreamHandler");
        Intrinsics.d(appContext, "appContext");
        this.f54393a = recorderStateStreamHandler;
        this.f54394b = recorderRecordStreamHandler;
        this.f54395c = appContext;
        this.f54397e = -160.0d;
        HashMap hashMap = new HashMap();
        this.f54400h = hashMap;
        Integer[] numArr = {4, 8, 3, 5, 2, 1, 0};
        this.f54401i = numArr;
        hashMap.clear();
        Object systemService = appContext.getSystemService("audio");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        for (Integer num : numArr) {
            int intValue = num.intValue();
            hashMap.put(Integer.valueOf(intValue), Integer.valueOf(audioManager.getStreamVolume(intValue)));
        }
        this.f54402j = audioManager.getMode();
        this.f54403k = audioManager.isSpeakerphoneOn();
    }

    @Override // qg.InterfaceC4664b
    public final ArrayList a() {
        C4043c c4043c;
        C3271a c3271a = this.f54396d;
        double d7 = -160.0d;
        if (c3271a != null && (c4043c = (C4043c) c3271a.f44543d) != null) {
            d7 = c4043c.f50683f;
        }
        if (d7 > this.f54397e) {
            this.f54397e = d7;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Double.valueOf(d7));
        arrayList.add(Double.valueOf(this.f54397e));
        return arrayList;
    }

    @Override // qg.InterfaceC4664b
    public final boolean b() {
        C3271a c3271a = this.f54396d;
        return (c3271a == null || ((InterfaceC4519a) c3271a.f44544e) == null || !((AtomicBoolean) c3271a.f44546g).get()) ? false : true;
    }

    @Override // qg.InterfaceC4664b
    public final void c(C4044d c4044d) {
        this.f54398f = c4044d;
        C3271a c3271a = new C3271a(c4044d, this);
        this.f54396d = c3271a;
        Intrinsics.checkNotNull(c3271a);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((ExecutorService) c3271a.f44548i).execute(new j(2, c3271a, countDownLatch));
        countDownLatch.await();
        f(c4044d, true);
    }

    @Override // qg.InterfaceC4664b
    public final void cancel() {
        C3271a c3271a = this.f54396d;
        if (c3271a != null) {
            if (!c3271a.b()) {
                l.u(((C4044d) c3271a.f44541b).f50684a);
                return;
            }
            c3271a.f44540a = true;
            if (c3271a.b()) {
                ((AtomicBoolean) c3271a.f44545f).set(false);
                ((AtomicBoolean) c3271a.f44546g).set(false);
                ((Semaphore) c3271a.f44547h).release();
            }
        }
    }

    @Override // qg.InterfaceC4664b
    public final boolean d() {
        C3271a c3271a = this.f54396d;
        return c3271a != null && c3271a.b();
    }

    @Override // qg.InterfaceC4664b
    public final void dispose() {
        e(null);
    }

    @Override // qg.InterfaceC4664b
    public final void e(Function1 function1) {
        this.f54399g = function1;
        C3271a c3271a = this.f54396d;
        if (c3271a == null) {
            i();
            return;
        }
        if (!c3271a.b()) {
            i();
            return;
        }
        C3271a c3271a2 = this.f54396d;
        if (c3271a2 == null || !c3271a2.b()) {
            return;
        }
        ((AtomicBoolean) c3271a2.f44545f).set(false);
        ((AtomicBoolean) c3271a2.f44546g).set(false);
        ((Semaphore) c3271a2.f44547h).release();
    }

    public final void f(C4044d c4044d, boolean z5) {
        Object systemService = this.f54395c.getSystemService("audio");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        if (c4044d == null) {
            return;
        }
        if (z5 && c4044d.f50698q != EnumC4042b.f50674a) {
            this.f54404l = new e(2, this);
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setUsage(1);
            builder.setContentType(1);
            AudioAttributes build = builder.build();
            AudioFocusRequest.Builder builder2 = new AudioFocusRequest.Builder(1);
            builder2.setAudioAttributes(build);
            builder2.setAcceptsDelayedFocusGain(true);
            e eVar = this.f54404l;
            Intrinsics.checkNotNull(eVar);
            builder2.setOnAudioFocusChangeListener(eVar, new Handler(Looper.getMainLooper()));
            AudioFocusRequest build2 = builder2.build();
            this.m = build2;
            Intrinsics.checkNotNull(build2);
            audioManager.requestAudioFocus(build2);
        }
        if (c4044d.f50693j) {
            g(audioManager, true);
        }
        int i10 = c4044d.n;
        if (i10 != 0) {
            audioManager.setMode(i10);
        }
        if (c4044d.m) {
            audioManager.setSpeakerphoneOn(true);
        }
    }

    public final void g(AudioManager audioManager, boolean z5) {
        int intValue;
        for (Integer num : this.f54401i) {
            int intValue2 = num.intValue();
            if (z5) {
                intValue = -100;
            } else {
                Integer num2 = (Integer) this.f54400h.get(Integer.valueOf(intValue2));
                intValue = num2 != null ? num2.intValue() : 100;
            }
            audioManager.setStreamVolume(intValue2, intValue, 0);
        }
    }

    public final void h(Exception ex) {
        Intrinsics.d(ex, "ex");
        Log.e("a", ex.getMessage(), ex);
        C4721b c4721b = this.f54393a;
        c4721b.getClass();
        c4721b.f54616c.post(new j(5, c4721b, ex));
    }

    public final void i() {
        j();
        Function1 function1 = this.f54399g;
        if (function1 != null) {
            C4044d c4044d = this.f54398f;
            function1.invoke(c4044d != null ? c4044d.f50684a : null);
        }
        this.f54399g = null;
        this.f54393a.a(EnumC4045e.f50702d);
        this.f54397e = -160.0d;
    }

    public final void j() {
        Object systemService = this.f54395c.getSystemService("audio");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        AudioFocusRequest audioFocusRequest = this.m;
        if (audioFocusRequest != null) {
            Intrinsics.checkNotNull(audioFocusRequest);
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
            this.m = null;
        }
        this.f54404l = null;
        C4044d c4044d = this.f54398f;
        if (c4044d == null) {
            return;
        }
        if (c4044d.f50693j) {
            g(audioManager, false);
        }
        if (c4044d.n != 0) {
            audioManager.setMode(this.f54402j);
        }
        if (c4044d.m) {
            audioManager.setSpeakerphoneOn(this.f54403k);
        }
    }

    @Override // qg.InterfaceC4664b
    public final void pause() {
        if (d()) {
            j();
        }
        C3271a c3271a = this.f54396d;
        if (c3271a == null || !c3271a.b()) {
            return;
        }
        ((AtomicBoolean) c3271a.f44545f).set(true);
        ((AtomicBoolean) c3271a.f44546g).set(true);
    }

    @Override // qg.InterfaceC4664b
    public final void resume() {
        if (b()) {
            f(this.f54398f, false);
        }
        C3271a c3271a = this.f54396d;
        if (c3271a == null || ((InterfaceC4519a) c3271a.f44544e) == null || !((AtomicBoolean) c3271a.f44546g).get()) {
            return;
        }
        c3271a.e();
    }
}

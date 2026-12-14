package ig;

import D0.o;
import E1.AbstractC0262b;
import Sh.f;
import android.app.Activity;
import android.content.Context;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import jg.C3944a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* renamed from: ig.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3764b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final C3944a f47168a;

    /* renamed from: b, reason: collision with root package name */
    public final f f47169b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f47170c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f47171d;

    public C3764b(C3944a c3944a, f messenger, Context appContext) {
        Intrinsics.d(messenger, "messenger");
        Intrinsics.d(appContext, "appContext");
        this.f47168a = c3944a;
        this.f47169b = messenger;
        this.f47170c = appContext;
        this.f47171d = new ConcurrentHashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        String str2 = (String) call.a("recorderId");
        if (str2 == null || str2.length() == 0) {
            ((io.flutter.plugin.common.a) result).error("record", "Call missing mandatory parameter recorderId.", null);
            return;
        }
        boolean areEqual = Intrinsics.areEqual(str, "create");
        ConcurrentHashMap concurrentHashMap = this.f47171d;
        Context context = this.f47170c;
        if (areEqual) {
            try {
                concurrentHashMap.put(str2, new C3765c(context, str2, this.f47169b));
                ((io.flutter.plugin.common.a) result).success(null);
                return;
            } catch (Exception e10) {
                ((io.flutter.plugin.common.a) result).error("record", "Cannot create recording configuration.", e10.getMessage());
                return;
            }
        }
        C3765c c3765c = (C3765c) concurrentHashMap.get(str2);
        if (c3765c == null) {
            ((io.flutter.plugin.common.a) result).error("record", "Recorder has not yet been created or has already been disposed.", null);
            return;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2122989593:
                    if (str.equals("isRecording")) {
                        c3765c.f((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case -1866158462:
                    if (str.equals("startStream")) {
                        try {
                            c3765c.l(kc.d.y(call, context), (io.flutter.plugin.common.a) result);
                            return;
                        } catch (IOException e11) {
                            ((io.flutter.plugin.common.a) result).error("record", "Cannot create recording configuration.", e11.getMessage());
                            return;
                        }
                    }
                    break;
                case -1367724422:
                    if (str.equals("cancel")) {
                        c3765c.a((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case -934426579:
                    if (str.equals("resume")) {
                        c3765c.i((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case -321287432:
                    if (str.equals("isPaused")) {
                        c3765c.e((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case 3540994:
                    if (str.equals("stop")) {
                        c3765c.n((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case 106440182:
                    if (str.equals("pause")) {
                        c3765c.h((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        try {
                            c3765c.k(kc.d.y(call, context), (io.flutter.plugin.common.a) result);
                            return;
                        } catch (IOException e12) {
                            ((io.flutter.plugin.common.a) result).error("record", "Cannot create recording configuration.", e12.getMessage());
                            return;
                        }
                    }
                    break;
                case 115944508:
                    if (str.equals("isEncoderSupported")) {
                        String str3 = (String) call.a("encoder");
                        Objects.requireNonNull(str3);
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(j.T(j.L(str3))));
                        return;
                    }
                    break;
                case 171850761:
                    if (str.equals("hasPermission")) {
                        Boolean bool = (Boolean) call.a(SentryBaseEvent.JsonKeys.REQUEST);
                        boolean booleanValue = bool != null ? bool.booleanValue() : true;
                        C3763a c3763a = new C3763a((io.flutter.plugin.common.a) result);
                        C3944a c3944a = this.f47168a;
                        Activity activity = c3944a.f50068b;
                        if (activity == null) {
                            c3763a.a(false);
                            return;
                        }
                        Intrinsics.checkNotNull(activity);
                        boolean z5 = F1.b.c(activity, "android.permission.RECORD_AUDIO") == 0;
                        if (z5 || !booleanValue) {
                            c3763a.a(z5);
                            return;
                        }
                        c3944a.f50067a = c3763a;
                        Activity activity2 = c3944a.f50068b;
                        Intrinsics.checkNotNull(activity2);
                        AbstractC0262b.k(activity2, new String[]{"android.permission.RECORD_AUDIO"}, 1001);
                        return;
                    }
                    break;
                case 806845809:
                    if (str.equals("listInputDevices")) {
                        ((io.flutter.plugin.common.a) result).success(o.u(context));
                        return;
                    }
                    break;
                case 1262423501:
                    if (str.equals("getAmplitude")) {
                        c3765c.d((io.flutter.plugin.common.a) result);
                        return;
                    }
                    break;
                case 1671767583:
                    if (str.equals("dispose")) {
                        c3765c.c();
                        concurrentHashMap.remove(str2);
                        ((io.flutter.plugin.common.a) result).success(null);
                        return;
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}

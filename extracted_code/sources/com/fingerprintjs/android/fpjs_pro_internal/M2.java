package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class M2 {

    /* renamed from: d, reason: collision with root package name */
    public static int f27261d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27262e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final L2 f27263a;

    /* renamed from: b, reason: collision with root package name */
    public final H1 f27264b;

    /* renamed from: c, reason: collision with root package name */
    public final C2010v0 f27265c;

    public M2(L2 l22, H1 h12, C2010v0 c2010v0) {
        this.f27263a = l22;
        this.f27264b = h12;
        this.f27265c = c2010v0;
    }

    public final String a() {
        int i10 = f27262e;
        f27261d = ((i10 ^ 79) + ((i10 & 79) << 1)) % 128;
        try {
            Object[] objArr = {0L, r0, r0, new G1(this.f27264b), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            Object obj = "";
            if (e10 == null) {
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 52;
                int offsetAfter = 904 - TextUtils.getOffsetAfter("", 0);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(deadChar, touchSlop, offsetAfter, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr);
            if (Result.m72isFailureimpl(invoke)) {
                int i11 = H1.f27169b;
                int i12 = i11 + 55;
                H1.f27170c = i12 % 128;
                if (i12 % 2 == 0) {
                    int i13 = 77 / 0;
                }
                H1.f27170c = (((i11 | 45) << 1) - (i11 ^ 45)) % 128;
            } else {
                int i14 = H1.f27170c;
                H1.f27169b = ((i14 & 85) + (i14 | 85)) % 128;
                obj = invoke;
            }
            String str = (String) obj;
            int i15 = H1.f27170c + 49;
            H1.f27169b = i15 % 128;
            if (i15 % 2 != 0) {
                throw null;
            }
            int i16 = f27262e + 95;
            f27261d = i16 % 128;
            if (i16 % 2 == 0) {
                return str;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final String b() {
        f27262e = (f27261d + 117) % 128;
        try {
            Object obj = null;
            Object[] objArr = {0L, r0, r0, new C2006u0(this.f27265c), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                char c2 = (char) (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                int red = 52 - Color.red(0);
                int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 904;
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(c2, red, pressedStateDuration, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr);
            if (Result.m72isFailureimpl(invoke)) {
                int i10 = C2010v0.f28481b + 117;
                C2010v0.f28480a = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            } else {
                C2010v0.f28481b = (C2010v0.f28480a + 1) % 128;
                obj = invoke;
            }
            String str = (String) obj;
            int i11 = C2010v0.f28480a;
            C2010v0.f28481b = ((i11 & 119) + (i11 | 119)) % 128;
            if (str == null) {
                int i12 = f27261d;
                f27262e = ((i12 ^ 1) + ((i12 & 1) << 1)) % 128;
                str = "";
            }
            f27262e = (f27261d + 57) % 128;
            return str;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}

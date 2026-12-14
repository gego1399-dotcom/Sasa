package C2;

import K2.C0541f;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1117q;
import a1.C1118r;
import android.content.Context;
import android.graphics.RenderNode;
import android.location.Location;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.LongSparseArray;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2836g;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import s1.AbstractC4768a;

/* renamed from: C2.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0226t {
    public static EdgeEffect a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static void b(Context context, w wVar) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            C0225s c0225s = new C0225s(wVar);
            telephonyManager.registerTelephonyCallback(wVar.f2385a, c0225s);
            telephonyManager.unregisterTelephonyCallback(c0225s);
        } catch (RuntimeException unused) {
            wVar.c(5);
        }
    }

    public static void c(v0.c cVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C1118r c1118r;
        C1117q c1117q;
        C1101a c1101a;
        Function1 function1;
        int size = longSparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            long keyAt = longSparseArray.keyAt(i10);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(keyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (c1118r = (C1118r) cVar.e().b((int) keyAt)) != null && (c1117q = c1118r.f19673a) != null && (c1101a = (C1101a) a1.t.d(c1117q.f19669d, AbstractC1110j.f19642k)) != null && (function1 = (Function1) c1101a.f19615b) != null) {
            }
        }
    }

    public static float d(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public static C0541f e(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z5) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return C0541f.f8987d;
        }
        E3.f fVar = new E3.f();
        boolean z6 = Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2;
        fVar.f3796a = true;
        fVar.f3797b = z6;
        fVar.f3798c = z5;
        return fVar.b();
    }

    public static R1.A f(Display display, int i10) {
        RoundedCorner roundedCorner;
        int i11;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i10)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i11 = 1;
            if (position != 1) {
                i11 = 2;
                if (position != 2) {
                    i11 = 3;
                    if (position != 3) {
                        throw new IllegalArgumentException(j0.f.f(position, "Invalid position: "));
                    }
                }
            }
        } else {
            i11 = 0;
        }
        return new R1.A(i11, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static boolean g(Location location) {
        return location.isMock();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = r2.fontWeightAdjustment;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface h(android.content.res.Configuration r2, android.graphics.Typeface r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L2c
            int r0 = Pa.d.a(r2)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L2c
            if (r0 == 0) goto L2c
            if (r3 == 0) goto L2c
            int r0 = r3.getWeight()
            int r2 = Pa.d.a(r2)
            int r0 = r0 + r2
            r2 = 1
            r1 = 1000(0x3e8, float:1.401E-42)
            int r2 = Ol.l.p(r0, r2, r1)
            boolean r0 = r3.isItalic()
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r3, r2, r0)
            return r2
        L2c:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.AbstractC0226t.h(android.content.res.Configuration, android.graphics.Typeface):android.graphics.Typeface");
    }

    public static void i(v0.c cVar, long[] jArr, Consumer consumer) {
        C1117q c1117q;
        String a2;
        for (long j10 : jArr) {
            C1118r c1118r = (C1118r) cVar.e().b((int) j10);
            if (c1118r != null && (c1117q = c1118r.f19673a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(cVar.f56555a.getAutofillId(), c1117q.f19672g);
                List list = (List) a1.t.d(c1117q.f19669d, a1.v.f19697A);
                if (list != null && (a2 = AbstractC4768a.a(list, "\n", null, 62)) != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new C2836g(a2)));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static float j(EdgeEffect edgeEffect, float f6, float f10) {
        try {
            return edgeEffect.onPullDistance(f6, f10);
        } catch (Throwable unused) {
            edgeEffect.onPull(f6, f10);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public static void k(LocationManager locationManager, String str, LocationRequest locationRequest, N1.d dVar, x5.h hVar) {
        locationManager.requestLocationUpdates(str, locationRequest, dVar, hVar);
    }

    public static void l(A8.a aVar, J2.i iVar) {
        LogSessionId logSessionId;
        LogSessionId a2 = iVar.a();
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (a2.equals(logSessionId)) {
            return;
        }
        ((MediaFormat) aVar.f692d).setString("log-session-id", a2.getStringId());
    }

    public static void m(RenderNode renderNode) {
        renderNode.setRenderEffect(null);
    }

    public static void n(View view) {
        view.setRenderEffect(null);
    }

    public static LocationRequest o(L1.b bVar) {
        long j10 = bVar.f9537b;
        LocationRequest.Builder quality = new LocationRequest.Builder(j10).setQuality(bVar.f9536a);
        long j11 = bVar.f9538c;
        if (j11 != -1) {
            j10 = j11;
        }
        return quality.setMinUpdateIntervalMillis(j10).setDurationMillis(Long.MAX_VALUE).setMaxUpdates(Integer.MAX_VALUE).setMinUpdateDistanceMeters(bVar.f9539d).setMaxUpdateDelayMillis(0L).build();
    }
}

package Qf;

import A0.M;
import P.O;
import P.Z;
import P.y0;
import W7.p;
import a0.C1067V;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Rect;
import android.location.Location;
import android.net.http.HttpEngine;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.Log;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.widget.TextView;
import com.huawei.hms.flutter.map.constants.Param;
import d1.C2836g;
import d1.C2843n;
import d1.D;
import d1.I;
import d1.J;
import d1.L;
import i1.C3645a;
import i1.C3649e;
import i1.InterfaceC3651g;
import i1.v;
import io.sentry.SentryReplayEvent;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile HttpEngine f12899a;

    public static HttpEngine.Builder a(HttpEngine.Builder builder, Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "omid_http_cache");
        boolean exists = file.exists();
        if (!exists) {
            try {
                exists = file.mkdirs();
            } catch (SecurityException e10) {
                com.bumptech.glide.c.l("HttpConnectionFactory: could not create cache dir: " + e10.getMessage());
            }
        }
        return (exists && file.isDirectory()) ? builder.setStoragePath(file.getAbsolutePath()).setEnableHttpCache(3, SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE) : builder;
    }

    public static HttpURLConnection b(Context context, URL url) {
        if (f12899a == null) {
            synchronized (b.class) {
                try {
                    if (f12899a == null) {
                        Context applicationContext = context.getApplicationContext();
                        f12899a = a(new HttpEngine.Builder(applicationContext), applicationContext).build();
                    }
                } finally {
                }
            }
        }
        return (HttpURLConnection) f12899a.openConnection(url);
    }

    public static final void c(CursorAnchorInfo.Builder builder, J j10, C5365c c5365c) {
        if (c5365c.e()) {
            return;
        }
        float f6 = c5365c.f58661b;
        C2843n c2843n = j10.f41636b;
        int e10 = c2843n.e(f6);
        int e11 = c2843n.e(c5365c.f58663d);
        if (e10 > e11) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(j10.d(e10), c2843n.f(e10), j10.e(e10), c2843n.b(e10));
            if (e10 == e11) {
                return;
            } else {
                e10++;
            }
        }
    }

    public static final void d(CursorAnchorInfo.Builder builder, J j10, C5365c c5365c) {
        if (c5365c.e()) {
            return;
        }
        float f6 = c5365c.f58661b;
        C2843n c2843n = j10.f41636b;
        int e10 = c2843n.e(f6);
        int e11 = c2843n.e(c5365c.f58663d);
        if (e10 > e11) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(j10.d(e10), c2843n.f(e10), j10.e(e10), c2843n.b(e10));
            if (e10 == e11) {
                return;
            } else {
                e10++;
            }
        }
    }

    public static int e(HandwritingGesture handwritingGesture, p pVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        pVar.invoke(new C3645a(fallbackText, 1));
        return 5;
    }

    public static AccessibilityNodeInfo.AccessibilityAction f() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float g(VelocityTracker velocityTracker, int i10) {
        return velocityTracker.getAxisVelocity(i10);
    }

    public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static int j(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i10, i11, i12);
    }

    public static int k(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i10, i11, i12);
    }

    public static boolean l(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static boolean m(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isRequestFromAccessibilityTool();
    }

    public static void n(long j10, C2836g c2836g, boolean z5, p pVar) {
        if (z5) {
            int i10 = L.f41646c;
            int i11 = (int) (j10 >> 32);
            int i12 = (int) (j10 & 4294967295L);
            int codePointBefore = i11 > 0 ? Character.codePointBefore(c2836g, i11) : 10;
            int codePointAt = i12 < c2836g.f41673b.length() ? Character.codePointAt(c2836g, i12) : 10;
            if (Hf.c.M(codePointBefore) && (Hf.c.L(codePointAt) || Hf.c.K(codePointAt))) {
                do {
                    i11 -= Character.charCount(codePointBefore);
                    if (i11 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(c2836g, i11);
                    }
                } while (Hf.c.M(codePointBefore));
                j10 = D.b(i11, i12);
            } else if (Hf.c.M(codePointAt) && (Hf.c.L(codePointBefore) || Hf.c.K(codePointBefore))) {
                do {
                    i12 += Character.charCount(codePointAt);
                    if (i12 == c2836g.f41673b.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(c2836g, i12);
                    }
                } while (Hf.c.M(codePointAt));
                j10 = D.b(i11, i12);
            }
        }
        int i13 = (int) (4294967295L & j10);
        pVar.invoke(new Y.h(new InterfaceC3651g[]{new v(i13, i13), new C3649e(L.d(j10), 0)}));
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int o(P.Z r16, android.view.inputmethod.HandwritingGesture r17, a0.C1067V r18, T0.c1 r19, W7.p r20) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qf.b.o(P.Z, android.view.inputmethod.HandwritingGesture, a0.V, T0.c1, W7.p):int");
    }

    public static boolean p(Z z5, PreviewableHandwritingGesture previewableHandwritingGesture, C1067V c1067v, CancellationSignal cancellationSignal) {
        I i10;
        C2836g c2836g = z5.f11759j;
        if (c2836g != null) {
            y0 d7 = z5.d();
            if (Intrinsics.areEqual(c2836g, (d7 == null || (i10 = d7.f11994a.f41635a) == null) ? null : i10.f41625a)) {
                if (previewableHandwritingGesture instanceof SelectGesture) {
                    SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
                    if (c1067v != null) {
                        long G5 = Hf.c.G(z5, M.B(selectGesture.getSelectionArea()), selectGesture.getGranularity() != 1 ? 0 : 1);
                        Z z6 = c1067v.f19484d;
                        if (z6 != null) {
                            z6.f(G5);
                        }
                        Z z10 = c1067v.f19484d;
                        if (z10 != null) {
                            z10.e(L.f41645b);
                        }
                        if (!L.c(G5)) {
                            c1067v.u(false);
                            c1067v.r(O.f11680a);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteGesture) {
                    DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
                    if (c1067v != null) {
                        long G10 = Hf.c.G(z5, M.B(deleteGesture.getDeletionArea()), deleteGesture.getGranularity() != 1 ? 0 : 1);
                        Z z11 = c1067v.f19484d;
                        if (z11 != null) {
                            z11.e(G10);
                        }
                        Z z12 = c1067v.f19484d;
                        if (z12 != null) {
                            z12.f(L.f41645b);
                        }
                        if (!L.c(G10)) {
                            c1067v.u(false);
                            c1067v.r(O.f11680a);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
                    SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
                    if (c1067v != null) {
                        long l10 = Hf.c.l(z5, M.B(selectRangeGesture.getSelectionStartArea()), M.B(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() != 1 ? 0 : 1);
                        Z z13 = c1067v.f19484d;
                        if (z13 != null) {
                            z13.f(l10);
                        }
                        Z z14 = c1067v.f19484d;
                        if (z14 != null) {
                            z14.e(L.f41645b);
                        }
                        if (!L.c(l10)) {
                            c1067v.u(false);
                            c1067v.r(O.f11680a);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
                    if (c1067v != null) {
                        long l11 = Hf.c.l(z5, M.B(deleteRangeGesture.getDeletionStartArea()), M.B(deleteRangeGesture.getDeletionEndArea()), deleteRangeGesture.getGranularity() != 1 ? 0 : 1);
                        Z z15 = c1067v.f19484d;
                        if (z15 != null) {
                            z15.e(l11);
                        }
                        Z z16 = c1067v.f19484d;
                        if (z16 != null) {
                            z16.f(L.f41645b);
                        }
                        if (!L.c(l11)) {
                            c1067v.u(false);
                            c1067v.r(O.f11680a);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new Y.g(0, c1067v));
                }
                return true;
            }
        }
        return false;
    }

    public static void q(PendingIntent pendingIntent) {
        try {
            pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        } catch (PendingIntent.CanceledException e10) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e10);
        }
    }

    public static void r(AccessibilityEvent accessibilityEvent, boolean z5) {
        accessibilityEvent.setAccessibilityDataSensitive(z5);
    }

    public static void s(AccessibilityNodeInfo accessibilityNodeInfo, boolean z5) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(z5);
    }

    public static void t(EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(CollectionsKt.listOf(SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class, JoinOrSplitGesture.class, InsertGesture.class, RemoveSpaceGesture.class));
        editorInfo.setSupportedHandwritingGesturePreviews(ArraysKt.o0(new Class[]{SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class}));
    }

    public static void u(TextView textView, int i10, float f6) {
        textView.setLineHeight(i10, f6);
    }

    public static void v(ActivityOptions activityOptions, boolean z5) {
        activityOptions.setShareIdentityEnabled(z5);
    }

    public static HashMap w(Location location) {
        if (location == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Param.LATITUDE, Double.valueOf(location.getLatitude()));
        hashMap.put(Param.LONGITUDE, Double.valueOf(location.getLongitude()));
        hashMap.put("timestamp", Long.valueOf(location.getTime()));
        int i10 = Build.VERSION.SDK_INT;
        hashMap.put("is_mocked", Boolean.valueOf(i10 >= 31 ? location.isMock() : location.isFromMockProvider()));
        if (location.hasAltitude()) {
            hashMap.put(Param.ALTITUDE, Double.valueOf(location.getAltitude()));
        }
        if (location.hasVerticalAccuracy()) {
            hashMap.put("altitude_accuracy", Float.valueOf(location.getVerticalAccuracyMeters()));
        }
        if (location.hasAccuracy()) {
            hashMap.put(Param.ACCURACY, Double.valueOf(location.getAccuracy()));
        }
        if (location.hasBearing()) {
            hashMap.put("heading", Double.valueOf(location.getBearing()));
        }
        if (location.hasBearingAccuracy()) {
            hashMap.put("heading_accuracy", Float.valueOf(location.getBearingAccuracyDegrees()));
        }
        if (location.hasSpeed()) {
            hashMap.put(Param.SPEED, Double.valueOf(location.getSpeed()));
        }
        if (location.hasSpeedAccuracy()) {
            hashMap.put("speed_accuracy", Double.valueOf(location.getSpeedAccuracyMetersPerSecond()));
        }
        if (location.getExtras() != null) {
            if (location.getExtras().containsKey("geolocator_mslAltitude")) {
                hashMap.put(Param.ALTITUDE, Double.valueOf(location.getExtras().getDouble("geolocator_mslAltitude")));
            }
            if (location.getExtras().containsKey("geolocator_mslSatelliteCount")) {
                hashMap.put("gnss_satellite_count", Double.valueOf(location.getExtras().getDouble("geolocator_mslSatelliteCount")));
            }
            if (location.getExtras().containsKey("geolocator_mslSatellitesUsedInFix")) {
                hashMap.put("gnss_satellites_used_in_fix", Double.valueOf(location.getExtras().getDouble("geolocator_mslSatellitesUsedInFix")));
            }
            if (i10 >= 34 && location.hasMslAltitude()) {
                hashMap.put(Param.ALTITUDE, Double.valueOf(location.getMslAltitudeMeters()));
                if (location.hasMslAltitudeAccuracy()) {
                    hashMap.put("altitude_accuracy", Float.valueOf(location.getMslAltitudeAccuracyMeters()));
                }
            }
        }
        return hashMap;
    }
}

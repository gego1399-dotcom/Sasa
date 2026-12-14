package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.text.TextUtils;
import android.util.TypedValue;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bJ\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownMockedLocationsInfoProvider;", "", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownMockedLocationInfo;", "getFrameworkLastKnownMockedLocationsInfo", "()Ljava/util/List;", "getGoogleLastKnownMockedLocationInfo", "()Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownMockedLocationInfo;", "Lcom/fingerprintjs/android/fpjs_pro/config/Config;", "config", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownMockedLocationsInfoResult;", "getLastKnownMockedLocationsInfo", "(Lcom/fingerprintjs/android/fpjs_pro/config/Config;)Ljava/util/List;", "Landroid/location/Location;", "", "elapsedTimeMs", "(Landroid/location/Location;)J", "", "providerName", "toLastKnownMockedLocationInfo", "(Landroid/location/Location;Ljava/lang/String;)Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownMockedLocationInfo;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Landroid/location/LocationManager;", "frameworkLocationManager", "Landroid/location/LocationManager;", "Companion", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.r2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1996r2 {

    /* renamed from: c, reason: collision with root package name */
    private static final a f28381c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static int f28382d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28383e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Context f28384a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f28385b;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/r2$a;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.r2$a */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public C1996r2(Context context, LocationManager locationManager) {
        this.f28384a = context;
        this.f28385b = locationManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00d8, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.C1996r2.f28383e;
        com.fingerprintjs.android.fpjs_pro_internal.C1996r2.f28382d = ((r0 & 37) + (r0 | 37)) % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cf, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.C1996r2.f28383e = (com.fingerprintjs.android.fpjs_pro_internal.C1996r2.f28382d + 51) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cd, code lost:
    
        if (com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.l(r0) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00c6, code lost:
    
        if (com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.l(r0) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(java.lang.Object[] r27, int r28, int r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1996r2.b(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    public static final /* synthetic */ LocationManager c(C1996r2 c1996r2) {
        int i10 = f28383e;
        int i11 = ((i10 | 49) << 1) - (i10 ^ 49);
        f28382d = i11 % 128;
        int i12 = i11 % 2;
        LocationManager locationManager = c1996r2.f28385b;
        if (i12 == 0) {
            return locationManager;
        }
        throw null;
    }

    public final C1959j0 a() {
        try {
            Object[] objArr = {0L, r0, r0, new C1981n2(this), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(-1815327613);
            if (e10 == null) {
                char capsMode = (char) (TextUtils.getCapsMode("", 0, 0) + 40619);
                int resolveOpacity = 52 - Drawable.resolveOpacity(0, 0);
                int i10 = (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 222;
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(capsMode, resolveOpacity, i10, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
            }
            C1959j0 c1959j0 = (C1959j0) b(new Object[]{(Location) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr), null), P28427.L0.f27423e.vD14832N6715()}, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), -1986610517, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), 1986610517);
            int i11 = f28383e;
            f28382d = (((i11 | 57) << 1) - (i11 ^ 57)) % 128;
            return c1959j0;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}

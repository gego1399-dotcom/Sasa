package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.hardware.SensorManager;
import android.location.Geocoder;
import android.location.LocationManager;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import io.sentry.SentryBaseEvent;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/getRightG17489;", "", "M", "j"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class getRightG17489 {

    /* renamed from: N, reason: collision with root package name */
    public static final C1932d3 f28123N = new C1932d3(false, 1500, 30, 5000, false, 1500, 30, 5000, true, true, 100, 1, false, true);

    /* renamed from: O, reason: collision with root package name */
    public static final P28427.C1892x0 f28124O = P28427.C1892x0.f27725e;

    /* renamed from: A, reason: collision with root package name */
    public final Z0 f28125A;

    /* renamed from: B, reason: collision with root package name */
    public final I1 f28126B;

    /* renamed from: C, reason: collision with root package name */
    public final Object f28127C;

    /* renamed from: D, reason: collision with root package name */
    public final Object f28128D;

    /* renamed from: E, reason: collision with root package name */
    public final Object f28129E;

    /* renamed from: F, reason: collision with root package name */
    public final D0 f28130F;

    /* renamed from: G, reason: collision with root package name */
    public final B0 f28131G;

    /* renamed from: H, reason: collision with root package name */
    public final C2004t2 f28132H;

    /* renamed from: I, reason: collision with root package name */
    public final C2022y0 f28133I;

    /* renamed from: J, reason: collision with root package name */
    public final Z f28134J;

    /* renamed from: K, reason: collision with root package name */
    public final M4296 f28135K;

    /* renamed from: L, reason: collision with root package name */
    public final C1962j3 f28136L;

    /* renamed from: a, reason: collision with root package name */
    public final List f28137a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28138b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28139c;

    /* renamed from: d, reason: collision with root package name */
    public final List f28140d;

    /* renamed from: e, reason: collision with root package name */
    public final UserManager f28141e;

    /* renamed from: f, reason: collision with root package name */
    public final SensorManager f28142f;

    /* renamed from: g, reason: collision with root package name */
    public final PackageManager f28143g;

    /* renamed from: h, reason: collision with root package name */
    public final ContentResolver f28144h;

    /* renamed from: i, reason: collision with root package name */
    public final String f28145i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC2017x f28146j;

    /* renamed from: k, reason: collision with root package name */
    public final String f28147k;

    /* renamed from: l, reason: collision with root package name */
    public final String f28148l;
    public final Qj.g m;
    public final C2003t1 n;

    /* renamed from: o, reason: collision with root package name */
    public final A2 f28149o;

    /* renamed from: p, reason: collision with root package name */
    public final M2 f28150p;

    /* renamed from: q, reason: collision with root package name */
    public final C1932d3 f28151q;

    /* renamed from: r, reason: collision with root package name */
    public final P28427 f28152r;

    /* renamed from: s, reason: collision with root package name */
    public final T0 f28153s;

    /* renamed from: t, reason: collision with root package name */
    public final x3 f28154t;
    public final Object u;

    /* renamed from: v, reason: collision with root package name */
    public final C1996r2 f28155v;

    /* renamed from: w, reason: collision with root package name */
    public final A3 f28156w;

    /* renamed from: x, reason: collision with root package name */
    public final pC2922 f28157x;

    /* renamed from: y, reason: collision with root package name */
    public final D3 f28158y;

    /* renamed from: z, reason: collision with root package name */
    public final P0 f28159z;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/location/LocationManager;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/location/LocationManager;"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SafeWithTimeoutProContext, LocationManager> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28167c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(1);
            this.f28167c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LocationManager invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            Object systemService = this.f28167c.getSystemService(Param.LOCATION);
            if (systemService instanceof LocationManager) {
                return (LocationManager) systemService;
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/hardware/SensorManager;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/hardware/SensorManager;"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SafeWithTimeoutProContext, SensorManager> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28168c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(1);
            this.f28168c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SensorManager invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            Object systemService = this.f28168c.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService);
            return (SensorManager) systemService;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<SafeWithTimeoutProContext, String> {

        /* renamed from: d, reason: collision with root package name */
        public static int f28169d;

        /* renamed from: e, reason: collision with root package name */
        public static int f28170e;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28171c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(1);
            this.f28171c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            File cacheDir = this.f28171c.getCacheDir();
            Intrinsics.checkNotNull(cacheDir);
            String absolutePath = cacheDir.getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
            return absolutePath;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/content/ContentResolver;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/content/ContentResolver;"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<SafeWithTimeoutProContext, ContentResolver> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28172c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(1);
            this.f28172c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ContentResolver invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            ContentResolver contentResolver = this.f28172c.getContentResolver();
            Intrinsics.checkNotNull(contentResolver);
            return contentResolver;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/os/UserManager;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/os/UserManager;"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<SafeWithTimeoutProContext, UserManager> {

        /* renamed from: d, reason: collision with root package name */
        public static int f28173d;

        /* renamed from: e, reason: collision with root package name */
        public static int f28174e;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28175c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(1);
            this.f28175c = context;
        }

        public static int component9() {
            int i10 = f28173d;
            int i11 = i10 % 9788187;
            f28173d = i10 + 1;
            if (i11 != 0) {
                return f28174e;
            }
            int myUid = Process.myUid();
            f28174e = myUid;
            return myUid;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserManager invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            Object systemService = this.f28175c.getSystemService(SentryBaseEvent.JsonKeys.USER);
            Intrinsics.checkNotNull(systemService);
            return (UserManager) systemService;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/content/pm/PackageManager;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/content/pm/PackageManager;"}, k = 3, mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<SafeWithTimeoutProContext, PackageManager> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28176c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(1);
            this.f28176c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageManager invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            PackageManager packageManager = this.f28176c.getPackageManager();
            Intrinsics.checkNotNull(packageManager);
            return packageManager;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/location/Geocoder;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/location/Geocoder;"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<SafeWithTimeoutProContext, Geocoder> {

        /* renamed from: d, reason: collision with root package name */
        public static int f28177d;

        /* renamed from: e, reason: collision with root package name */
        public static int f28178e;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28179c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(1);
            this.f28179c = context;
        }

        public static int D8871() {
            int i10 = f28177d;
            int i11 = i10 % 7318464;
            f28177d = i10 + 1;
            if (i11 != 0) {
                return f28178e;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f28178e = uptimeMillis;
            return uptimeMillis;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Geocoder invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            return new Geocoder(this.f28179c, Locale.US);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<SafeWithTimeoutProContext, String> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28180c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(1);
            this.f28180c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            ApplicationInfo applicationInfo = this.f28180c.getApplicationInfo();
            Intrinsics.checkNotNull(applicationInfo);
            String str = ((PackageItemInfo) applicationInfo).packageName;
            Intrinsics.checkNotNull(str);
            return str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/net/ConnectivityManager;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/net/ConnectivityManager;"}, k = 3, mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<SafeWithTimeoutProContext, ConnectivityManager> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f28181c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(1);
            this.f28181c = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConnectivityManager invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
            Object systemService = this.f28181c.getSystemService("connectivity");
            if (systemService instanceof ConnectivityManager) {
                return (ConnectivityManager) systemService;
            }
            return null;
        }
    }

    public getRightG17489(final Context context, List list, String str, boolean z5, List list2, boolean z6, long j10, UserManager userManager, SensorManager sensorManager, PackageManager packageManager, ContentResolver contentResolver, ConnectivityManager connectivityManager, String str2, LocationManager locationManager, TelephonyManager telephonyManager, Geocoder geocoder, String str3, InterfaceC2017x interfaceC2017x, String str4, String str5, Qj.g gVar, C2003t1 c2003t1, A2 a2, M2 m22, C1932d3 c1932d3, P28427 p28427, T0 t02, x3 x3Var, Object obj, getAutofillType getautofilltype, C1996r2 c1996r2, A3 a32, pC2922 pc2922, D3 d32, P0 p02, Z0 z02, C1952h3 c1952h3, String str6, C1968l c1968l, I1 i12, Object obj2, Object obj3, Object obj4, H0 h02, D0 d02, B0 b0, bh bhVar, C2004t2 c2004t2, C2022y0 c2022y0, Z z10, M4296 m4296, C1962j3 c1962j3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        char c2;
        int i13;
        UserManager userManager2;
        char c4;
        SensorManager sensorManager2;
        char c10;
        PackageManager packageManager2;
        int i14;
        char c11;
        ContentResolver contentResolver2;
        int i15;
        ConnectivityManager connectivityManager2;
        Integer num;
        Long l10;
        String str7;
        LocationManager locationManager2;
        TelephonyManager telephonyManager2;
        int i16;
        Geocoder geocoder2;
        int i17;
        String str8;
        int i18;
        String str9;
        String str10;
        InterfaceC2017x interfaceC2017x2;
        Qj.g gVar2;
        ContentResolver contentResolver3;
        SensorManager sensorManager3;
        Qj.g gVar3;
        C2003t1 c2003t12;
        M2 m23;
        x3 x3Var2;
        T0 t03;
        Object obj5;
        C1996r2 c1996r22;
        pC2922 pc29222;
        D3 d33;
        P0 p03;
        P0 p04;
        String str11;
        pC2922 pc29223;
        C1968l c1968l2;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        I1 i19;
        Object obj10;
        C2004t2 c2004t22;
        C2022y0 c2022y02;
        C2022y0 c2022y03;
        Z z11;
        Z z12;
        M4296 m42962;
        M4296 m42963;
        C1962j3 c1962j32;
        if ((i10 & 128) != 0) {
            i13 = -1815327613;
            try {
                Object[] objArr = {0L, r8, r8, new e(context), 7, null};
                Boolean bool = Boolean.FALSE;
                Object e10 = am.e(-1815327613);
                if (e10 == null) {
                    char jumpTapTimeout = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 40619);
                    int doubleTapTimeout = 52 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    c2 = 3;
                    int gidForName = Process.getGidForName("") + 223;
                    Class cls = Long.TYPE;
                    Class cls2 = Boolean.TYPE;
                    e10 = am.c(jumpTapTimeout, doubleTapTimeout, gidForName, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
                } else {
                    c2 = 3;
                }
                userManager2 = (UserManager) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr), null);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } else {
            c2 = 3;
            i13 = -1815327613;
            userManager2 = userManager;
        }
        if ((i10 & 256) != 0) {
            b bVar = new b(context);
            Object[] objArr2 = new Object[6];
            objArr2[5] = null;
            objArr2[4] = 7;
            objArr2[c2] = bVar;
            Boolean bool2 = Boolean.FALSE;
            objArr2[2] = bool2;
            objArr2[1] = bool2;
            objArr2[0] = 0L;
            Object e11 = am.e(i13);
            if (e11 == null) {
                char indexOf = (char) (TextUtils.indexOf("", "", 0) + 40619);
                int combineMeasuredStates = 52 - View.combineMeasuredStates(0, 0);
                c4 = 5;
                int modifierMetaStateMask = 221 - ((byte) KeyEvent.getModifierMetaStateMask());
                Class cls3 = Long.TYPE;
                Class cls4 = Boolean.TYPE;
                e11 = am.c(indexOf, combineMeasuredStates, modifierMetaStateMask, -1707113179, "setPivotYN16904", new Class[]{cls3, cls4, cls4, Function1.class, Integer.TYPE, Object.class});
            } else {
                c4 = 5;
            }
            sensorManager2 = (SensorManager) component13.vD14832N6715((N14263A23323) ((Method) e11).invoke(null, objArr2), null);
        } else {
            c4 = 5;
            sensorManager2 = sensorManager;
        }
        if ((i10 & 512) != 0) {
            f fVar = new f(context);
            Object[] objArr3 = new Object[6];
            objArr3[c4] = null;
            objArr3[4] = 7;
            objArr3[c2] = fVar;
            Boolean bool3 = Boolean.FALSE;
            objArr3[2] = bool3;
            objArr3[1] = bool3;
            objArr3[0] = 0L;
            Object e12 = am.e(i13);
            if (e12 == null) {
                char makeMeasureSpec = (char) (40619 - View.MeasureSpec.makeMeasureSpec(0, 0));
                int indexOf2 = TextUtils.indexOf("", "", 0) + 52;
                c10 = 2;
                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 222;
                Class cls5 = Long.TYPE;
                Class cls6 = Boolean.TYPE;
                e12 = am.c(makeMeasureSpec, indexOf2, longPressTimeout, -1707113179, "setPivotYN16904", new Class[]{cls5, cls6, cls6, Function1.class, Integer.TYPE, Object.class});
            } else {
                c10 = 2;
            }
            packageManager2 = (PackageManager) component13.vD14832N6715((N14263A23323) ((Method) e12).invoke(null, objArr3), null);
        } else {
            c10 = 2;
            packageManager2 = packageManager;
        }
        if ((i10 & 1024) != 0) {
            d dVar = new d(context);
            c11 = 4;
            Object[] objArr4 = new Object[6];
            objArr4[c4] = null;
            objArr4[4] = 7;
            objArr4[c2] = dVar;
            Boolean bool4 = Boolean.FALSE;
            objArr4[c10] = bool4;
            objArr4[1] = bool4;
            objArr4[0] = 0L;
            Object e13 = am.e(i13);
            if (e13 == null) {
                char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 40619);
                int lastIndexOf = 51 - TextUtils.lastIndexOf("", '0', 0, 0);
                i14 = 0;
                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 223;
                Class cls7 = Long.TYPE;
                Class cls8 = Boolean.TYPE;
                e13 = am.c(maximumFlingVelocity, lastIndexOf, packedPositionChild, -1707113179, "setPivotYN16904", new Class[]{cls7, cls8, cls8, Function1.class, Integer.TYPE, Object.class});
            } else {
                i14 = 0;
            }
            contentResolver2 = (ContentResolver) component13.vD14832N6715((N14263A23323) ((Method) e13).invoke(null, objArr4), null);
        } else {
            i14 = 0;
            c11 = 4;
            contentResolver2 = contentResolver;
        }
        if ((i10 & 2048) != 0) {
            i iVar = new i(context);
            i15 = 40620;
            Object[] objArr5 = new Object[6];
            objArr5[c4] = null;
            objArr5[c11] = 7;
            objArr5[c2] = iVar;
            Boolean bool5 = Boolean.FALSE;
            objArr5[c10] = bool5;
            objArr5[1] = bool5;
            objArr5[i14] = 0L;
            Object e14 = am.e(i13);
            if (e14 == null) {
                char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(i14) + 40620);
                int minimumFlingVelocity = 52 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                int lastIndexOf2 = 221 - TextUtils.lastIndexOf("", '0');
                Class cls9 = Long.TYPE;
                Class cls10 = Boolean.TYPE;
                e14 = am.c(bitsPerPixel, minimumFlingVelocity, lastIndexOf2, -1707113179, "setPivotYN16904", new Class[]{cls9, cls10, cls10, Function1.class, Integer.TYPE, Object.class});
            }
            connectivityManager2 = (ConnectivityManager) component13.vD14832N6715((N14263A23323) ((Method) e14).invoke(null, objArr5), null);
        } else {
            i15 = 40620;
            connectivityManager2 = connectivityManager;
        }
        if ((i10 & 4096) != 0) {
            h hVar = new h(context);
            Object[] objArr6 = new Object[6];
            objArr6[c4] = null;
            objArr6[c11] = 7;
            objArr6[c2] = hVar;
            Boolean bool6 = Boolean.FALSE;
            objArr6[c10] = bool6;
            objArr6[1] = bool6;
            objArr6[i14] = 0L;
            Object e15 = am.e(i13);
            if (e15 == null) {
                char packedPositionChild2 = (char) (ExpandableListView.getPackedPositionChild(0L) + i15);
                int i20 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 51;
                num = 7;
                l10 = 0L;
                int lastIndexOf3 = 221 - TextUtils.lastIndexOf("", '0', i14);
                Class cls11 = Long.TYPE;
                Class cls12 = Boolean.TYPE;
                e15 = am.c(packedPositionChild2, i20, lastIndexOf3, -1707113179, "setPivotYN16904", new Class[]{cls11, cls12, cls12, Function1.class, Integer.TYPE, Object.class});
            } else {
                num = 7;
                l10 = 0L;
            }
            str7 = (String) component13.vD14832N6715((N14263A23323) ((Method) e15).invoke(null, objArr6), null);
        } else {
            num = 7;
            l10 = 0L;
            str7 = str2;
        }
        if ((i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0) {
            a aVar = new a(context);
            Object[] objArr7 = new Object[6];
            objArr7[c4] = null;
            objArr7[c11] = num;
            objArr7[c2] = aVar;
            Boolean bool7 = Boolean.FALSE;
            objArr7[c10] = bool7;
            objArr7[1] = bool7;
            objArr7[0] = l10;
            Object e16 = am.e(i13);
            if (e16 == null) {
                char longPressTimeout2 = (char) (40619 - (ViewConfiguration.getLongPressTimeout() >> 16));
                int blue = 52 - Color.blue(0);
                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 222;
                Class cls13 = Long.TYPE;
                Class cls14 = Boolean.TYPE;
                e16 = am.c(longPressTimeout2, blue, keyRepeatDelay, -1707113179, "setPivotYN16904", new Class[]{cls13, cls14, cls14, Function1.class, Integer.TYPE, Object.class});
            }
            locationManager2 = (LocationManager) component13.vD14832N6715((N14263A23323) ((Method) e16).invoke(null, objArr7), null);
        } else {
            locationManager2 = locationManager;
        }
        if ((i10 & 16384) != 0) {
            Function1<SafeWithTimeoutProContext, TelephonyManager> function1 = new Function1<SafeWithTimeoutProContext, TelephonyManager>() { // from class: com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.6

                /* renamed from: d, reason: collision with root package name */
                public static final char[] f28160d;

                /* renamed from: e, reason: collision with root package name */
                public static final long f28161e;

                /* renamed from: f, reason: collision with root package name */
                public static int f28162f;

                /* renamed from: g, reason: collision with root package name */
                public static int f28163g;

                /* renamed from: h, reason: collision with root package name */
                public static final byte[] f28164h = null;

                /* renamed from: i, reason: collision with root package name */
                public static final byte[] f28165i = null;

                static {
                    f();
                    e();
                    f28162f = 0;
                    f28163g = 1;
                    char[] cArr = new char[2156];
                    ByteBuffer.wrap("\u007f\n#DÇJk\\\u000f\u001e³[WTûj\u009fiCnç~\u008ba/qÓ;w\u0002\u001b\n¿\u0011c\u0002\u0007\u001a«\tO2ó\u0013\u00978;&ß<\u0083;'Â\u007f\n#DÇJk\\\u000f\u001e³[WTûj\u009fiCnç~\u008ba/qÓ;w\u0013\u001b\u0007¿\u0005c\u0015\u0007 «\u001eO1ó>\u0097(;\"ß9«À÷\u008e\u0013\u0080¿\u0096ÛÔg\u0091\u0083\u009e/ K£\u0097¤3´_«û»\u0007ñ£ÚÏÝkÑ·Ù\u0090\u009eÌÇ(Â\u0084Íà\u008a\\Å¸À\u0014öpì¬ð\bæd©Àê<\u009f\u0098\u009bô\u009eP\u0087\u008c\u008dè\u0098D\u0086 \u008a\u001cºx¾Ô¶0½l©ÈA$O\u007f\n#EÇ[kI\u000f\u001e³XW\\û(\u009f}Czçx\u008bbRñ\u000e¾ê F²\"å\u009e´z©Ö\u0090²Øn\u0083Ê\u009e¦\u0086\u0002\u0092G·\u001bîÿöSô7í\u008bóoâÃ\u0094§â{óßç³À\u0017Òë¼O\u009a#²\u0087¼[¬\u0018\fDB H\fXhVÔ\u00150\u0013\u009ccø{${\u0080xìzHy´\r\u007fW#OÇ\u0001kH\u000f^³SWOû(\u009f\u007fCmçs\u008b`/vÓ\rw\u0007\u001b1¿\u001bc\u0015\u0007\u000b«%O%ó\"\u00978;g\u008euÒm6#\u009ajþ|Bq¦m\n\nn]²O\u0016QzBÞT\"/\u0086%ê\u0013N9\u00927ö)Z\u0007¾\u0007\u0002\u0000f\u001aÊF\u008fÈÓ\u00917\u0094\u009b\u009bÿ\u0087C\u009b§\u0094\u000bëo£³£\u0017·{ÿß·#Ï\u0087ÃëÂOÕ\u0093\u009c÷Î[×b¾>°Ú±v½\u0012§®½\u007fy#a\u007f\n#SÇVkY\u000fE³YWVû)\u009foCaçy\u008b=/wÓ\u0001w\u000e\u001b\u001b¿#c=\u0007R«\u0014O$ó!\u0097>;{ß>\u00837'ÉËÖoÛ\u0013Û·ß@¦\u001cÿøúTõ0é\u008cõhúÄ\u0085 Ã|ÍØÕ´\u0091\u0010Ûì\u00adH¢$·\u0080\u008f\\\u00918þ\u0094¦p\u009fÌ\u008f¨\u0097\u007f\n#SÇVkY\u000fE³YWVû)\u009faCaçu\u008b=/uÓ\rw\u0001\u001b\u0000¿\u0010c\u001d\u0007\n«,O\fó<\u00979;9ß-\u0083v'ÔËÍ\u0084ÍØ\u0083<\u008d\u0090\u009bôÙH\u0095¬\u0099\u0000¬d¿¸¨\u001c¥p°Ô\u00ad(×\u007fW#OÇ\u0001kH\u000fD³UWWûb\u009f#C`çx\u008ba/m\u007fK#EÇNkY\u000fT³\u0012WUûc\u009fy\u0084/Øu<x\u0090`ôwH6¬x\u0000JdD¸H\u001cApNÔO(5\u008c#à&D#\u0002D^JºM\u0016PrMÎU\r9Q!µo\u00194}-Á=%1\u0089\u001dí\u00001\u0012\u0095Wù\u0011]\u0016¡d\u0005xifÍz\u0011}ueÙa=]\u0081GåW\u007fB#EÇAkS\u007fU#EÇ]kY\u000fX³OWOû(\u009f~Cqçd\u008b</{Ó\u0000wM\u001b\n¿\u0010c\u0012\u0007\n«\u001dOoó+\u0097;;#ßs\u0083>'ÆËÉoÌ\u0013ë·Ô[Îÿð£ßGýëï\u008fÿ3ø×þ{\u0094\u001f\u0088Ã\u009a\u007fU#EÇ]kY\u000fX³OWOû(\u009f~Cqçd\u008b</{Ó\u0000wM\u001b\n¿\u0010c\u0012\u0007\n«\u001dOoó+\u0097;;#ßs\u0083>'ÆËÉoÌ\u0013ë·Ô[Îÿð£ßGùëï\u008fÿ3ø×ô{\u0094\u007fU#EÇ]kY\u000fX³OWOû(\u009f~Cqçd\u008b</{Ó\u0000wM\u001b\n¿\u0010c\u0012\u0007\n«\u001dOoó>\u0097$;xß>\u0083)'ÎEU\u0019Eý]QY5X\u0089OmOÁ(¥~yqÝd±<\u0015{é\u0000MM!\n\u0085\u0010Y\u0012=\n\u0091\u001duoÉ>\u00ad$\u0001xå1¹9\u001dÄ\u007fU#EÇ]kY\u000fX³OWOû(\u009f~Cqçd\u008b</{Ó\u0000wM\u001b\n¿\u0010c\u0012\u0007\n«\u001dOoó>\u0097$;xß0\u0083;'Ä\u007fU#EÇ]kY\u000fX³OWOû(\u009f~Cqçd\u008b</{Ó\u0000wM\u001b\n¿\u0010c\u0012\u0007\n«\u001dOoó>\u0097$;xß0\u00836'Ä\u007fS#BÇ@kR\u000fB³Z¸\u0018äB\u0000O¬WÈ@t\u0001\u0090D<{X{\u0084o iLeèxÍX\u0091IuKÙY½]\u0001BåUI~-r¤_ø\u0006\u001c\u0003°\fÔ\u0010h\f\u008c\u0003 |D>\u0098/<#P*ô)\bF¬YÀIdK¸\nÜ]pF\u0094z(}Lqàt\u0004{X ü\u0081\u0010\u008e´\u008fÈ\u0095l\u0083\u0080\u0086$\u008fx¦\u009c¿0\u00adT²è¬\f¼ \u009dÄÒ\u0018Ü¼Ðä¡¸ý\\áðï\u0094þ(øÌâ`\u0082\u0004ÊØÊ|Þ\u0010\u008f´\u0086Hàì \u0080²$ñøº\u009c¡0µÔ\u0083h\u0088\fÎ \u008dD\u0084\u0018\u009a¼aPhôp\u0088f,6ÀbdG8EÜ@pN\u0014M¨DL\u001eà>\u0084)U\u008e\tÒíÎAÀ%Ñ\u0099×}ÍÑ\u00adµåiåÍñ¡ \u0005©ùÏ]\u008f1\u009d\u0095ÞI\u009c-\u008c\u0081\u009deªÙ¥½¿\u0011½õª©¹\rQá\bEZ9Y\u009dYq^Õn\u0089smxÁ ¥f\u0019w\u007f\n#SÇVkY\u000fE³YWVû)\u009faCaçu\u008b$/-ÓKw\u0000\u001b\u0002¿\u001ac\u0005\u0007\u001b«%O ó%\u0097/;:ß\u0002\u00831'ÉËÖoÌ\u0013Æ·Õ[ßÿæ£åG¢ëé\u008fá3ì×µ{\u0095\u001f\u0082\u007f\n#EÇ[kI\u000f\u001e³UWUûo\u009fyC'ç~\u008b|/pÓ\u0010wM\u001b\r¿\u0019c\u001f\u0007\n«\u001eO2ó)\u00979; ß4\u0083;'ÂË\u008coÛ\u0013×Pp\fWèSDA N\u009cAx]Ô}°plt\u0013^O@«J\u0007JcPßE;[\u007fF#HÇ]kE\u000f\\³UWNûkÃ=\u009f%{k×0³)\u000f9ë5G\u0019#\u0004ÿ\u0016[S7\u001c\u0093\u0016oxË`§g\u0003z./r>\u0096<:.^uâv\u00067s\u0087/\u0080Ë\u0084g\u008a\u0003\u0086¿\u0090[\u009dn´2³Ö·z¹\u001eµ¢£F®ê¯\u008e\u0083RÆö×\u007fB#EÇAkO\u000fC³UWXûY\u009fuC0ç!\u008bM//ÓP\u007fW#OÇ\u0001kZ\u000fC³SW_ûs\u009fnC|ç9\u008b\u007f/vÓ\u0000w\u0006\u001b\u0002\u00989Ä+ +\u007f@#MÇZkF\u000fP³HWTût\u007fd#PÇ_k\n\u000fc³IWUûr\u009fdCeçr\u008b2/\u007fÓ\u000bw\u0011\u001bN¿6c\u0018\u0007\r«\u0015O,ó)\u00ad\u0091ñ»\u0015¾¹\u00adÝ«a \u0085ª)ÓM«\u0091¹5©YÇý\u008e\u0001ä¥ÿÉ÷mô±¥Õìyà\u009dÆ!\u0099EÆé\u009b\r\u009e\u007fd#NÇKkX\u000f^³UW_û&\u009f^CLç\\\u008b2/{Ó\u0011w\n\u001b\u0002¿\u0001cP\u0007\u0019«\u0015O3ól\u00973;nßk\u0083\u0007'\u0091Ë\u0096\u007fW#OÇ\u0001kB\u000fP³NW_ûq\u009flCzçr\u007fB#OÇCkN\u000fW³UWHûn\u007fS#BÇ@kR\u000f\t³\n\u007fW#AÇAkI\u000fY³I\u007fW#OÇ\u0001kZ\u000fC³SW_ûs\u009fnC|ç9\u008bp/kÓ\u0005w\r\u001b\n\u007fW#OÇ\u0001kA\u000fT³NWUûc\u009faC&çf\u008bw/tÓ\u0011\u007f\u0014ð¹¬¡Hïä·\u0080º<±Ø t\u009a\u0010\u0086m\u008f\u007fW#OÇ\u0001kH\u000fD³UWWûb\u009f#Cxçe\u008b}/}Ó\u0011w\u0000\u001b\u001axK$]ÀKlN\bf´LP\u000bü8\u007fW#OÇ\u0001kH\u000fD³UWWûb\u009f#Cnç~\u008b|/~Ó\u0001w\u0011\u001b\u001e¿\u0007c\u0019\u0007\u0011«\u000e\u007fB#EÇAkO\u000fC³UWXû)\u009f~Clç|\u008b=/~Ó\u0001w\r\u001b\u000b¿\u0007c\u0019\u0007\u001cóã¯äKàçî\u0083â?ôÛùwø\u0013ÔÏ\u0091k\u0080\u0007\u009c£Ë_¡û©\u0097\u00903¬ïé\u008bè'ôÃ\u0087\u007f\u0088\u001b\u0084·\u0092S\u008e\u000f\u0090«eG\\ãp\u009f-;$æºº½^¹ò·\u0096»*\u00adÎ bÑ\u0006\u0092Ú\u009f~\u0080\u0012\u008d¶\u008dJùîÄ\u0082å&éúã\u009e¨2åÖÜjÚ\u000eÖ¢ÜFÌ\u001aÃ>CbD\u0086@*NNBòT\u0016Yº(Þz\u0002k¦yÊkn \u0092S6\u0012Z@þ\u0002\"\u0013F\u0011ê\u0003\u000ex²{Ö:ÆÀ\u009aÍ~ÂÒÏ¶ß\nÛî\u0096B÷&ëúá^Ê2÷\u0096ëj\u008eÎ\u008e¢\u0082\u0006\u0092Ú\u00ad¾\u0085\u0012ÀöõJá.®\u0082±f±:¿\u009eWrIÖHªi\u000eIâ\u0004F1\u007fW#OÇ\u0001kH\u000f^³SWOûj\u009fbCiçs\u008bw/k\u007fW#OÇ\u0001kH\u000f^³SWOûo\u009f`Ciçp\u008bw/7Ó\u0006w\u0016\u001b\u0007¿\u0019c\u0014\u0007Q«\u001cO(ó\"\u0097,;3ß/\u0083('ÕËËoÇ\u0013À\u007fç#ÍÇÈkÛ\u000fÝ³ÖWÜû¨\u009föC³ç¢pÄ,ÜÈ\u0092dÛ\u0000×¼ÆXÄôñ\u0090°Lÿèí\u0084ò úÜ\u009bx\u0091\u0014\u0084°Èl\u008a\b\u0088P \f´è\u00adD¯ í\u007fL#NÇFk^\u000f\u001f³OWMûe\u009f#Cyçr\u008b\u007f/lÓIw\u0013\u001b\u001c¿\u001ac\u0000\u0007\fû\\§MCJïW\u008b\u00177\\ÓD\u007f \u001bhÇacv\u000ft«zW\tó\u0012\u009f\u0015¤æø÷\u001cð°íÔ\u00adhý\u008cï \u009aDÙ\u0098Û<ÎPÅôô\bµ¬°À±d¢¸°Ü¬'n{\u007f\u009fx3eW%ëu\u000fg£\u0012Ç[\u001bQ¿IÓwwG\u008b;/7C'ç&;>_<\u007fW#OÇ\u0001kA\u000fT³NWUûc\u009faC&çv\u008b|/}Ó\u0016w\f\u001b\u0007¿\u0011c^\u0007\u000e«\u001fO,ó9\u0097/ó\u0083¯\u009bKÕç\u009c\u0083\u008a?\u0087Û\u009bwü\u0013¨Ï¹k®\u0007³£ã_ÑûÁ\u0097Þ3þïÊ\u008bÊ'ÃÃð¤òøê\u001c¤°àÔðhô\u008c° ÁDÝ\u0098Ä<ÞPÓô\u0092\b§¬¯À¥d·¸°Ü¨p¯\u0094\u0096(\u0080L\u0080à\u0087\u007fW#OÇ\u0001kZ\u000fC³SW_ûs\u009fnC|ç9\u008bp/lÓ\rw\u000f\u001b\n¿[c\u0016\u0007\u0016«\u0014O&ó)\u00979;&ß/\u00831'ÉËÖ\u007fW#OÇ\u0001kY\u000fH³OWOûc\u009f`C&çu\u008bg/pÓ\bw\u0007\u001b@¿\u0013c\u0019\u0007\u0011«\u001dO$ó>\u0097;;$ß4\u00836'Ó\u007fW#OÇ\u0001kY\u000fH³OWOûc\u009f`CWçr\u008bj/mÓJw\u0001\u001b\u001b¿\u001cc\u001c\u0007\u001b«TO'ó%\u0097%;1ß8\u0083*'×ËÐoÀ\u0013Ú·Ç\u007fW#OÇ\u0001k\\\u000fT³RW_ûi\u009f\u007fC&çu\u008bg/pÓ\bw\u0007\u001b@¿\u0013c\u0019\u0007\u0011«\u001dO$ó>\u0097;;$ß4\u00836'Ó-°q¨\u0095æ9»]³áµ\u0005¸©\u008eÍ\u0098\u0011°µ\u0094Ù\u0099}\u0095\u0081î%ªIëíç1þUôùù\u001d\u0088¡ÍÅÅiß\u008dÝÑÚu2\u00995=<A:å:\t-\u007f\r³\u0017ï\u001e\u007f\u001fsÍ\u000b{W5³;\u001f-{oÇ<#/\u008f\u001aë\t7&\u0093\u0016ÿ\n[\u0018§p%fy(\u009d&10Uré#\r8¡\tÅ\n\u0019\u0001½\u000fÑQu\u0017\u0089i-|Agå{9}]}ñr\u0015r©GÍBaT\u0085HÙPi¨5æÑè}þ\u0019¼¥íAöíÇ\u0089ÄUÏñÁ\u009d\u009f9ÜÅ£a¯\rµ©³æaº/^!ò7\u0096u*$Î?b\u000e\u0006\rÚ\u0006~\b\u0012V¶\u0003Jjîe\u0082p&z\u007f\n#SÇVkY\u000f\u001e³MW^ûk\u009fxCWçc\u008b`/xÓ\u0007w\u0006Òª\u008eójöÆù¢å\u001eùúöV\u00892ÁîÁJÕ&\u009d\u0082Õ~\u00adÚ¡¶\u00ad\u0012\u008aÎ½ª¾\u0006¶â\u008d^\u0083:\u0088\u0096©r\u0099.\u009d\u008aefwÂn¾K\u001abö{RH\u000eUê\u0001FY\"^bb>,Ú\"v4\u0012v®6J æ\u001a\u0082:^\u0007ú\u000f\u0096\twö+¸Ï¶c \u0007â»¢_´ó\u008e\u0097®K\u0080ï\u0082\u0083\u0083'\u0080\u007f\n#DÇJk\\\u000f\u001e³OWTûe\u009ffCmçc\u008b=/{Ó\u0017w\u0017\u001b\b¿\u001ac\u001c\u0007\u001b«\u001fO3ó(\u007f\n#SÇVkY\u000fE³YWVû)\u009faCaçu\u008b=/uÓ\rw\u0001\u001b\f¿\u0006c\u0004\u0007\u0019«\u0015O-ó(\u0097.;$ß\u0002\u00832'ÉËËo\u0087\u0013Ç·Ü\u007f\n#DÇJk\\\u000f\u001e³^WHûr\u009flCkçt\u008bw\u007f\n#DÇJk\\\u000f\u001e³^WHûr\u009fjCqçe\u008b}IØ\u0015\u0096ñ\u0098]\u008e9Ì\u0085\u008ca\u009aÍ ©²u¿Ñ¢½®\u007f\n#DÇJk\\\u000f\u001e³^WHûr\u009fbCzç~\u008bw\u007f\n#DÇJk\\\u000f\u001e³^WHûr\u009f{Ceçd\u008bu\u007f\n#DÇJk\\\u000f\u001e³^WHûr\u009f}Coçv\u008b{/iÓ\u0007\u007f\n#DÇJk\\\u000f\u001e³^WHûr\u009fRCaçz\u008bw\u0012\u0080NÎªÄ\u0006ÔbÚÞ\u0099:Õ\u0096ãòð.ì\u008añæ÷Bò¾\u008a\u001a\u009avËÒÑ\u000e\u0082j\u0097Æß\"©\u009eµúµV·\u007f\n#MÇAk^\u000f\u001e³KWRûh\u009fiCgç`\u008ba/6Ó&w\u0010\u001b\u001a¿&c\u0018\u0007\u001e«\bO$ó(\u0097\r;9ß1\u0083<'ÂËÐÛ\u001f\u0087EcHÏP«G\u0017\u0006óG_|;hçrCp/s\u008b\u007f~º\"éÆæj¥\u000e¤ü\u0015 ODBèZ\u008cM0\fÔWx|\u001c~Àqd'\b`¬gP\u000bô\u000f\u007fB#RÇNkF\u000f]³SWXû(\u009fjCgç{\u008bv/\u007fÓ\rw\u0010\u001b\u0006¿[c\u0003\u0007\u0010\u007fI#IÇMkm\u000f}³yWhûY\u009foC{çc\u008b</jÓ\u000b\u007f\n#EÇ[kI\u000f\u001e³QW^ûb\u009fdCiçH\u008bq/vÓ\u0000w\u0006\u001b\r¿\u0006c^\u0007\u0007«\u0017O-äO¸D\\RðG\u0094J(@ÌR`m\u0004nØsk\u008c7ÃÓÝ\u007fÏ\u001b\u0098§×CÒïõ\u008båWúóâ\u007f\n#DÇNk^\u000fP³\u0013W_ûi\u009fzCfç{\u008b}/xÓ\u0000w\u0010\u001bA¿[c\u0014\u0007\u000f«UO ó<\u0097;;%ßs\u0083 'ÊËÎ\u007f\n#PÇ]kE\u000fR³\u0013WXûv\u009fxCaçy\u008bt/v\u007fb#OÇCkN\u000fW³UWHûn\f\fPB´H\u0018X|VÀ\u0015$P\u0088iìx0m\u0094>ød\\m \r\u0004\u0003h\u0001Ì\u001f\u0010\u0013t\nØS<$\u0080?ä?H\u007f¬kðqTÂ¸Ë\u001cÂ`\u009cÄØ(Ñ\u008càÐô4æ\u0098úüþ@è¤é\bÎl\u0086°\u008b\u0014\u009cx\u0081Ü\u0096 ¯\u0084 ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
                    f28160d = cArr;
                    f28161e = -1536027515310955744L;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:4:0x002b). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.String a(byte r6, int r7, int r8) {
                    /*
                        int r6 = r6 * 2
                        int r0 = r6 + 1
                        int r7 = r7 * 3
                        int r7 = 4 - r7
                        int r8 = r8 + 103
                        byte[] r0 = new byte[r0]
                        byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.AnonymousClass6.f28165i
                        r2 = 0
                        if (r1 != 0) goto L15
                        r4 = r6
                        r8 = r7
                        r3 = r2
                        goto L2b
                    L15:
                        r3 = r8
                        r8 = r7
                        r7 = r3
                        r3 = r2
                    L19:
                        byte r4 = (byte) r7
                        r0[r3] = r4
                        if (r3 != r6) goto L24
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r2)
                        return r6
                    L24:
                        int r3 = r3 + 1
                        r4 = r1[r8]
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L2b:
                        int r4 = -r4
                        int r7 = r7 + 1
                        int r8 = r8 + r4
                        r5 = r8
                        r8 = r7
                        r7 = r5
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.AnonymousClass6.a(byte, int, int):java.lang.String");
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0177  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0178  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void b(char r27, int r28, int r29, java.lang.Object[] r30) {
                    /*
                        Method dump skipped, instructions count: 385
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.AnonymousClass6.b(char, int, int, java.lang.Object[]):void");
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:4:0x0032). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void d(int r6, short r7, short r8, java.lang.Object[] r9) {
                    /*
                        int r8 = r8 + 97
                        int r6 = r6 * 3
                        int r6 = 3 - r6
                        int r7 = r7 * 3
                        int r0 = 4 - r7
                        byte[] r0 = new byte[r0]
                        int r7 = 3 - r7
                        r1 = 0
                        byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.AnonymousClass6.f28164h
                        if (r2 != 0) goto L18
                        r8 = r6
                        r4 = r1
                        r3 = r2
                        r2 = r7
                        goto L32
                    L18:
                        r3 = r1
                    L19:
                        byte r4 = (byte) r8
                        int r6 = r6 + 1
                        r0[r3] = r4
                        if (r3 != r7) goto L28
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r1)
                        r9[r1] = r6
                        return
                    L28:
                        int r3 = r3 + 1
                        r4 = r2[r6]
                        r5 = r8
                        r8 = r6
                        r6 = r4
                        r4 = r3
                        r3 = r2
                        r2 = r5
                    L32:
                        int r6 = -r6
                        int r2 = r2 + r6
                        int r6 = r2 + 6
                        r2 = r8
                        r8 = r6
                        r6 = r2
                        r2 = r3
                        r3 = r4
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.AnonymousClass6.d(int, short, short, java.lang.Object[]):void");
                }

                public static void e() {
                    f28164h = new byte[]{100, 102, -35, 107, -6, 5, -3};
                }

                public static void f() {
                    f28165i = new byte[]{27, 93, -102, 30};
                }

                /* JADX WARN: Can't wrap try/catch for region: R(31:160|(1:162)(1:358)|163|164|(3:166|(1:168)(1:356)|169)(1:357)|170|171|(1:173)(1:355)|174|(9:(5:176|(1:178)|179|180|(22:182|183|184|(1:186)|187|(1:189)(4:308|(1:310)|311|312)|190|(2:306|307)(5:194|(8:197|198|(1:200)(1:303)|201|202|(2:301|302)(3:204|(5:206|(1:208)|209|210|(2:212|213)(1:297))(2:299|300)|298)|214|195)|304|305|215)|216|(2:217|(4:219|(7:221|(1:292)(15:225|226|227|228|229|230|231|232|233|234|235|236|(1:238)(1:279)|239|(2:241|242)(2:277|278))|291|288|284|285|278)|293|294)(2:295|296))|243|244|245|246|247|248|(1:250)|251|252|253|254|(7:256|257|258|259|(1:261)|262|263)(6:268|258|259|(0)|262|263)))|247|248|(0)|251|252|253|254|(0)(0))|313|(10:316|317|(1:319)(1:348)|320|321|(2:323|(2:325|(7:327|(5:329|330|(1:332)|333|334)|336|(1:338)(1:342)|339|340|341))(3:343|344|345))|346|347|341|314)|349|350|(1:352)(1:354)|353|183|184|(0)|187|(0)(0)|190|(1:192)|306|307|216|(3:217|(0)(0)|294)|243|244|245|246) */
                /* JADX WARN: Code restructure failed: missing block: B:276:0x3623, code lost:
                
                    r0 = r68 & (-152);
                    r5 = r13 & 151;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:335:0x286e, code lost:
                
                    if (((r5 & r8) | (r8 ^ r5)) != 0) goto L282;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:425:0x06a1, code lost:
                
                    if (r5 == false) goto L61;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:427:0x06a6, code lost:
                
                    if (r5 == false) goto L61;
                 */
                /* JADX WARN: Removed duplicated region for block: B:102:0x0f36  */
                /* JADX WARN: Removed duplicated region for block: B:115:0x1025 A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:119:0x1108  */
                /* JADX WARN: Removed duplicated region for block: B:123:0x12de  */
                /* JADX WARN: Removed duplicated region for block: B:143:0x1560  */
                /* JADX WARN: Removed duplicated region for block: B:156:0x16a0 A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:160:0x178a A[Catch: all -> 0x37db, TRY_ENTER, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:186:0x2a17 A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:189:0x2a5f  */
                /* JADX WARN: Removed duplicated region for block: B:219:0x33d1  */
                /* JADX WARN: Removed duplicated region for block: B:250:0x352c A[Catch: all -> 0x3564, TryCatch #5 {all -> 0x3564, blocks: (B:248:0x351d, B:250:0x352c, B:251:0x3567), top: B:247:0x351d, outer: #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:256:0x3604  */
                /* JADX WARN: Removed duplicated region for block: B:261:0x366f A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:268:0x360a  */
                /* JADX WARN: Removed duplicated region for block: B:295:0x34bc A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:308:0x2a62 A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:359:0x375a  */
                /* JADX WARN: Removed duplicated region for block: B:361:0x1683 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:363:0x110f  */
                /* JADX WARN: Removed duplicated region for block: B:394:0x1060  */
                /* JADX WARN: Removed duplicated region for block: B:398:0x0fa6 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:400:0x0de0  */
                /* JADX WARN: Removed duplicated region for block: B:410:0x0b4b A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:56:0x0a51  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0b91 A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0be0  */
                /* JADX WARN: Removed duplicated region for block: B:80:0x0c9f  */
                /* JADX WARN: Removed duplicated region for block: B:95:0x0d64 A[Catch: all -> 0x37db, TryCatch #9 {all -> 0x37db, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0135, B:21:0x02b5, B:23:0x02c2, B:24:0x0305, B:30:0x0524, B:32:0x0531, B:33:0x0566, B:38:0x0787, B:40:0x078d, B:41:0x07c9, B:57:0x0a53, B:59:0x0a60, B:60:0x0aa1, B:67:0x0b84, B:69:0x0b91, B:70:0x0bd5, B:93:0x0d57, B:95:0x0d64, B:96:0x0d9d, B:103:0x0f38, B:105:0x0f45, B:106:0x0f85, B:113:0x1016, B:115:0x1025, B:116:0x1062, B:127:0x13d9, B:129:0x13e6, B:130:0x1427, B:144:0x1562, B:146:0x156f, B:147:0x15b0, B:154:0x169a, B:156:0x16a0, B:157:0x16dc, B:160:0x178a, B:162:0x179b, B:163:0x17de, B:171:0x1938, B:173:0x1945, B:174:0x198a, B:176:0x1993, B:178:0x19ac, B:179:0x19ec, B:184:0x2a0a, B:186:0x2a17, B:187:0x2a56, B:198:0x2f67, B:200:0x2f74, B:201:0x2fb6, B:259:0x3662, B:261:0x366f, B:262:0x36a9, B:206:0x3097, B:208:0x30a4, B:209:0x30e0, B:308:0x2a62, B:310:0x2a7b, B:311:0x2aba, B:317:0x26d7, B:319:0x26e4, B:320:0x2735, B:330:0x2763, B:332:0x2773, B:333:0x27b1, B:417:0x0633, B:419:0x0640, B:420:0x0680, B:430:0x070b, B:432:0x0718, B:433:0x0754, B:443:0x03d1, B:445:0x03de, B:446:0x0417), top: B:5:0x00e5 }] */
                /* JADX WARN: Removed duplicated region for block: B:99:0x0dda  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.Object[] vD14832N6715(android.content.Context r67, int r68, int r69, int r70) {
                    /*
                        Method dump skipped, instructions count: 14308
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getRightG17489.AnonymousClass6.vD14832N6715(android.content.Context, int, int, int):java.lang.Object[]");
                }

                public final TelephonyManager i(SafeWithTimeoutProContext safeWithTimeoutProContext) {
                    Object systemService;
                    int i21 = f28162f + 59;
                    f28163g = i21 % 128;
                    int i22 = i21 % 2;
                    Context context2 = context;
                    if (i22 == 0) {
                        systemService = context2.getSystemService("phone");
                        int i23 = 14 / 0;
                        if (!(systemService instanceof TelephonyManager)) {
                            return null;
                        }
                    } else {
                        systemService = context2.getSystemService("phone");
                        if (!(systemService instanceof TelephonyManager)) {
                            return null;
                        }
                    }
                    f28162f = (f28163g + 21) % 128;
                    return (TelephonyManager) systemService;
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ TelephonyManager invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
                    int i21 = f28163g + 13;
                    f28162f = i21 % 128;
                    SafeWithTimeoutProContext safeWithTimeoutProContext2 = safeWithTimeoutProContext;
                    if (i21 % 2 != 0) {
                        i(safeWithTimeoutProContext2);
                        throw null;
                    }
                    TelephonyManager i22 = i(safeWithTimeoutProContext2);
                    f28162f = (f28163g + 85) % 128;
                    return i22;
                }
            };
            Object[] objArr8 = new Object[6];
            objArr8[c4] = null;
            objArr8[c11] = num;
            objArr8[c2] = function1;
            Boolean bool8 = Boolean.FALSE;
            objArr8[c10] = bool8;
            objArr8[1] = bool8;
            objArr8[0] = l10;
            Object e17 = am.e(i13);
            if (e17 == null) {
                char c12 = (char) (40619 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)));
                int normalizeMetaState = 52 - KeyEvent.normalizeMetaState(0);
                int i21 = 222 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                Class cls15 = Long.TYPE;
                Class cls16 = Boolean.TYPE;
                e17 = am.c(c12, normalizeMetaState, i21, -1707113179, "setPivotYN16904", new Class[]{cls15, cls16, cls16, Function1.class, Integer.TYPE, Object.class});
            }
            telephonyManager2 = (TelephonyManager) component13.vD14832N6715((N14263A23323) ((Method) e17).invoke(null, objArr8), null);
        } else {
            telephonyManager2 = telephonyManager;
        }
        if ((i10 & 32768) != 0) {
            g gVar4 = new g(context);
            i16 = 32768;
            Object[] objArr9 = new Object[6];
            objArr9[c4] = null;
            objArr9[c11] = num;
            objArr9[c2] = gVar4;
            Boolean bool9 = Boolean.FALSE;
            objArr9[c10] = bool9;
            objArr9[1] = bool9;
            objArr9[0] = l10;
            Object e18 = am.e(i13);
            if (e18 == null) {
                char c13 = (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 40618);
                int indexOf3 = TextUtils.indexOf((CharSequence) "", '0', 0) + 53;
                int mode = View.MeasureSpec.getMode(0) + 222;
                Class cls17 = Long.TYPE;
                Class cls18 = Boolean.TYPE;
                e18 = am.c(c13, indexOf3, mode, -1707113179, "setPivotYN16904", new Class[]{cls17, cls18, cls18, Function1.class, Integer.TYPE, Object.class});
            }
            geocoder2 = (Geocoder) component13.vD14832N6715((N14263A23323) ((Method) e18).invoke(null, objArr9), null);
        } else {
            i16 = 32768;
            geocoder2 = geocoder;
        }
        if ((i10 & 65536) != 0) {
            c cVar = new c(context);
            Object[] objArr10 = new Object[6];
            objArr10[c4] = null;
            objArr10[c11] = num;
            objArr10[c2] = cVar;
            Boolean bool10 = Boolean.FALSE;
            objArr10[c10] = bool10;
            objArr10[1] = bool10;
            objArr10[0] = l10;
            Object e19 = am.e(i13);
            if (e19 == null) {
                i17 = 65536;
                char rgb = (char) (Color.rgb(0, 0, 0) + 16817835);
                int lastIndexOf4 = 51 - TextUtils.lastIndexOf("", '0', 0, 0);
                int indexOf4 = 222 - TextUtils.indexOf("", "", 0);
                Class cls19 = Long.TYPE;
                Class cls20 = Boolean.TYPE;
                e19 = am.c(rgb, lastIndexOf4, indexOf4, -1707113179, "setPivotYN16904", new Class[]{cls19, cls20, cls20, Function1.class, Integer.TYPE, Object.class});
            } else {
                i17 = 65536;
            }
            str8 = (String) component13.vD14832N6715((N14263A23323) ((Method) e19).invoke(null, objArr10), null);
        } else {
            i17 = 65536;
            str8 = str3;
        }
        InterfaceC2017x f12 = (i10 & 131072) != 0 ? new F1() : interfaceC2017x;
        if ((i10 & 262144) != 0) {
            i18 = 131072;
            str9 = "2.14.0";
        } else {
            i18 = 131072;
            str9 = str4;
        }
        String vD14832N6715 = (i10 & 524288) != 0 ? P28427.P0.f27455e.vD14832N6715() : str5;
        if ((i10 & 1048576) != 0) {
            int i22 = C2011v1.f28484c;
            Qj.g gVar5 = C2011v1.f28483b;
            str10 = str9;
            int i23 = i22 + 109;
            interfaceC2017x2 = f12;
            C2011v1.f28485d = i23 % 128;
            if (i23 % 2 == 0) {
                throw null;
            }
            gVar2 = gVar5;
        } else {
            str10 = str9;
            interfaceC2017x2 = f12;
            gVar2 = gVar;
        }
        C2003t1 c2003t13 = (i10 & 2097152) != 0 ? new C2003t1() : c2003t1;
        A2 a22 = (i10 & 4194304) != 0 ? (A2) S.a(new Object[]{context}, M.D8871(), M.D8871(), M.D8871(), M.D8871(), 1420279594, -1420279594) : a2;
        if ((i10 & 8388608) != 0) {
            c2003t12 = c2003t13;
            gVar3 = gVar2;
            L2 l22 = (L2) S.a(new Object[]{context}, M.D8871(), M.D8871(), M.D8871(), M.D8871(), 283081823, -283081818);
            contentResolver3 = contentResolver2;
            H1 h12 = (H1) S.a(new Object[]{context}, M.D8871(), M.D8871(), M.D8871(), M.D8871(), 1893414200, -1893414196);
            sensorManager3 = sensorManager2;
            C2010v0 c2010v0 = new C2010v0();
            int i24 = S.f27777b;
            m23 = new M2(l22, h12, c2010v0);
            int i25 = ((i24 | 71) << 1) - (i24 ^ 71);
            S.f27778c = i25 % 128;
            if (i25 % 2 == 0) {
                int i26 = 82 / 0;
            }
        } else {
            contentResolver3 = contentResolver2;
            sensorManager3 = sensorManager2;
            gVar3 = gVar2;
            c2003t12 = c2003t13;
            m23 = m22;
        }
        C1932d3 c1932d32 = (i10 & 16777216) != 0 ? f28123N : c1932d3;
        P28427 p284272 = (i10 & 33554432) != 0 ? f28124O : p28427;
        T0 t04 = (i10 & 67108864) != 0 ? new T0(context, connectivityManager2) : t02;
        x3 x3Var3 = (i10 & 134217728) != 0 ? new x3() : x3Var;
        if ((i10 & 268435456) != 0) {
            Object e20 = am.e(-1435961106);
            if (e20 == null) {
                x3Var2 = x3Var3;
                t03 = t04;
                e20 = am.c((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 53 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 110 - Color.red(0), -1550110392, null, new Class[0]);
            } else {
                x3Var2 = x3Var3;
                t03 = t04;
            }
            obj5 = ((Constructor) e20).newInstance(null);
        } else {
            x3Var2 = x3Var3;
            t03 = t04;
            obj5 = obj;
        }
        getAutofillType getautofilltype2 = (i10 & 536870912) != 0 ? new getAutofillType(context, locationManager2, geocoder2) : getautofilltype;
        C1996r2 c1996r23 = (i10 & 1073741824) != 0 ? new C1996r2(context, locationManager2) : c1996r2;
        A3 a33 = (i10 & LinearLayoutManager.INVALID_OFFSET) != 0 ? new A3(context) : a32;
        if ((i11 & 1) != 0) {
            c1996r22 = c1996r23;
            pc29222 = new pC2922(getautofilltype2, a33);
        } else {
            c1996r22 = c1996r23;
            pc29222 = pc2922;
        }
        D3 d34 = (i11 & 2) != 0 ? new D3(getautofilltype2, a33, z6, j10) : d32;
        if ((i11 & 4) != 0) {
            d33 = d34;
            p03 = new P0(telephonyManager2);
        } else {
            d33 = d34;
            p03 = p02;
        }
        Z0 azVar = (i11 & 8) != 0 ? new az(str8) : z02;
        C1952h3 c1952h32 = (i11 & 16) != 0 ? new C1952h3() : c1952h3;
        if ((i11 & 32) != 0) {
            p04 = p03;
            str11 = P28427.C1907z0.f27741e.vD14832N6715();
        } else {
            p04 = p03;
            str11 = str6;
        }
        if ((i11 & 64) != 0) {
            pc29223 = pc29222;
            c1968l2 = new C1968l(azVar, str11, c1952h32);
        } else {
            pc29223 = pc29222;
            c1968l2 = c1968l;
        }
        I1 i110 = (i11 & 128) != 0 ? new I1(c1968l2) : i12;
        if ((i11 & 256) != 0) {
            Object e21 = am.e(473909140);
            obj6 = ((Constructor) (e21 == null ? am.c((char) TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 52, View.MeasureSpec.getSize(0), 365727282, null, new Class[0]) : e21)).newInstance(null);
        } else {
            obj6 = obj2;
        }
        if ((i11 & 512) != 0) {
            Object D8871 = uH18377.D8871(-87023767);
            if (D8871 == null) {
                obj7 = obj6;
                D8871 = uH18377.setPivotYN16904(Color.blue(0) + 60, TextUtils.lastIndexOf("", '0') + 528, (char) (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 627817916, false, null, new Class[0]);
            } else {
                obj7 = obj6;
            }
            obj8 = ((Constructor) D8871).newInstance(null);
        } else {
            obj7 = obj6;
            obj8 = obj3;
        }
        if ((i11 & 1024) != 0) {
            Object[] objArr11 = {obj8};
            Object D88712 = uH18377.D8871(626838637);
            if (D88712 == null) {
                obj9 = obj8;
                i19 = i110;
                D88712 = uH18377.setPivotYN16904((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 52, 586 - ImageFormat.getBitsPerPixel(0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -85496136, false, null, new Class[]{(Class) uH18377.c((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 59 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 527)});
            } else {
                obj9 = obj8;
                i19 = i110;
            }
            obj10 = ((Constructor) D88712).newInstance(objArr11);
        } else {
            obj9 = obj8;
            i19 = i110;
            obj10 = obj4;
        }
        D0 d03 = (i11 & 4096) != 0 ? new D0() : d02;
        B0 b02 = (i11 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? new B0(packageManager2, str7) : b0;
        bh bhVar2 = (i11 & 16384) != 0 ? new bh() : bhVar;
        C2004t2 c2004t23 = (i11 & i16) != 0 ? new C2004t2(bhVar2) : c2004t2;
        if ((i11 & i17) != 0) {
            c2004t22 = c2004t23;
            c2022y02 = new C2022y0(bhVar2);
        } else {
            c2004t22 = c2004t23;
            c2022y02 = c2022y0;
        }
        if ((i11 & i18) != 0) {
            c2022y03 = c2022y02;
            z11 = new Z(bhVar2, context);
        } else {
            c2022y03 = c2022y02;
            z11 = z10;
        }
        if ((i11 & 262144) != 0) {
            z12 = z11;
            m42962 = new M4296(bhVar2);
        } else {
            z12 = z11;
            m42962 = m4296;
        }
        if ((i11 & 524288) != 0) {
            m42963 = m42962;
            c1962j32 = new C1962j3(bhVar2, context);
        } else {
            m42963 = m42962;
            c1962j32 = c1962j3;
        }
        this.f28137a = list;
        this.f28138b = str;
        this.f28139c = z5;
        this.f28140d = list2;
        this.f28141e = userManager2;
        this.f28142f = sensorManager3;
        this.f28143g = packageManager2;
        this.f28144h = contentResolver3;
        this.f28145i = str7;
        this.f28146j = interfaceC2017x2;
        this.f28147k = str10;
        this.f28148l = vD14832N6715;
        this.m = gVar3;
        this.n = c2003t12;
        this.f28149o = a22;
        this.f28150p = m23;
        this.f28151q = c1932d32;
        this.f28152r = p284272;
        this.f28153s = t03;
        this.f28154t = x3Var2;
        this.u = obj5;
        this.f28155v = c1996r22;
        this.f28156w = a33;
        this.f28157x = pc29223;
        this.f28158y = d33;
        this.f28159z = p04;
        this.f28125A = azVar;
        this.f28126B = i19;
        this.f28127C = obj7;
        this.f28128D = obj9;
        this.f28129E = obj10;
        this.f28130F = d03;
        this.f28131G = b02;
        this.f28132H = c2004t22;
        this.f28133I = c2022y03;
        this.f28134J = z12;
        this.f28135K = m42963;
        this.f28136L = c1962j32;
    }
}

package android.support.v4.media.session;

import A.AbstractC0032a;
import A0.C0070n;
import A0.Q;
import A0.T;
import A2.k;
import Bk.t;
import Bk.z;
import E6.v;
import Em.X;
import Fi.N;
import G0.C0398g;
import H9.c;
import H9.g;
import I.AbstractC0471n;
import I.c0;
import I6.C0508a;
import Km.f;
import L6.B;
import L6.C0575a;
import L6.C0576b;
import L6.C0579e;
import L6.C0580f;
import L6.E;
import L6.o;
import L6.s;
import P.AbstractC0668l;
import P.Y;
import Q0.M;
import Re.j;
import Rh.C;
import Rj.InterfaceC0847c;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0851g;
import Rj.InterfaceC0852h;
import Rj.m;
import Rj.q;
import Rj.x;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import T0.InterfaceC0922p0;
import T0.U0;
import Uj.A0;
import Uj.AbstractC0961s;
import V3.C0992w;
import Vj.e;
import a1.AbstractC1115o;
import a5.C1126b;
import a5.C1128d;
import a5.C1129e;
import aa.C1135a;
import aa.C1136b;
import am.C1213b;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import ci.C1628i;
import ci.C1631j0;
import com.bumptech.glide.d;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.payment.bankaccount.IdealPaymentParams;
import com.talabat.live_activity_plugin.LiveNotificationService;
import d1.D;
import d1.L;
import d1.y;
import d9.AbstractC2870b;
import dl.G;
import e0.N0;
import e0.y1;
import ei.r;
import fk.C3317a;
import gk.AbstractC3410e;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import ha.C3563b;
import i1.C3643F;
import ie.i;
import io.sentry.android.replay.RootViewsSpy;
import j5.C3922b;
import java.io.File;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.text.StringsKt;
import mk.C4329c;
import n7.InterfaceC4344b;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p0.h;
import q1.AbstractC4629a;
import qk.InterfaceC4669b;
import sk.l;
import sk.n;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static UiModeManager f20204a;

    public static final boolean A(InterfaceC0847c interfaceC0847c) {
        e j10;
        e m;
        if (interfaceC0847c instanceof m) {
            x xVar = (x) interfaceC0847c;
            Field x10 = d.x(xVar);
            if (!(x10 != null ? x10.isAccessible() : true)) {
                return false;
            }
            Method y6 = d.y(xVar.g());
            if (!(y6 != null ? y6.isAccessible() : true)) {
                return false;
            }
            Method y10 = d.y(((m) interfaceC0847c).h());
            if (!(y10 != null ? y10.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC0847c instanceof x) {
            x xVar2 = (x) interfaceC0847c;
            Field x11 = d.x(xVar2);
            if (!(x11 != null ? x11.isAccessible() : true)) {
                return false;
            }
            Method y11 = d.y(xVar2.g());
            if (!(y11 != null ? y11.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC0847c instanceof q) {
            Field x12 = d.x(((q) interfaceC0847c).d());
            if (!(x12 != null ? x12.isAccessible() : true)) {
                return false;
            }
            Method y12 = d.y((InterfaceC0851g) interfaceC0847c);
            if (!(y12 != null ? y12.isAccessible() : true)) {
                return false;
            }
        } else if (interfaceC0847c instanceof InterfaceC0852h) {
            Field x13 = d.x(((InterfaceC0852h) interfaceC0847c).d());
            if (!(x13 != null ? x13.isAccessible() : true)) {
                return false;
            }
            Method y13 = d.y((InterfaceC0851g) interfaceC0847c);
            if (!(y13 != null ? y13.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(interfaceC0847c instanceof InterfaceC0851g)) {
                throw new UnsupportedOperationException("Unknown callable: " + interfaceC0847c + " (" + interfaceC0847c.getClass() + ')');
            }
            InterfaceC0851g interfaceC0851g = (InterfaceC0851g) interfaceC0847c;
            Method y14 = d.y(interfaceC0851g);
            if (!(y14 != null ? y14.isAccessible() : true)) {
                return false;
            }
            AbstractC0961s a2 = A0.a(interfaceC0847c);
            Object b7 = (a2 == null || (m = a2.m()) == null) ? null : m.b();
            AccessibleObject accessibleObject = b7 instanceof AccessibleObject ? (AccessibleObject) b7 : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            AbstractC0961s a10 = A0.a(interfaceC0851g);
            Object b8 = (a10 == null || (j10 = a10.j()) == null) ? null : j10.b();
            Constructor constructor = b8 instanceof Constructor ? (Constructor) b8 : null;
            if (!(constructor != null ? constructor.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList B(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            try {
                int length = jSONArray.length();
                if (length > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        Intrinsics.c(jSONObject, "array.getJSONObject(i)");
                        arrayList.add(w(jSONObject));
                        if (i11 >= length) {
                            break;
                        }
                        i10 = i11;
                    }
                }
            } catch (IllegalArgumentException | JSONException unused) {
            }
        }
        return arrayList;
    }

    public static void C(n nVar, Annotation annotation) {
        Class A9 = k.A(k.r(annotation));
        l s6 = nVar.s(AbstractC3410e.a(A9), new C3317a(annotation));
        if (s6 != null) {
            D(s6, annotation, A9);
        }
    }

    public static void D(l lVar, Annotation annotation, Class cls) {
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.c(declaredMethods, "annotationType.declaredMethods");
        for (Method method : declaredMethods) {
            try {
                Object invoke = method.invoke(annotation, null);
                Intrinsics.checkNotNull(invoke);
                C5435f e10 = C5435f.e(method.getName());
                Class<?> cls2 = invoke.getClass();
                if (Intrinsics.areEqual(cls2, Class.class)) {
                    lVar.t(e10, j((Class) invoke));
                } else if (fk.d.f44782a.contains(cls2)) {
                    lVar.y(e10, invoke);
                } else {
                    List list = AbstractC3410e.f45495a;
                    if (Enum.class.isAssignableFrom(cls2)) {
                        if (!cls2.isEnum()) {
                            cls2 = cls2.getEnclosingClass();
                        }
                        Intrinsics.c(cls2, "if (clazz.isEnum) clazz else clazz.enclosingClass");
                        lVar.d(e10, AbstractC3410e.a(cls2), C5435f.e(((Enum) invoke).name()));
                    } else if (Annotation.class.isAssignableFrom(cls2)) {
                        Class<?>[] interfaces = cls2.getInterfaces();
                        Intrinsics.c(interfaces, "clazz.interfaces");
                        Class annotationClass = (Class) ArraysKt.X(interfaces);
                        Intrinsics.c(annotationClass, "annotationClass");
                        l e11 = lVar.e(AbstractC3410e.a(annotationClass), e10);
                        if (e11 != null) {
                            D(e11, (Annotation) invoke, annotationClass);
                        }
                    } else {
                        if (!cls2.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + cls2 + "): " + invoke);
                        }
                        sk.m v10 = lVar.v(e10);
                        if (v10 != null) {
                            Class<?> componentType = cls2.getComponentType();
                            if (componentType.isEnum()) {
                                C5431b a2 = AbstractC3410e.a(componentType);
                                for (Object obj : (Object[]) invoke) {
                                    Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    v10.j(a2, C5435f.e(((Enum) obj).name()));
                                }
                            } else if (Intrinsics.areEqual(componentType, Class.class)) {
                                for (Object obj2 : (Object[]) invoke) {
                                    Intrinsics.b(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    v10.w(j((Class) obj2));
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                for (Object obj3 : (Object[]) invoke) {
                                    l m = v10.m(AbstractC3410e.a(componentType));
                                    if (m != null) {
                                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        D(m, (Annotation) obj3, componentType);
                                    }
                                }
                            } else {
                                for (Object obj4 : (Object[]) invoke) {
                                    v10.u(obj4);
                                }
                            }
                            v10.b();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        lVar.b();
    }

    public static final C4329c E(f fVar, InterfaceC4669b annotationsOwner) {
        Intrinsics.d(fVar, "<this>");
        Intrinsics.d(annotationsOwner, "annotationsOwner");
        return new C4329c(fVar, annotationsOwner, false);
    }

    public static final void F(InterfaceC0847c interfaceC0847c) {
        e j10;
        e m;
        if (interfaceC0847c instanceof m) {
            x xVar = (x) interfaceC0847c;
            Field x10 = d.x(xVar);
            if (x10 != null) {
                x10.setAccessible(true);
            }
            Method y6 = d.y(xVar.g());
            if (y6 != null) {
                y6.setAccessible(true);
            }
            Method y10 = d.y(((m) interfaceC0847c).h());
            if (y10 == null) {
                return;
            }
            y10.setAccessible(true);
            return;
        }
        if (interfaceC0847c instanceof x) {
            x xVar2 = (x) interfaceC0847c;
            Field x11 = d.x(xVar2);
            if (x11 != null) {
                x11.setAccessible(true);
            }
            Method y11 = d.y(xVar2.g());
            if (y11 == null) {
                return;
            }
            y11.setAccessible(true);
            return;
        }
        if (interfaceC0847c instanceof q) {
            Field x12 = d.x(((q) interfaceC0847c).d());
            if (x12 != null) {
                x12.setAccessible(true);
            }
            Method y12 = d.y((InterfaceC0851g) interfaceC0847c);
            if (y12 == null) {
                return;
            }
            y12.setAccessible(true);
            return;
        }
        if (interfaceC0847c instanceof InterfaceC0852h) {
            Field x13 = d.x(((InterfaceC0852h) interfaceC0847c).d());
            if (x13 != null) {
                x13.setAccessible(true);
            }
            Method y13 = d.y((InterfaceC0851g) interfaceC0847c);
            if (y13 == null) {
                return;
            }
            y13.setAccessible(true);
            return;
        }
        if (!(interfaceC0847c instanceof InterfaceC0851g)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC0847c + " (" + interfaceC0847c.getClass() + ')');
        }
        InterfaceC0851g interfaceC0851g = (InterfaceC0851g) interfaceC0847c;
        Method y14 = d.y(interfaceC0851g);
        if (y14 != null) {
            y14.setAccessible(true);
        }
        AbstractC0961s a2 = A0.a(interfaceC0847c);
        Object b7 = (a2 == null || (m = a2.m()) == null) ? null : m.b();
        AccessibleObject accessibleObject = b7 instanceof AccessibleObject ? (AccessibleObject) b7 : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        AbstractC0961s a10 = A0.a(interfaceC0851g);
        Object b8 = (a10 == null || (j10 = a10.j()) == null) ? null : j10.b();
        Constructor constructor = b8 instanceof Constructor ? (Constructor) b8 : null;
        if (constructor == null) {
            return;
        }
        constructor.setAccessible(true);
    }

    public static boolean G(Context context, Yg.d dVar) {
        Intrinsics.d(context, "context");
        if (Build.VERSION.SDK_INT >= 34 && context.checkSelfPermission("android.permission.FOREGROUND_SERVICE_SPECIAL_USE") != 0) {
            Log.e("LiveNotifService", "FOREGROUND_SERVICE_SPECIAL_USE not granted — skipping FGS");
            return false;
        }
        LiveNotificationService.f41525c.add(dVar);
        Intent intent = new Intent(context, (Class<?>) LiveNotificationService.class);
        intent.setAction("com.talabat.live_activity_plugin.SHOW");
        try {
            if (LiveNotificationService.f41526d != null) {
                context.startService(intent);
                return true;
            }
            context.startForegroundService(intent);
            return true;
        } catch (Exception e10) {
            Log.e("LiveNotifService", "Cannot start FGS from background — showing notification directly", e10);
            LiveNotificationService.f41525c.clear();
            return false;
        }
    }

    public static void H(Context context) {
        if (LiveNotificationService.f41526d != null) {
            try {
                context.stopService(new Intent(context, (Class<?>) LiveNotificationService.class));
            } catch (Exception e10) {
                Log.e("LiveNotifService", "Failed to stop service", e10);
            }
        }
    }

    public static Bitmap I(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && intrinsicHeight == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, intrinsicHeight, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i10 = bounds.left;
        int i11 = bounds.top;
        int i12 = bounds.right;
        int i13 = bounds.bottom;
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(createBitmap));
        drawable.setBounds(i10, i11, i12, i13);
        return createBitmap;
    }

    public static final long J(long j10, long j11) {
        int d7;
        int f6 = L.f(j10);
        int e10 = L.e(j10);
        if ((L.f(j11) < L.e(j10)) && (L.f(j10) < L.e(j11))) {
            if ((L.f(j11) <= L.f(j10)) && (L.e(j10) <= L.e(j11))) {
                f6 = L.f(j11);
                e10 = f6;
            } else {
                if ((L.f(j10) <= L.f(j11)) && (L.e(j11) <= L.e(j10))) {
                    d7 = L.d(j11);
                } else {
                    int f10 = L.f(j11);
                    if (f6 >= L.e(j11) || f10 > f6) {
                        e10 = L.f(j11);
                    } else {
                        f6 = L.f(j11);
                        d7 = L.d(j11);
                    }
                }
                e10 -= d7;
            }
        } else if (e10 > L.f(j11)) {
            f6 -= L.d(j11);
            d7 = L.d(j11);
            e10 -= d7;
        }
        return D.b(f6, e10);
    }

    public static t K(Function1 changeOptions) {
        Intrinsics.d(changeOptions, "changeOptions");
        z zVar = new z();
        changeOptions.invoke(zVar);
        zVar.f2166a = true;
        return new t(zVar);
    }

    public static List L(Throwable th2) {
        if (th2 instanceof C1628i) {
            C1628i c1628i = (C1628i) th2;
            return CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static List M(Throwable th2) {
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static void N(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static String O(int i10) {
        if (i10 == 0) {
            return "GRANULARITY_PERMISSION_LEVEL";
        }
        if (i10 == 1) {
            return "GRANULARITY_COARSE";
        }
        if (i10 == 2) {
            return "GRANULARITY_FINE";
        }
        throw new IllegalArgumentException();
    }

    public static final void a(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(520531403);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            K7.a aVar = new K7.a(injector);
            String concat = "ErrorLabelViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            K7.b bVar = (K7.b) AbstractC4629a.i(w.f50902a.b(K7.b.class), a2, concat, aVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            Y9.d dVar = bVar.f9093B;
            Object value = dVar.f18696a.getValue();
            if (StringsKt.G1((String) value)) {
                value = null;
            }
            if (((String) value) == null) {
                c3507s.W(-1975452615);
                c3507s.p(false);
            } else {
                c3507s.W(-1975452614);
                M d7 = AbstractC0471n.d(C4822c.f54971a, false);
                int hashCode = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l10 = c3507s.l();
                InterfaceC4837r c2 = AbstractC4820a.c(c3507s, C4834o.f54997a);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d7, C0876k.f14849f);
                C3474b.q(c3507s, l10, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                    AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                }
                C3474b.q(c3507s, c2, C0876k.f14847d);
                Ol.d.c(bVar.f9092A, dVar, c3507s, 0);
                c3507s.p(true);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 3);
        }
    }

    public static final void b(final String value, final Function2 updateOTPCode, final Function1 pasteOTPCode, final int i10, final boolean z5, final List otpCodes, final boolean z6, final y1 colors, final d1.M m, final Q shape, final List focusRequesters, final InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i11) {
        androidx.compose.runtime.e eVar;
        Intrinsics.d(value, "value");
        Intrinsics.d(updateOTPCode, "updateOTPCode");
        Intrinsics.d(pasteOTPCode, "pasteOTPCode");
        Intrinsics.d(otpCodes, "otpCodes");
        Intrinsics.d(colors, "colors");
        Intrinsics.d(shape, "shape");
        Intrinsics.d(focusRequesters, "focusRequesters");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1372936139);
        int i12 = i11 | (c3507s.f(value) ? 32 : 16) | (c3507s.h(updateOTPCode) ? 256 : 128) | (c3507s.h(pasteOTPCode) ? 2048 : 1024) | (c3507s.d(i10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s.g(z5) ? 131072 : 65536) | (c3507s.h(otpCodes) ? 1048576 : 524288) | (c3507s.g(z6) ? 8388608 : 4194304) | (c3507s.f(colors) ? 67108864 : 33554432) | (c3507s.f(m) ? 536870912 : 268435456);
        if (c3507s.N(i12 & 1, ((306783379 & i12) == 306783378 && ((((c3507s.f(shape) ? (char) 4 : (char) 2) | (c3507s.h(focusRequesters) ? ' ' : (char) 16)) | (c3507s.f(interfaceC4837r) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
            Object K5 = c3507s.K();
            Object obj = C3498n.f45850a;
            if (K5 == obj) {
                K5 = new G.j();
                c3507s.g0(K5);
            }
            final G.j jVar = (G.j) K5;
            InterfaceC0922p0 interfaceC0922p0 = (InterfaceC0922p0) c3507s.j(AbstractC0931u0.f15467f);
            androidx.compose.runtime.e eVar2 = AbstractC0931u0.f15476q;
            U0 u02 = (U0) c3507s.j(eVar2);
            Object K9 = c3507s.K();
            if (K9 == obj) {
                K9 = C3474b.k(c3507s);
                c3507s.g0(K9);
            }
            G g8 = (G) K9;
            boolean f6 = c3507s.f(g8) | c3507s.f(interfaceC0922p0) | c3507s.f(u02) | ((i12 & 7168) == 2048) | c3507s.f(focusRequesters);
            Object K10 = c3507s.K();
            if (f6 || K10 == obj) {
                eVar = eVar2;
                Object gVar = new g(u02, g8, interfaceC0922p0, pasteOTPCode, focusRequesters);
                c3507s.g0(gVar);
                K10 = gVar;
            } else {
                eVar = eVar2;
            }
            C3474b.a(eVar.a((U0) K10), h.d(2124389237, new Function2() { // from class: H9.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                        float f10 = 48;
                        InterfaceC4837r l10 = androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.c.b(InterfaceC4837r.this, f10), 12, f10);
                        if (1.0f <= 0.0d) {
                            J.a.a("invalid weight; must be greater than zero");
                        }
                        InterfaceC4837r d7 = l10.d(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false));
                        List list = focusRequesters;
                        int i13 = i10;
                        InterfaceC4837r a2 = androidx.compose.ui.focus.a.a(d7, (y0.q) list.get(i13));
                        Y y6 = new Y(3, 0, 123);
                        final y1 y1Var = colors;
                        final boolean z10 = z6;
                        T t9 = new T(z10 ? y1Var.f43837j : y1Var.f43836i);
                        Function1 function1 = pasteOTPCode;
                        boolean f11 = c3507s2.f(function1) | c3507s2.h(list);
                        Function2 function2 = updateOTPCode;
                        boolean f12 = f11 | c3507s2.f(function2) | c3507s2.d(i13);
                        List list2 = otpCodes;
                        boolean h6 = f12 | c3507s2.h(list2);
                        Object K11 = c3507s2.K();
                        if (h6 || K11 == C3498n.f45850a) {
                            K11 = new d(function1, list, function2, i13, list2, 0);
                            c3507s2.g0(K11);
                        }
                        Function1 function12 = (Function1) K11;
                        final String str = value;
                        final boolean z11 = z5;
                        final G.j jVar2 = jVar;
                        final Q q5 = shape;
                        AbstractC0668l.a(str, function12, a2, z11, m, y6, null, true, 0, 0, null, null, null, t9, p0.h.d(1891961496, new Kj.n() { // from class: H9.e
                            @Override // Kj.n
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                Function2 innerTextField = (Function2) obj4;
                                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj5;
                                int intValue2 = ((Integer) obj6).intValue();
                                Intrinsics.d(innerTextField, "innerTextField");
                                if ((intValue2 & 6) == 0) {
                                    intValue2 |= ((C3507s) interfaceC3500o3).h(innerTextField) ? 4 : 2;
                                }
                                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                                if (c3507s3.N(intValue2 & 1, (intValue2 & 19) != 18)) {
                                    N0 n02 = N0.f43364a;
                                    float f13 = 0;
                                    c0 c0Var = new c0(f13, f13, f13, f13);
                                    final boolean z12 = z11;
                                    final boolean z13 = z10;
                                    final G.j jVar3 = jVar2;
                                    final y1 y1Var2 = y1Var;
                                    final Q q10 = q5;
                                    n02.b(str, innerTextField, z12, true, C3643F.f46578a, jVar3, z13, null, null, null, null, y1Var2, c0Var, p0.h.d(1947934181, new Function2() { // from class: H9.f
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj7, Object obj8) {
                                            InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj7;
                                            int intValue3 = ((Integer) obj8).intValue();
                                            C3507s c3507s4 = (C3507s) interfaceC3500o4;
                                            if (c3507s4.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                                                N0.f43364a.a(z12, z13, jVar3, null, y1Var2, q10, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, c3507s4, 100663680, 200);
                                            } else {
                                                c3507s4.Q();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, c3507s3), c3507s3, ((intValue2 << 3) & 112) | 918776832, 14355894, 0);
                                } else {
                                    c3507s3.Q();
                                }
                                return Unit.INSTANCE;
                            }
                        }, c3507s2), c3507s2, 102236160, 16016);
                    } else {
                        c3507s2.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new c(value, updateOTPCode, pasteOTPCode, i10, z5, otpCodes, z6, colors, m, shape, focusRequesters, interfaceC4837r, i11);
        }
    }

    public static final void c(c9.c designTokens, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(designTokens, "designTokens");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1322163298);
        if ((i10 & 6) == 0) {
            i12 = (c3507s.f(designTokens) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c3507s.f(interfaceC4837r) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            InterfaceC4837r interfaceC4837r3 = i13 != 0 ? C4834o.f54997a : interfaceC4837r;
            K0.c.c(am.h.a((C1213b) W8.b.f17767i.getValue(), c3507s, 0), "Secured by Checkout.com", interfaceC4837r3, null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(AbstractC2870b.h(designTokens), 5), c3507s, ((i12 << 3) & 896) | 48, 56);
            interfaceC4837r2 = interfaceC4837r3;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.k(designTokens, interfaceC4837r2, i10, i11, 3);
        }
    }

    public static int d() {
        UiModeManager uiModeManager = f20204a;
        if (uiModeManager != null) {
            try {
                int currentModeType = uiModeManager.getCurrentModeType();
                if (currentModeType == 1) {
                    return 2;
                }
                if (currentModeType == 4) {
                    return 1;
                }
            } catch (RuntimeException e10) {
                com.bumptech.glide.c.l("Unable to read UI mode: " + e10);
                f20204a = null;
            }
        }
        return 3;
    }

    public static int e(String str, int i10) {
        return C.e(i10, 31, str);
    }

    public static final void f(int i10, Y9.a state, C1135a style, Function2 onValueChange, InterfaceC3500o interfaceC3500o, int i11) {
        int i12;
        C3507s c3507s;
        Intrinsics.d(state, "state");
        Intrinsics.d(style, "style");
        C1136b c1136b = style.f19861a;
        Intrinsics.d(onValueChange, "onValueChange");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(422195328);
        if ((i11 & 6) == 0) {
            i12 = (c3507s2.d(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? c3507s2.f(state) : c3507s2.h(state) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= (i11 & 512) == 0 ? c3507s2.f(style) : c3507s2.h(style) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s2.h(onValueChange) ? 2048 : 1024;
        }
        int i13 = i12;
        if (c3507s2.N(i13 & 1, (i13 & 1171) != 1170)) {
            InterfaceC4837r interfaceC4837r = c1136b.f19864a;
            Object K5 = c3507s2.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new y(25);
                c3507s2.g0(K5);
            }
            C1135a a2 = C1135a.a(style, C1136b.a(c1136b, androidx.compose.ui.platform.a.a(AbstractC1115o.a(interfaceC4837r, false, (Function1) K5), "address_number_only_zip_field_view"), null, new i(7), Y.a(c1136b.f19871h, 3, 0, 123), 32574));
            boolean z5 = ((i13 & 7168) == 2048) | ((i13 & 14) == 4);
            Object K9 = c3507s2.K();
            if (z5 || K9 == w6) {
                K9 = new C3563b(i10, 1, onValueChange);
                c3507s2.g0(K9);
            }
            c3507s = c3507s2;
            kotlin.jvm.internal.k.e(a2, state, (Function1) K9, null, null, c3507s, i13 & 112, 24);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new l7.c(i10, state, style, onValueChange, i11, 0);
        }
    }

    public static void g(Context context, String str, Mf.a aVar) {
        String concat;
        String str2;
        if (context == null) {
            str2 = "Attestation failed: Application Context cannot be null";
        } else {
            if (str != null) {
                try {
                    if (!str.trim().isEmpty()) {
                        Mf.c.a(context).getClass();
                        Mf.e eVar = (Mf.e) Mf.c.f10266c.get(str);
                        if (eVar != null ? eVar.b() : false) {
                            Mf.d g8 = E.g(context, str);
                            if (g8 != null) {
                                g8.a(aVar);
                                return;
                            }
                            concat = "Failed to create mechanism: ".concat(str);
                        } else {
                            concat = "Mechanism not supported on this device: ".concat(str);
                        }
                        com.bumptech.glide.c.l(concat);
                        return;
                    }
                } catch (Exception e10) {
                    com.bumptech.glide.c.f(4, e10, "Error during attestation with mechanism: " + str);
                    return;
                }
            }
            str2 = "Attestation failed: Mechanism name cannot be null or empty";
        }
        com.bumptech.glide.c.i(str2);
    }

    public static void h(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("mechanism");
            String string2 = jSONObject.getString("version");
            HashMap d7 = Wf.c.d(jSONObject.getJSONObject("attestationArgs"));
            d7.put("version", string2);
            g(Of.h.f11417c.f11418a.getApplicationContext(), string, new Mf.a(d7));
        } catch (Exception e10) {
            com.bumptech.glide.c.f(4, e10, "Error processing attestation request");
        }
    }

    public static Ol.k i() {
        if (Ol.k.f11586c) {
            return new Ol.k();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, kotlin.Lazy] */
    public static Ek.f j(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
            Intrinsics.c(cls, "currentClass.componentType");
        }
        if (cls.isPrimitive()) {
            if (Intrinsics.areEqual(cls, Void.TYPE)) {
                return new Ek.f(C5431b.j(Xj.m.f18455d.g()), i10);
            }
            Xj.j d7 = Hk.c.b(cls.getName()).d();
            Intrinsics.c(d7, "get(currentClass.name).primitiveType");
            return i10 > 0 ? new Ek.f(C5431b.j((C5432c) d7.f18417d.getValue()), i10 - 1) : new Ek.f(C5431b.j((C5432c) d7.f18416c.getValue()), i10);
        }
        C5431b a2 = AbstractC3410e.a(cls);
        String str = Zj.d.f19336a;
        C5431b c5431b = (C5431b) Zj.d.f19343h.get(a2.b().i());
        if (c5431b != null) {
            a2 = c5431b;
        }
        return new Ek.f(a2, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if (r2 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List k(android.content.Context r8) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            com.talabat.live_activity_plugin.LiveNotificationService r0 = com.talabat.live_activity_plugin.LiveNotificationService.f41526d
            if (r0 == 0) goto L7b
            Yg.i r0 = r0.f41527a
            if (r0 == 0) goto L7b
            V2.r r1 = r0.f18874d
            java.util.Set r2 = r1.h()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = kotlin.collections.CollectionsKt.G0(r2)
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L20:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            android.app.NotificationManager r5 = r0.f18872b
            int r6 = r4.hashCode()
            r5.cancel(r6)
            B.V0 r5 = r0.f18877g
            java.lang.Object r6 = r5.f1080e
            android.os.Handler r6 = (android.os.Handler) r6
            java.lang.Object r7 = r5.f1078c
            java.util.LinkedHashMap r7 = (java.util.LinkedHashMap) r7
            java.lang.Object r7 = r7.remove(r4)
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            if (r7 == 0) goto L4a
            r6.removeCallbacks(r7)
        L4a:
            java.lang.Object r5 = r5.f1079d
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5
            java.lang.Object r4 = r5.remove(r4)
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            if (r4 == 0) goto L20
            r6.removeCallbacks(r4)
            goto L20
        L5a:
            java.lang.Object r3 = r1.f16520b
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            java.util.Set r4 = r3.keySet()
            java.lang.String r5 = "<get-keys>(...)"
            kotlin.jvm.internal.Intrinsics.c(r4, r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            kotlin.collections.CollectionsKt.K0(r4)
            r3.clear()
            java.lang.Object r1 = r1.f16521c
            java.util.concurrent.ConcurrentHashMap$KeySetView r1 = (java.util.concurrent.ConcurrentHashMap.KeySetView) r1
            r1.clear()
            r0.g()
            if (r2 != 0) goto L7f
        L7b:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L7f:
            Yg.g r0 = Yg.g.f18862a
            monitor-enter(r0)
            java.lang.String r1 = "live_notification_state"
            r3 = 0
            android.content.SharedPreferences r1 = r8.getSharedPreferences(r1, r3)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r3 = "getSharedPreferences(...)"
            kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch: java.lang.Throwable -> Lb0
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r3 = "active_orders"
            android.content.SharedPreferences$Editor r1 = r1.remove(r3)     // Catch: java.lang.Throwable -> Lb0
            r1.apply()     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r0)
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> La7
            java.lang.Class<com.talabat.live_activity_plugin.LiveNotificationService> r1 = com.talabat.live_activity_plugin.LiveNotificationService.class
            r0.<init>(r8, r1)     // Catch: java.lang.Exception -> La7
            r8.stopService(r0)     // Catch: java.lang.Exception -> La7
            return r2
        La7:
            r8 = move-exception
            java.lang.String r0 = "LiveNotifService"
            java.lang.String r1 = "Failed to stop service"
            android.util.Log.e(r0, r1, r8)
            return r2
        Lb0:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.a.k(android.content.Context):java.util.List");
    }

    public static final a5.g l(Context context) {
        com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(context, 20);
        return new a5.g((Context) iVar.f28677b, (C3922b) iVar.f28678c, LazyKt.lazy(new C1128d(iVar, 0)), LazyKt.lazy(new C1128d(iVar, 1)), LazyKt.lazy(C1129e.f19819c), new C1126b(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList()), (n5.j) iVar.f28679d);
    }

    public static com.bumptech.glide.l m(com.bumptech.glide.b bVar, ArrayList arrayList) {
        Class cls;
        C6.k c0579e;
        C6.k c0575a;
        F6.a aVar;
        int i10;
        String str;
        Class cls2;
        F6.a aVar2 = bVar.f25478a;
        F6.f fVar = bVar.f25481d;
        com.bumptech.glide.e eVar = bVar.f25480c;
        Context applicationContext = eVar.getApplicationContext();
        Mf.a aVar3 = eVar.f25499h;
        com.bumptech.glide.l lVar = new com.bumptech.glide.l();
        L6.l lVar2 = new L6.l();
        C0398g c0398g = lVar.f25513g;
        synchronized (c0398g) {
            c0398g.f5385b.add(lVar2);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            s sVar = new s();
            C0398g c0398g2 = lVar.f25513g;
            synchronized (c0398g2) {
                cls = AssetFileDescriptor.class;
                c0398g2.f5385b.add(sVar);
            }
        } else {
            cls = AssetFileDescriptor.class;
        }
        Resources resources = applicationContext.getResources();
        ArrayList e10 = lVar.e();
        P6.a aVar4 = new P6.a(applicationContext, e10, aVar2, fVar);
        L6.G g8 = new L6.G(aVar2, new E(1));
        o oVar = new o(lVar.e(), resources.getDisplayMetrics(), aVar2, fVar);
        if (i11 < 28 || !aVar3.f10265a.containsKey(com.bumptech.glide.c.class)) {
            c0579e = new C0579e(0, oVar);
            c0575a = new C0575a(2, oVar, fVar);
        } else {
            c0575a = new C0580f(1);
            c0579e = new C0580f(0);
        }
        if (i11 >= 28) {
            i10 = i11;
            aVar = aVar2;
            lVar.d("Animation", InputStream.class, Drawable.class, new N6.b(new N6.c(e10, fVar), 1));
            lVar.d("Animation", ByteBuffer.class, Drawable.class, new N6.b(new N6.c(e10, fVar), 0));
        } else {
            aVar = aVar2;
            i10 = i11;
        }
        N6.e eVar2 = new N6.e(applicationContext);
        C0576b c0576b = new C0576b(fVar);
        C3.h hVar = new C3.h(4);
        Q6.c cVar = new Q6.c(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        lVar.a(ByteBuffer.class, new I6.z(5));
        lVar.a(InputStream.class, new N(8, fVar));
        lVar.d("Bitmap", ByteBuffer.class, Bitmap.class, c0579e);
        lVar.d("Bitmap", InputStream.class, Bitmap.class, c0575a);
        String str2 = Build.FINGERPRINT;
        if ("robolectric".equals(str2)) {
            str = str2;
            cls2 = ParcelFileDescriptor.class;
        } else {
            str = str2;
            C0579e c0579e2 = new C0579e(1, oVar);
            cls2 = ParcelFileDescriptor.class;
            lVar.d("Bitmap", cls2, Bitmap.class, c0579e2);
        }
        F6.a aVar5 = aVar;
        lVar.d("Bitmap", cls, Bitmap.class, new L6.G(aVar5, new v(28)));
        lVar.d("Bitmap", cls2, Bitmap.class, g8);
        I6.z zVar = I6.z.f7577b;
        lVar.c(Bitmap.class, Bitmap.class, zVar);
        lVar.d("Bitmap", Bitmap.class, Bitmap.class, new B(0));
        lVar.b(Bitmap.class, c0576b);
        lVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C0575a(resources, c0579e));
        lVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C0575a(resources, c0575a));
        lVar.d("BitmapDrawable", cls2, BitmapDrawable.class, new C0575a(resources, g8));
        lVar.b(BitmapDrawable.class, new io.sentry.internal.debugmeta.b(12, aVar5, c0576b));
        lVar.d("Animation", InputStream.class, P6.c.class, new P6.j(e10, aVar4, fVar));
        lVar.d("Animation", ByteBuffer.class, P6.c.class, aVar4);
        lVar.b(P6.c.class, new E(13));
        lVar.c(B6.d.class, B6.d.class, zVar);
        lVar.d("Bitmap", B6.d.class, Bitmap.class, new C0579e(2, aVar5));
        lVar.d("legacy_append", Uri.class, Drawable.class, eVar2);
        lVar.d("legacy_append", Uri.class, Bitmap.class, new C0575a(1, eVar2, aVar5));
        lVar.h(new M6.a(0));
        lVar.c(File.class, ByteBuffer.class, new I6.z(6));
        lVar.c(File.class, InputStream.class, new I6.f(new I6.z(9)));
        lVar.d("legacy_append", File.class, File.class, new B(2));
        lVar.c(File.class, cls2, new I6.f(new I6.z(8)));
        lVar.c(File.class, File.class, zVar);
        lVar.h(new com.bumptech.glide.load.data.l(fVar));
        if (!"robolectric".equals(str)) {
            lVar.h(new M6.a(2));
        }
        G6.e eVar3 = new G6.e(applicationContext, 3);
        G6.e eVar4 = new G6.e(applicationContext, 1);
        G6.e eVar5 = new G6.e(applicationContext, 2);
        Class cls3 = Integer.TYPE;
        lVar.c(cls3, InputStream.class, eVar3);
        lVar.c(Integer.class, InputStream.class, eVar3);
        Class cls4 = cls;
        lVar.c(cls3, cls4, eVar4);
        lVar.c(Integer.class, cls4, eVar4);
        lVar.c(cls3, Drawable.class, eVar5);
        lVar.c(Integer.class, Drawable.class, eVar5);
        lVar.c(Uri.class, InputStream.class, new G6.e(applicationContext, 6));
        lVar.c(Uri.class, cls4, new G6.e(applicationContext, 5));
        I6.x xVar = new I6.x(resources, 2);
        I6.x xVar2 = new I6.x(resources, 0);
        I6.x xVar3 = new I6.x(resources, 1);
        lVar.c(Integer.class, Uri.class, xVar);
        lVar.c(cls3, Uri.class, xVar);
        lVar.c(Integer.class, cls4, xVar2);
        lVar.c(cls3, cls4, xVar2);
        lVar.c(Integer.class, InputStream.class, xVar3);
        lVar.c(cls3, InputStream.class, xVar3);
        lVar.c(String.class, InputStream.class, new N(6, (byte) 0));
        lVar.c(Uri.class, InputStream.class, new N(6, (byte) 0));
        lVar.c(String.class, InputStream.class, new I6.z(13));
        lVar.c(String.class, cls2, new I6.z(12));
        lVar.c(String.class, cls4, new I6.z(11));
        lVar.c(Uri.class, InputStream.class, new C0508a(applicationContext.getAssets(), 1));
        lVar.c(Uri.class, cls4, new C0508a(applicationContext.getAssets(), 0));
        lVar.c(Uri.class, InputStream.class, new G6.e(applicationContext, 7));
        lVar.c(Uri.class, InputStream.class, new G6.e(applicationContext, 8));
        if (i10 >= 29) {
            lVar.c(Uri.class, InputStream.class, new J6.b(applicationContext, InputStream.class));
            lVar.c(Uri.class, cls2, new J6.b(applicationContext, cls2));
        }
        lVar.c(Uri.class, InputStream.class, new I6.B(contentResolver, 2));
        lVar.c(Uri.class, cls2, new I6.B(contentResolver, 1));
        lVar.c(Uri.class, cls4, new I6.B(contentResolver, 0));
        lVar.c(Uri.class, InputStream.class, new I6.z(14));
        lVar.c(URL.class, InputStream.class, new v(22));
        lVar.c(Uri.class, File.class, new G6.e(applicationContext, 4));
        lVar.c(I6.g.class, InputStream.class, new N(10, (byte) 0));
        lVar.c(byte[].class, ByteBuffer.class, new I6.z(2));
        lVar.c(byte[].class, InputStream.class, new I6.z(4));
        lVar.c(Uri.class, Uri.class, zVar);
        lVar.c(Drawable.class, Drawable.class, zVar);
        lVar.d("legacy_append", Drawable.class, Drawable.class, new B(1));
        lVar.i(Bitmap.class, BitmapDrawable.class, new I6.x(resources, 3));
        lVar.i(Bitmap.class, byte[].class, hVar);
        lVar.i(Drawable.class, byte[].class, new com.google.android.gms.auth.api.signin.internal.i(aVar5, hVar, cVar, 12));
        lVar.i(P6.c.class, byte[].class, cVar);
        L6.G g9 = new L6.G(aVar5, new v(29));
        lVar.d("legacy_append", ByteBuffer.class, Bitmap.class, g9);
        lVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C0575a(resources, g9));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
        return lVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0143, code lost:
    
        if (n(r1.getValue(), r4.getValue()) == false) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean n(java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.a.n(java.lang.Object, java.lang.Object):boolean");
    }

    public static boolean o(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length != objArr2.length) {
                return false;
            }
            Iterable K5 = ArraysKt.K(objArr);
            if ((K5 instanceof Collection) && ((Collection) K5).isEmpty()) {
                return true;
            }
            Iterator it = K5.iterator();
            while (((Qj.f) it).f12962c) {
                int nextInt = ((kotlin.collections.x) it).nextInt();
                if (!o(objArr[nextInt], objArr2[nextInt])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() != list2.size()) {
                return false;
            }
            Iterable N4 = CollectionsKt.N((Collection) obj);
            if ((N4 instanceof Collection) && ((Collection) N4).isEmpty()) {
                return true;
            }
            Iterator it2 = N4.iterator();
            while (((Qj.f) it2).f12962c) {
                int nextInt2 = ((kotlin.collections.x) it2).nextInt();
                if (!o(list.get(nextInt2), list2.get(nextInt2))) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return Intrinsics.areEqual(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() != map2.size()) {
            return false;
        }
        if (map.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !o(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static int p(Object obj) {
        int i10 = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int i11 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (i10 < length) {
                double d7 = dArr[i10];
                int i12 = i11 * 31;
                if (d7 == 0.0d) {
                    d7 = 0.0d;
                }
                long doubleToLongBits = Double.doubleToLongBits(d7);
                i11 = i12 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                i10++;
            }
            return i11;
        }
        boolean z5 = obj instanceof float[];
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (z5) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (i10 < length2) {
                float f10 = fArr[i10];
                int i13 = i11 * 31;
                if (f10 == BitmapDescriptorFactory.HUE_RED) {
                    f10 = 0.0f;
                }
                i11 = i13 + Float.floatToIntBits(f10);
                i10++;
            }
            return i11;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (i10 < length3) {
                i11 = (i11 * 31) + p(objArr[i10]);
                i10++;
            }
            return i11;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i11 = (i11 * 31) + p(it.next());
            }
            return i11;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                i10 += p(entry.getValue()) ^ (p(entry.getKey()) * 31);
            }
            return i10;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Number) obj).doubleValue();
            long doubleToLongBits2 = Double.doubleToLongBits(doubleValue != 0.0d ? doubleValue : 0.0d);
            return (int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32));
        }
        if (!(obj instanceof Float)) {
            return obj.hashCode();
        }
        float floatValue = ((Number) obj).floatValue();
        if (floatValue != BitmapDescriptorFactory.HUE_RED) {
            f6 = floatValue;
        }
        return Float.floatToIntBits(f6);
    }

    public static boolean q(double d7, double d8) {
        if ((d7 == 0.0d ? 0.0d : d7) == (d8 != 0.0d ? d8 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d7) && Double.isNaN(d8);
    }

    public static boolean r(float f6, float f10) {
        float f11 = BitmapDescriptorFactory.HUE_RED;
        float f12 = f6 == BitmapDescriptorFactory.HUE_RED ? 0.0f : f6;
        if (f10 != BitmapDescriptorFactory.HUE_RED) {
            f11 = f10;
        }
        if (f12 == f11) {
            return true;
        }
        return Float.isNaN(f6) && Float.isNaN(f10);
    }

    public static C1631j0 s(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        return new C1631j0(((Long) obj).longValue());
    }

    public static r t(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
        return new r((ei.q) obj);
    }

    public static HashMap u() {
        HashMap hashMap = new HashMap(286);
        ArrayList arrayList = new ArrayList(25);
        arrayList.add(CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY);
        arrayList.add("AG");
        arrayList.add("AI");
        arrayList.add("AS");
        arrayList.add("BB");
        arrayList.add("BM");
        arrayList.add("BS");
        arrayList.add("CA");
        arrayList.add("DM");
        arrayList.add("DO");
        arrayList.add("GD");
        arrayList.add("GU");
        arrayList.add("JM");
        arrayList.add("KN");
        arrayList.add("KY");
        arrayList.add("LC");
        arrayList.add("MP");
        arrayList.add("MS");
        arrayList.add("PR");
        arrayList.add("SX");
        arrayList.add("TC");
        arrayList.add("TT");
        arrayList.add("VC");
        arrayList.add("VG");
        arrayList.add("VI");
        hashMap.put(1, arrayList);
        ArrayList arrayList2 = new ArrayList(2);
        arrayList2.add("RU");
        arrayList2.add("KZ");
        ArrayList i10 = AbstractC0032a.i(36, hashMap, AbstractC0032a.i(34, hashMap, AbstractC0032a.i(33, hashMap, AbstractC0032a.i(32, hashMap, AbstractC0032a.i(31, hashMap, AbstractC0032a.i(30, hashMap, AbstractC0032a.i(27, hashMap, AbstractC0032a.i(20, hashMap, AbstractC0032a.i(7, hashMap, arrayList2, 1, "EG"), 1, "ZA"), 1, "GR"), 1, IdealPaymentParams.DEFAULT_COUNTRY), 1, "BE"), 1, "FR"), 1, "ES"), 1, "HU"), 2, "IT");
        i10.add("VA");
        hashMap.put(39, i10);
        ArrayList arrayList3 = new ArrayList(1);
        arrayList3.add("RO");
        ArrayList i11 = AbstractC0032a.i(43, hashMap, AbstractC0032a.i(41, hashMap, AbstractC0032a.i(40, hashMap, arrayList3, 1, "CH"), 1, "AT"), 4, "GB");
        i11.add("GG");
        i11.add("IM");
        i11.add("JE");
        hashMap.put(44, i11);
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add("DK");
        ArrayList i12 = AbstractC0032a.i(46, hashMap, AbstractC0032a.i(45, hashMap, arrayList4, 1, "SE"), 2, "NO");
        i12.add("SJ");
        hashMap.put(47, i12);
        ArrayList arrayList5 = new ArrayList(1);
        arrayList5.add("PL");
        ArrayList i13 = AbstractC0032a.i(60, hashMap, AbstractC0032a.i(58, hashMap, AbstractC0032a.i(57, hashMap, AbstractC0032a.i(56, hashMap, AbstractC0032a.i(55, hashMap, AbstractC0032a.i(54, hashMap, AbstractC0032a.i(53, hashMap, AbstractC0032a.i(52, hashMap, AbstractC0032a.i(51, hashMap, AbstractC0032a.i(49, hashMap, AbstractC0032a.i(48, hashMap, arrayList5, 1, "DE"), 1, "PE"), 1, "MX"), 1, "CU"), 1, "AR"), 1, "BR"), 1, "CL"), 1, "CO"), 1, "VE"), 1, "MY"), 3, "AU");
        i13.add("CC");
        i13.add("CX");
        hashMap.put(61, i13);
        ArrayList arrayList6 = new ArrayList(1);
        arrayList6.add("ID");
        ArrayList i14 = AbstractC0032a.i(211, hashMap, AbstractC0032a.i(98, hashMap, AbstractC0032a.i(95, hashMap, AbstractC0032a.i(94, hashMap, AbstractC0032a.i(93, hashMap, AbstractC0032a.i(92, hashMap, AbstractC0032a.i(91, hashMap, AbstractC0032a.i(90, hashMap, AbstractC0032a.i(86, hashMap, AbstractC0032a.i(84, hashMap, AbstractC0032a.i(82, hashMap, AbstractC0032a.i(81, hashMap, AbstractC0032a.i(66, hashMap, AbstractC0032a.i(65, hashMap, AbstractC0032a.i(64, hashMap, AbstractC0032a.i(63, hashMap, AbstractC0032a.i(62, hashMap, arrayList6, 1, "PH"), 1, "NZ"), 1, "SG"), 1, "TH"), 1, "JP"), 1, "KR"), 1, "VN"), 1, "CN"), 1, "TR"), 1, "IN"), 1, "PK"), 1, "AF"), 1, "LK"), 1, "MM"), 1, "IR"), 1, "SS"), 2, "MA");
        i14.add("EH");
        hashMap.put(212, i14);
        ArrayList arrayList7 = new ArrayList(1);
        arrayList7.add("DZ");
        ArrayList i15 = AbstractC0032a.i(261, hashMap, AbstractC0032a.i(260, hashMap, AbstractC0032a.i(258, hashMap, AbstractC0032a.i(257, hashMap, AbstractC0032a.i(256, hashMap, AbstractC0032a.i(255, hashMap, AbstractC0032a.i(254, hashMap, AbstractC0032a.i(253, hashMap, AbstractC0032a.i(252, hashMap, AbstractC0032a.i(251, hashMap, AbstractC0032a.i(250, hashMap, AbstractC0032a.i(249, hashMap, AbstractC0032a.i(248, hashMap, AbstractC0032a.i(247, hashMap, AbstractC0032a.i(246, hashMap, AbstractC0032a.i(245, hashMap, AbstractC0032a.i(244, hashMap, AbstractC0032a.i(243, hashMap, AbstractC0032a.i(242, hashMap, AbstractC0032a.i(241, hashMap, AbstractC0032a.i(240, hashMap, AbstractC0032a.i(239, hashMap, AbstractC0032a.i(238, hashMap, AbstractC0032a.i(237, hashMap, AbstractC0032a.i(236, hashMap, AbstractC0032a.i(235, hashMap, AbstractC0032a.i(234, hashMap, AbstractC0032a.i(233, hashMap, AbstractC0032a.i(232, hashMap, AbstractC0032a.i(231, hashMap, AbstractC0032a.i(230, hashMap, AbstractC0032a.i(229, hashMap, AbstractC0032a.i(228, hashMap, AbstractC0032a.i(227, hashMap, AbstractC0032a.i(226, hashMap, AbstractC0032a.i(225, hashMap, AbstractC0032a.i(224, hashMap, AbstractC0032a.i(223, hashMap, AbstractC0032a.i(222, hashMap, AbstractC0032a.i(221, hashMap, AbstractC0032a.i(220, hashMap, AbstractC0032a.i(218, hashMap, AbstractC0032a.i(216, hashMap, AbstractC0032a.i(213, hashMap, arrayList7, 1, "TN"), 1, "LY"), 1, "GM"), 1, "SN"), 1, "MR"), 1, "ML"), 1, "GN"), 1, "CI"), 1, "BF"), 1, "NE"), 1, "TG"), 1, "BJ"), 1, "MU"), 1, "LR"), 1, "SL"), 1, "GH"), 1, "NG"), 1, "TD"), 1, "CF"), 1, "CM"), 1, "CV"), 1, "ST"), 1, "GQ"), 1, "GA"), 1, "CG"), 1, "CD"), 1, "AO"), 1, "GW"), 1, "IO"), 1, "AC"), 1, "SC"), 1, "SD"), 1, "RW"), 1, "ET"), 1, "SO"), 1, "DJ"), 1, "KE"), 1, "TZ"), 1, "UG"), 1, "BI"), 1, "MZ"), 1, "ZM"), 1, "MG"), 2, "RE");
        i15.add("YT");
        hashMap.put(262, i15);
        ArrayList arrayList8 = new ArrayList(1);
        arrayList8.add("ZW");
        ArrayList i16 = AbstractC0032a.i(269, hashMap, AbstractC0032a.i(268, hashMap, AbstractC0032a.i(267, hashMap, AbstractC0032a.i(266, hashMap, AbstractC0032a.i(265, hashMap, AbstractC0032a.i(264, hashMap, AbstractC0032a.i(263, hashMap, arrayList8, 1, "NA"), 1, "MW"), 1, "LS"), 1, "BW"), 1, "SZ"), 1, "KM"), 2, "SH");
        i16.add("TA");
        hashMap.put(290, i16);
        ArrayList arrayList9 = new ArrayList(1);
        arrayList9.add("ER");
        ArrayList i17 = AbstractC0032a.i(357, hashMap, AbstractC0032a.i(356, hashMap, AbstractC0032a.i(355, hashMap, AbstractC0032a.i(354, hashMap, AbstractC0032a.i(353, hashMap, AbstractC0032a.i(352, hashMap, AbstractC0032a.i(351, hashMap, AbstractC0032a.i(350, hashMap, AbstractC0032a.i(299, hashMap, AbstractC0032a.i(298, hashMap, AbstractC0032a.i(297, hashMap, AbstractC0032a.i(291, hashMap, arrayList9, 1, "AW"), 1, "FO"), 1, "GL"), 1, "GI"), 1, "PT"), 1, "LU"), 1, "IE"), 1, "IS"), 1, "AL"), 1, "MT"), 1, "CY"), 2, "FI");
        i17.add("AX");
        hashMap.put(358, i17);
        ArrayList arrayList10 = new ArrayList(1);
        arrayList10.add("BG");
        ArrayList i18 = AbstractC0032a.i(509, hashMap, AbstractC0032a.i(508, hashMap, AbstractC0032a.i(507, hashMap, AbstractC0032a.i(506, hashMap, AbstractC0032a.i(505, hashMap, AbstractC0032a.i(504, hashMap, AbstractC0032a.i(503, hashMap, AbstractC0032a.i(502, hashMap, AbstractC0032a.i(501, hashMap, AbstractC0032a.i(ServiceStarter.ERROR_UNKNOWN, hashMap, AbstractC0032a.i(423, hashMap, AbstractC0032a.i(421, hashMap, AbstractC0032a.i(420, hashMap, AbstractC0032a.i(389, hashMap, AbstractC0032a.i(387, hashMap, AbstractC0032a.i(386, hashMap, AbstractC0032a.i(385, hashMap, AbstractC0032a.i(383, hashMap, AbstractC0032a.i(382, hashMap, AbstractC0032a.i(381, hashMap, AbstractC0032a.i(380, hashMap, AbstractC0032a.i(378, hashMap, AbstractC0032a.i(377, hashMap, AbstractC0032a.i(376, hashMap, AbstractC0032a.i(375, hashMap, AbstractC0032a.i(374, hashMap, AbstractC0032a.i(373, hashMap, AbstractC0032a.i(372, hashMap, AbstractC0032a.i(371, hashMap, AbstractC0032a.i(370, hashMap, AbstractC0032a.i(359, hashMap, arrayList10, 1, "LT"), 1, "LV"), 1, "EE"), 1, "MD"), 1, "AM"), 1, "BY"), 1, "AD"), 1, "MC"), 1, "SM"), 1, "UA"), 1, "RS"), 1, "ME"), 1, "XK"), 1, "HR"), 1, "SI"), 1, "BA"), 1, "MK"), 1, "CZ"), 1, "SK"), 1, "LI"), 1, "FK"), 1, "BZ"), 1, "GT"), 1, "SV"), 1, "HN"), 1, "NI"), 1, "CR"), 1, "PA"), 1, "PM"), 1, "HT"), 3, "GP");
        i18.add("BL");
        i18.add("MF");
        hashMap.put(590, i18);
        ArrayList arrayList11 = new ArrayList(1);
        arrayList11.add("BO");
        ArrayList i19 = AbstractC0032a.i(598, hashMap, AbstractC0032a.i(597, hashMap, AbstractC0032a.i(596, hashMap, AbstractC0032a.i(595, hashMap, AbstractC0032a.i(594, hashMap, AbstractC0032a.i(593, hashMap, AbstractC0032a.i(592, hashMap, AbstractC0032a.i(591, hashMap, arrayList11, 1, "GY"), 1, "EC"), 1, "GF"), 1, "PY"), 1, "MQ"), 1, "SR"), 1, "UY"), 2, "CW");
        i19.add("BQ");
        hashMap.put(599, i19);
        ArrayList arrayList12 = new ArrayList(1);
        arrayList12.add("TL");
        hashMap.put(998, AbstractC0032a.i(996, hashMap, AbstractC0032a.i(995, hashMap, AbstractC0032a.i(994, hashMap, AbstractC0032a.i(993, hashMap, AbstractC0032a.i(992, hashMap, AbstractC0032a.i(979, hashMap, AbstractC0032a.i(977, hashMap, AbstractC0032a.i(976, hashMap, AbstractC0032a.i(975, hashMap, AbstractC0032a.i(974, hashMap, AbstractC0032a.i(973, hashMap, AbstractC0032a.i(972, hashMap, AbstractC0032a.i(971, hashMap, AbstractC0032a.i(970, hashMap, AbstractC0032a.i(968, hashMap, AbstractC0032a.i(967, hashMap, AbstractC0032a.i(966, hashMap, AbstractC0032a.i(965, hashMap, AbstractC0032a.i(964, hashMap, AbstractC0032a.i(963, hashMap, AbstractC0032a.i(962, hashMap, AbstractC0032a.i(961, hashMap, AbstractC0032a.i(960, hashMap, AbstractC0032a.i(888, hashMap, AbstractC0032a.i(886, hashMap, AbstractC0032a.i(883, hashMap, AbstractC0032a.i(882, hashMap, AbstractC0032a.i(881, hashMap, AbstractC0032a.i(880, hashMap, AbstractC0032a.i(878, hashMap, AbstractC0032a.i(870, hashMap, AbstractC0032a.i(856, hashMap, AbstractC0032a.i(855, hashMap, AbstractC0032a.i(853, hashMap, AbstractC0032a.i(852, hashMap, AbstractC0032a.i(850, hashMap, AbstractC0032a.i(808, hashMap, AbstractC0032a.i(800, hashMap, AbstractC0032a.i(692, hashMap, AbstractC0032a.i(691, hashMap, AbstractC0032a.i(690, hashMap, AbstractC0032a.i(689, hashMap, AbstractC0032a.i(688, hashMap, AbstractC0032a.i(687, hashMap, AbstractC0032a.i(686, hashMap, AbstractC0032a.i(685, hashMap, AbstractC0032a.i(683, hashMap, AbstractC0032a.i(682, hashMap, AbstractC0032a.i(681, hashMap, AbstractC0032a.i(680, hashMap, AbstractC0032a.i(679, hashMap, AbstractC0032a.i(678, hashMap, AbstractC0032a.i(677, hashMap, AbstractC0032a.i(676, hashMap, AbstractC0032a.i(675, hashMap, AbstractC0032a.i(674, hashMap, AbstractC0032a.i(673, hashMap, AbstractC0032a.i(672, hashMap, AbstractC0032a.i(670, hashMap, arrayList12, 1, "NF"), 1, "BN"), 1, "NR"), 1, "PG"), 1, "TO"), 1, "SB"), 1, "VU"), 1, "FJ"), 1, "PW"), 1, "WF"), 1, "CK"), 1, "NU"), 1, "WS"), 1, "KI"), 1, "NC"), 1, "TV"), 1, "PF"), 1, "TK"), 1, "FM"), 1, "MH"), 1, "001"), 1, "001"), 1, "KP"), 1, "HK"), 1, "MO"), 1, "KH"), 1, "LA"), 1, "001"), 1, "001"), 1, "BD"), 1, "001"), 1, "001"), 1, "001"), 1, "TW"), 1, "001"), 1, "MV"), 1, "LB"), 1, "JO"), 1, "SY"), 1, "IQ"), 1, "KW"), 1, "SA"), 1, "YE"), 1, "OM"), 1, "PS"), 1, "AE"), 1, "IL"), 1, "BH"), 1, "QA"), 1, "BT"), 1, "MN"), 1, "NP"), 1, "001"), 1, "TJ"), 1, "TM"), 1, "AZ"), 1, "GE"), 1, "KG"), 1, "UZ"));
        return hashMap;
    }

    public static C0992w v(m0 m0Var) {
        C4843a defaultCreationExtras = C4843a.f55088b;
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        X x10 = new X(m0Var, C0992w.f16736z, defaultCreationExtras);
        InterfaceC0848d D10 = k.D(C0992w.class);
        String u = D10.u();
        if (u != null) {
            return (C0992w) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public static Da.c w(JSONObject jSONObject) {
        int length;
        String eventName = jSONObject.getString("event_name");
        String string = jSONObject.getString("method");
        Intrinsics.c(string, "mapping.getString(\"method\")");
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.c(ENGLISH, "ENGLISH");
        String upperCase = string.toUpperCase(ENGLISH);
        Intrinsics.c(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        Da.b valueOf = Da.b.valueOf(upperCase);
        String string2 = jSONObject.getString("event_type");
        Intrinsics.c(string2, "mapping.getString(\"event_type\")");
        String upperCase2 = string2.toUpperCase(ENGLISH);
        Intrinsics.c(upperCase2, "(this as java.lang.String).toUpperCase(locale)");
        Da.a valueOf2 = Da.a.valueOf(upperCase2);
        String appVersion = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        int length2 = jSONArray.length();
        if (length2 > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                JSONObject jsonPath = jSONArray.getJSONObject(i10);
                Intrinsics.c(jsonPath, "jsonPath");
                arrayList.add(new Da.f(jsonPath));
                if (i11 >= length2) {
                    break;
                }
                i10 = i11;
            }
        }
        String pathType = jSONObject.optString("path_type", "absolute");
        JSONArray optJSONArray = jSONObject.optJSONArray("parameters");
        int i12 = 0;
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray != null && (length = optJSONArray.length()) > 0) {
            while (true) {
                int i13 = i12 + 1;
                JSONObject jsonParameter = optJSONArray.getJSONObject(i12);
                Intrinsics.c(jsonParameter, "jsonParameter");
                arrayList2.add(new Da.d(jsonParameter));
                if (i13 >= length) {
                    break;
                }
                i12 = i13;
            }
        }
        String componentId = jSONObject.optString("component_id");
        String activityName = jSONObject.optString("activity_name");
        Intrinsics.c(eventName, "eventName");
        Intrinsics.c(appVersion, "appVersion");
        Intrinsics.c(componentId, "componentId");
        Intrinsics.c(pathType, "pathType");
        Intrinsics.c(activityName, "activityName");
        return new Da.c(eventName, valueOf, valueOf2, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
    }

    public static HashMap x(za.f fVar) {
        nh.q c0 = fVar.c0();
        HashMap hashMap = new HashMap();
        hashMap.put("sql", c0.f53110a);
        hashMap.put("arguments", c0.f53111b);
        return hashMap;
    }

    public static boolean y(String orderId) {
        Yg.i iVar;
        Intrinsics.d(orderId, "orderId");
        LiveNotificationService liveNotificationService = LiveNotificationService.f41526d;
        if (liveNotificationService == null || (iVar = liveNotificationService.f41527a) == null) {
            return false;
        }
        V2.r rVar = iVar.f18874d;
        rVar.getClass();
        return ((ConcurrentHashMap) rVar.f16520b).containsKey(orderId);
    }

    public static RootViewsSpy z() {
        RootViewsSpy rootViewsSpy = new RootViewsSpy();
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new io.sentry.android.replay.n(rootViewsSpy, 1));
        return rootViewsSpy;
    }
}

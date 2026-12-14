package com.google.android.gms.internal.auth;

import A.AbstractC0032a;
import Ak.AbstractC0105b;
import Ak.C0109f;
import Ak.C0113j;
import Ak.C0122t;
import B.C0127b0;
import B.C0174z0;
import C2.C0217j;
import I.AbstractC0467j;
import I.C0475s;
import J9.C0535b;
import Na.EnumC0611g;
import Rj.InterfaceC0848d;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import Uj.C0948e;
import a1.AbstractC1115o;
import aa.C1138d;
import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.graphics.Paint;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.ParcelFileDescriptor;
import android.os.UserManager;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.foundation.layout.FillElement;
import androidx.lifecycle.InterfaceC1337k;
import ci.C1633k0;
import ci.C1637m0;
import ci.C1646r0;
import ci.C1648s0;
import com.checkout.address.model.State;
import com.checkout.address.model.StatePickerViewState;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.ShakeInfo;
import com.shakebugs.shake.internal.E2;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import com.talabat.R;
import de.C2959j;
import dl.C3049j0;
import e1.AbstractC3169r;
import e1.C3167p;
import g0.AbstractC3328c;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import i3.RunnableC3658B;
import i7.C3704a;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import io.ktor.utils.io.C3790m;
import io.ktor.utils.io.InterfaceC3796t;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kc.C4032a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p2.C4559a;
import q1.AbstractC4629a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import uk.C4982a;
import uk.C5005y;

/* renamed from: com.google.android.gms.internal.auth.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2083t {

    /* renamed from: a, reason: collision with root package name */
    public static UserManager f29449a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f29450b = false;

    /* renamed from: c, reason: collision with root package name */
    public static C2959j f29451c;

    /* renamed from: d, reason: collision with root package name */
    public static C4032a f29452d;

    public static Rj.B A(Rj.y type) {
        Intrinsics.d(type, "type");
        return new Rj.B(Rj.C.f14558a, type);
    }

    public static boolean B(String str) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        n("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        n("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        m();
        String eglQueryString = EGL14.eglQueryString(eglGetDisplay, 12373);
        return eglQueryString != null && eglQueryString.contains(str);
    }

    public static final c9.d C(Font font) {
        Ol.d fVar;
        c9.k kVar;
        c9.l lVar;
        FontFamily fontFamily = font.getFontFamily();
        if (fontFamily instanceof FontFamily.Default) {
            fVar = c9.g.f23631b;
        } else if (fontFamily instanceof FontFamily.Serif) {
            fVar = c9.j.f23634b;
        } else if (fontFamily instanceof FontFamily.SansSerif) {
            fVar = c9.i.f23633b;
        } else if (fontFamily instanceof FontFamily.Monospace) {
            fVar = c9.h.f23632b;
        } else if (fontFamily instanceof FontFamily.Cursive) {
            fVar = c9.e.f23623b;
        } else {
            if (!(fontFamily instanceof FontFamily.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            FontFamily.Custom custom = (FontFamily.Custom) fontFamily;
            fVar = new c9.f(custom.getNormalFont(), custom.getNormalItalicFont(), custom.getLightFont(), custom.getMediumFont(), custom.getSemiBold(), custom.getBoldFont(), custom.getExtraBoldFont());
        }
        int i10 = P9.h.f12408b[font.getFontStyle().ordinal()];
        if (i10 == 1) {
            kVar = c9.k.f23635a;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            kVar = c9.k.f23636b;
        }
        switch (P9.h.f12409c[font.getFontWeight().ordinal()]) {
            case 1:
                lVar = c9.l.f23638a;
                break;
            case 2:
                lVar = c9.l.f23639b;
                break;
            case 3:
                lVar = c9.l.f23640c;
                break;
            case 4:
                lVar = c9.l.f23641d;
                break;
            case 5:
                lVar = c9.l.f23642e;
                break;
            case 6:
                lVar = c9.l.f23643f;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new c9.d(fVar, kVar, lVar, font.getFontSize(), font.getLineHeight(), font.getLetterSpacing());
    }

    public static String E(AssetFileDescriptor assetFileDescriptor, int i10, boolean z5) {
        try {
            l(assetFileDescriptor);
            int length = (int) assetFileDescriptor.getLength();
            if (assetFileDescriptor.getLength() <= i10) {
                i10 = length;
            } else if (!z5) {
                throw new C4559a("AssetFileDescriptor.getLength() should be <= " + i10);
            }
            byte[] bArr = new byte[i10];
            ParcelFileDescriptor parcelFileDescriptor = assetFileDescriptor.getParcelFileDescriptor();
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                int i11 = 0;
                while (i11 < i10) {
                    int read = fileInputStream.read(bArr, i11, i10 - i11);
                    if (read < 0) {
                        break;
                    }
                    i11 += read;
                }
                if (i11 != i10) {
                    throw new IOException("Couldn't read " + i10 + " bytes from the AssetFileDescriptor");
                }
                parcelFileDescriptor.close();
                assetFileDescriptor.close();
                if (z5) {
                    i10--;
                    while (true) {
                        if (i10 < 0) {
                            i10 = -1;
                            break;
                        }
                        if ((bArr[i10] & (-64)) != -128) {
                            break;
                        }
                        i10--;
                    }
                }
                return new String(bArr, 0, i10, StandardCharsets.UTF_8);
            } finally {
            }
        } catch (Throwable th2) {
            assetFileDescriptor.close();
            throw th2;
        }
    }

    public static void F(FlutterError flutterError) {
        Od.p pVar = Kd.d.a().f9134a;
        Ae.d dVar = pVar.f11351c;
        ((AtomicInteger) dVar.f803a).get();
        Log.isLoggable("FirebaseCrashlytics", 3);
        ((AtomicInteger) dVar.f804b).get();
        Log.isLoggable("FirebaseCrashlytics", 3);
        pVar.f11362p.f12446a.a(new Aa.c(22, pVar, flutterError));
    }

    public static final Uj.H G(kotlin.e eVar) {
        Metadata metadata = (Metadata) eVar.getClass().getAnnotation(Metadata.class);
        if (metadata != null) {
            String[] d12 = metadata.d1();
            if (d12.length == 0) {
                d12 = null;
            }
            if (d12 != null) {
                String[] strings = metadata.d2();
                C0113j c0113j = yk.h.f58562a;
                Intrinsics.d(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(yk.a.a(d12));
                C0113j c0113j2 = yk.h.f58562a;
                yk.g h6 = yk.h.h(byteArrayInputStream, strings);
                C0113j c0113j3 = yk.h.f58562a;
                C4982a c4982a = C5005y.f56422v;
                c4982a.getClass();
                C0109f c0109f = new C0109f(byteArrayInputStream);
                AbstractC0105b abstractC0105b = (AbstractC0105b) c4982a.a(c0109f, c0113j3);
                try {
                    c0109f.a(0);
                    if (!abstractC0105b.isInitialized()) {
                        C0122t c0122t = new C0122t(new Ak.K().getMessage());
                        c0122t.f944a = abstractC0105b;
                        throw c0122t;
                    }
                    C5005y c5005y = (C5005y) abstractC0105b;
                    yk.f fVar = new yk.f(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = eVar.getClass();
                    uk.X x10 = c5005y.f56435p;
                    Intrinsics.c(x10, "proto.typeTable");
                    return new Uj.H(C0948e.f16308b, (dk.L) Uj.A0.g(cls, c5005y, h6, new I3.k(x10), fVar, Tj.a.f15837a));
                } catch (C0122t e10) {
                    e10.f944a = abstractC0105b;
                    throw e10;
                }
            }
        }
        return null;
    }

    public static String H(String str) {
        int J1 = StringsKt.J1(str, '.', 0, 6);
        if (J1 == -1 || J1 == 0) {
            return str;
        }
        String substring = str.substring(0, J1);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static void K(ShakeInfo shakeInfo) {
        try {
            Method z5 = AbstractC2093y.z("setShakeInfo", ShakeInfo.class);
            if (z5 != null) {
                z5.invoke(null, shakeInfo);
            }
        } catch (Exception e10) {
            Log.e("Shake", "Failed to set shake info", e10);
        }
    }

    public static final Pair L(InterfaceC3796t interfaceC3796t, dl.G coroutineScope) {
        Intrinsics.d(interfaceC3796t, "<this>");
        Intrinsics.d(coroutineScope, "coroutineScope");
        C3790m c3790m = new C3790m(true);
        C3790m c3790m2 = new C3790m(true);
        dl.J.x(coroutineScope, null, null, new C0127b0((Object) interfaceC3796t, (Object) c3790m, (Object) c3790m2, (Continuation) null, 4, false), 3).l(new B.M(21, c3790m, c3790m2));
        return new Pair(c3790m, c3790m2);
    }

    public static void M(Activity activity, String str) {
        try {
            Method z5 = AbstractC2093y.z("startFromWrapper", Activity.class, String.class);
            if (z5 != null) {
                z5.invoke(null, activity, str);
            }
        } catch (Exception e10) {
            Log.e("Shake", "Failed to start Shake", e10);
        }
    }

    public static final void N(ISentryExecutorService iSentryExecutorService, SentryOptions options, io.sentry.android.replay.n nVar) {
        Intrinsics.d(options, "options");
        try {
            iSentryExecutorService.submit(new RunnableC3658B(13, nVar, options));
        } catch (Throwable th2) {
            options.getLogger().j(SentryLevel.ERROR, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor", th2);
        }
    }

    public static void O(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public static H P(H h6) {
        if ((h6 instanceof K) || (h6 instanceof I)) {
            return h6;
        }
        if (h6 instanceof Serializable) {
            return new I(h6);
        }
        K k10 = new K();
        k10.f29365a = h6;
        return k10;
    }

    public static C4032a Q() {
        return (C4032a) Preconditions.checkNotNull(f29452d, "CameraUpdateFactory is not initialized");
    }

    public static final void a(final DiComponent di2, final Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(di2, "di");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-573244848);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(di2) : c3507s.h(di2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            io.sentry.config.a.l(di2, p0.h.d(-725615294, new Kj.p() { // from class: J9.a
                @Override // Kj.p
                public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    Function0 goToCountryPicker = (Function0) obj;
                    Function1 unused$var$ = (Function1) obj2;
                    Function0 unused$var$2 = (Function0) obj3;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    Intrinsics.d(goToCountryPicker, "goToCountryPicker");
                    Intrinsics.d(unused$var$, "$unused$var$");
                    Intrinsics.d(unused$var$2, "$unused$var$");
                    if ((intValue & 6) == 0) {
                        intValue |= ((C3507s) interfaceC3500o2).h(goToCountryPicker) ? 4 : 2;
                    }
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.N(intValue & 1, (intValue & 1027) != 1026)) {
                        DiComponent diComponent = DiComponent.this;
                        AbstractC2083t.b(diComponent.checkIsAccountAvailablePrefilledUseCase(), diComponent.isAccountAvailableRepository(), diComponent.saveCardViewStateRepository(), goToCountryPicker, function0, c3507s2, (PrimitiveStateFlowRepository.$stable << 3) | ((intValue << 9) & 7168));
                    } else {
                        c3507s2.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), c3507s, (i11 & 14) | 48, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(di2, function0, i10, 2);
        }
    }

    public static final void b(P8.a checkIsAccountAvailableUseCase, PrimitiveStateFlowRepository isAccountAvailableRepository, J9.v repository, Function0 goToCountryPicker, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(checkIsAccountAvailableUseCase, "checkIsAccountAvailableUseCase");
        Intrinsics.d(isAccountAvailableRepository, "isAccountAvailableRepository");
        Intrinsics.d(repository, "repository");
        Intrinsics.d(goToCountryPicker, "goToCountryPicker");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1378929847);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(checkIsAccountAvailableUseCase) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(isAccountAvailableRepository) : c3507s.h(isAccountAvailableRepository) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(repository) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(goToCountryPicker) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(function0) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            boolean h6 = c3507s.h(checkIsAccountAvailableUseCase) | c3507s.h(repository);
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (h6 || K5 == w6) {
                K5 = new C0535b(checkIsAccountAvailableUseCase, repository, 0);
                c3507s.g0(K5);
            }
            Function1 function1 = (Function1) K5;
            androidx.lifecycle.n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            InterfaceC0848d b7 = xVar.b(J9.t.class);
            ai.n nVar = new ai.n(4);
            nVar.a(xVar.b(J9.t.class), function1);
            androidx.lifecycle.f0 i12 = AbstractC4629a.i(b7, a2, null, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            c3507s = c3507s;
            J9.t tVar = (J9.t) i12;
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(tVar.f8390z.f8412i, c3507s, 0);
            InterfaceC3475b0 b10 = androidx.compose.runtime.d.b(isAccountAvailableRepository.getFlow(), c3507s, 0);
            Boolean bool = (Boolean) b10.getValue();
            bool.getClass();
            boolean f6 = c3507s.f(b10) | ((57344 & i11) == 16384);
            Object K9 = c3507s.K();
            if (f6 || K9 == w6) {
                K9 = new Qg.g(function0, b10, null, 21);
                c3507s.g0(K9);
            }
            C3474b.f(c3507s, bool, (Function2) K9);
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0475s a10 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d7 = q1.q.d(c0876k, c3507s, a10, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                q1.s.b(hashCode, c3507s, hashCode, d7);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            im.c.c((J9.u) b8.getValue(), tVar.x(), goToCountryPicker, "rm_implicit_email_input", "rm_implicit_phone_input", c3507s, 27648 | ((i11 >> 3) & 896), 0);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new B.L0(checkIsAccountAvailableUseCase, isAccountAvailableRepository, repository, goToCountryPicker, function0, i10, 2);
        }
    }

    public static Object c(Object obj, String str) {
        Field declaredField;
        try {
            if (str.equals("mWindowManager")) {
                for (Class<?> cls = obj.getClass(); cls != Object.class && cls != null; cls = cls.getSuperclass()) {
                    Field[] declaredFields = cls.getDeclaredFields();
                    int length = declaredFields.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        declaredField = declaredFields[i10];
                        if (!str.equals(declaredField.getName())) {
                        }
                    }
                }
                throw new NoSuchFieldException("Field: $name is not found in class: $clazz");
            }
            declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Exception e10) {
            d4.a("getFieldValue failed", e10);
            return null;
        }
    }

    public static ArrayList d(Activity activity) {
        ArrayList arrayList = new ArrayList();
        Object c2 = c(activity.getWindowManager(), "mGlobal");
        Object c4 = c(c2, "mRoots");
        Object c10 = c(c2, "mParams");
        Object[] array = c4 != null ? ((List) c4).toArray() : null;
        List list = (List) c10;
        int i10 = 0;
        WindowManager.LayoutParams[] layoutParamsArr = list != null ? (WindowManager.LayoutParams[]) list.toArray(new WindowManager.LayoutParams[0]) : null;
        if (array != null) {
            int i11 = 0;
            while (i11 < array.length) {
                Object c11 = c(array[i11], "mView");
                if (c11 != null) {
                    View view = (View) c11;
                    if (view.getVisibility() == 0) {
                        arrayList.add(new E2(view, (layoutParamsArr == null || i11 >= layoutParamsArr.length) ? null : layoutParamsArr[i11]));
                    }
                }
                i11++;
            }
        }
        if (arrayList.isEmpty()) {
            Object c12 = c(c2, "mViews");
            View[] viewArr = c12 instanceof ArrayList ? (View[]) ((ArrayList) c12).toArray(new View[0]) : (View[]) c12;
            if (viewArr != null) {
                while (i10 < viewArr.length) {
                    arrayList.add(new E2(viewArr[i10], (layoutParamsArr == null || i10 >= layoutParamsArr.length) ? null : layoutParamsArr[i10]));
                    i10++;
                }
            }
        }
        return arrayList;
    }

    public static void e(Kf.l lVar) {
        if (!lVar.f9225f) {
            throw new IllegalStateException("AdSession is not started");
        }
        k(lVar);
    }

    public static final void f(State state, List filteredStates, Function1 onQueryChanged, Function1 onStateSelected, Function0 onDismiss, StatePickerViewState viewState, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(filteredStates, "filteredStates");
        Intrinsics.d(onQueryChanged, "onQueryChanged");
        Intrinsics.d(onStateSelected, "onStateSelected");
        Intrinsics.d(onDismiss, "onDismiss");
        Intrinsics.d(viewState, "viewState");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1685882740);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(state) : c3507s.h(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(filteredStates) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(onQueryChanged) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(onStateSelected) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(onDismiss) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= (262144 & i10) == 0 ? c3507s.f(viewState) : c3507s.h(viewState) ? 131072 : 65536;
        }
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = new d1.y(27);
                c3507s.g0(K5);
            }
            im.c.b(state, filteredStates, onQueryChanged, onDismiss, (Function1) K5, viewState, p0.h.d(325306770, new J9.o(state, onStateSelected, viewState, 7), c3507s), c3507s, (i11 & 14) | 1597440 | (i11 & 112) | (i11 & 896) | ((i11 >> 3) & 7168) | ((W9.q.f17850f | W9.m.$stable) << 15) | (i11 & 458752));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3704a(state, filteredStates, onQueryChanged, onStateSelected, onDismiss, viewState, i10, 1);
        }
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                AbstractC2093y.k("IOUtil", "closeSecure IOException");
            }
        }
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final void i(m9.l lVar, DesignTokens designTokens, PaymentState paymentState, Function0 onClick, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        int i12;
        Intrinsics.d(paymentState, "paymentState");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-809730713);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(lVar) : c3507s.h(lVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(paymentState) : c3507s.h(paymentState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(onClick) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            C0475s a2 = I.r.a(AbstractC0467j.g(16), C4822c.m, c3507s, 6);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, c4834o);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a2, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            boolean z5 = paymentState instanceof PaymentState.Declined;
            PaymentState.Declined declined = z5 ? (PaymentState.Declined) paymentState : null;
            if (declined == null) {
                c3507s.W(1477563386);
                c3507s.p(false);
            } else {
                c3507s.W(1477563387);
                String message = declined.getReason();
                Intrinsics.d(message, "message");
                Utils utils = Utils.INSTANCE;
                DesignTokens designTokens2 = lVar.f51736b;
                W9.p a10 = lVar.a(message, utils.errorColor(designTokens2), utils.footnoteFont(designTokens2));
                C1138d c1138d = a10.f17848a;
                Y9.d dVar = a10.f17849b;
                Object K5 = c3507s.K();
                if (K5 == C3498n.f45850a) {
                    K5 = new d1.y(23);
                    c3507s.g0(K5);
                }
                kotlin.jvm.internal.j.e(c1138d, dVar, androidx.compose.ui.platform.a.a(AbstractC1115o.a(c4834o, false, (Function1) K5), "stored_card_pay_button_error"), c3507s, 0);
                c3507s.p(false);
            }
            B9.m mVar = lVar.f51735a;
            if (Intrinsics.areEqual(paymentState, PaymentState.InProgress.INSTANCE)) {
                i12 = R.string.cko_pay_button_payment_processing;
            } else if (Intrinsics.areEqual(paymentState, PaymentState.Completed.INSTANCE)) {
                i12 = R.string.cko_pay_button_payment_complete;
            } else {
                if (!Intrinsics.areEqual(paymentState, PaymentState.Default.INSTANCE) && !z5) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = R.string.cko_pay_button;
            }
            String a11 = mVar.a(i12);
            int i13 = ((i11 >> 3) & 896) | 196656 | (DesignTokens.$stable << 9);
            int i14 = i11 << 6;
            AbstractC2093y.a(a11, true, onClick, designTokens, paymentState, "stored_card_pay_button", c3507s, i13 | (i14 & 7168) | (PaymentState.$stable << 12) | (i14 & 57344));
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I.E(lVar, designTokens, paymentState, onClick, i10, 4);
        }
    }

    public static boolean j(String str) {
        if (str == null || !str.startsWith("omid-native")) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (!"omid-native".equals(parse.getScheme())) {
                return false;
            }
            Qb.a.e(parse);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void k(Kf.l lVar) {
        if (lVar.f9226g) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    public static void l(AssetFileDescriptor assetFileDescriptor) {
        if (assetFileDescriptor.getStartOffset() < 0) {
            throw new IllegalArgumentException("AssetFileDescriptor offset should be >= 0");
        }
        if (assetFileDescriptor.getLength() != -1 && assetFileDescriptor.getLength() < 0) {
            throw new IllegalArgumentException("AssetFileDescriptor should have valid length");
        }
        if (assetFileDescriptor.getDeclaredLength() != -1 && assetFileDescriptor.getDeclaredLength() < 0) {
            throw new IllegalArgumentException("AssetFileDescriptor should have valid declared length");
        }
        if (assetFileDescriptor.getLength() == -1 && assetFileDescriptor.getStartOffset() != 0) {
            throw new UnsupportedOperationException("AssetFileDescriptor offset should be 0 for unknown length");
        }
        if (assetFileDescriptor.getLength() == -1) {
            throw new UnsupportedOperationException("AssetFileDescriptor should have known length");
        }
    }

    public static void m() {
        StringBuilder sb2 = new StringBuilder();
        Vb.c.i(4, "initialCapacity");
        Object[] objArr = new Object[4];
        boolean z5 = false;
        int i10 = 0;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z5) {
                sb2.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x" + Integer.toHexString(glGetError);
            }
            sb2.append("glError: ");
            sb2.append(gluErrorString);
            Integer valueOf = Integer.valueOf(glGetError);
            int i11 = i10 + 1;
            int f6 = hd.B.f(objArr.length, i11);
            if (f6 > objArr.length) {
                objArr = Arrays.copyOf(objArr, f6);
            }
            objArr[i10] = valueOf;
            z5 = true;
            i10 = i11;
        }
        if (z5) {
            throw new C0217j(sb2.toString(), hd.J.y(i10, objArr));
        }
    }

    public static void n(String str, boolean z5) {
        if (z5) {
            return;
        }
        hd.F f6 = hd.J.f46228b;
        throw new C0217j(str, hd.l0.f46302e);
    }

    public static final double o(int i10, int i11, int i12, int i13, int i14) {
        double d7 = i12 / i10;
        double d8 = i13 / i11;
        int d10 = AbstractC3328c.d(i14);
        if (d10 == 0) {
            return Math.max(d7, d8);
        }
        if (d10 == 1) {
            return Math.min(d7, d8);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void p(InterfaceC3796t interfaceC3796t, io.ktor.utils.io.G first, C3790m c3790m) {
        Intrinsics.d(interfaceC3796t, "<this>");
        Intrinsics.d(first, "first");
        dl.J.x(C3049j0.f43008a, dl.W.f42970a, null, new F.C(interfaceC3796t, first, c3790m, (Continuation) null), 2).l(new B.M(20, first, c3790m));
    }

    public static final void q(Vl.p pVar, Vl.A a2) {
        try {
            IOException iOException = null;
            for (Vl.A a10 : pVar.g(a2)) {
                try {
                    if (pVar.h(a10).f17172c) {
                        q(pVar, a10);
                    }
                    pVar.d(a10);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static RuntimeException r(Exception exc) {
        return exc instanceof RuntimeException ? (RuntimeException) exc : new RuntimeException(exc);
    }

    public static ci.M s(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new ci.M((String) obj, ((Double) obj2).doubleValue(), (C1633k0) list.get(2));
    }

    public static C1637m0 t(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformBitmap");
        ci.K k10 = (ci.K) obj2;
        C1646r0 c1646r0 = (C1646r0) list.get(2);
        C1648s0 c1648s0 = (C1648s0) list.get(3);
        Double d7 = (Double) list.get(4);
        Double d8 = (Double) list.get(5);
        C1633k0 c1633k0 = (C1633k0) list.get(6);
        Object obj3 = list.get(7);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj3).doubleValue();
        Object obj4 = list.get(8);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue2 = ((Double) obj4).doubleValue();
        Object obj5 = list.get(9);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj5).longValue();
        Object obj6 = list.get(10);
        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj6).booleanValue();
        Object obj7 = list.get(11);
        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        return new C1637m0(str, k10, c1646r0, c1648s0, d7, d8, c1633k0, doubleValue, doubleValue2, longValue, booleanValue, ((Boolean) obj7).booleanValue());
    }

    public static ei.w u(List list) {
        return new ei.w((Long) list.get(0));
    }

    public static final float v(Layout layout, int i10, Paint paint) {
        float abs;
        float width;
        float lineLeft = layout.getLineLeft(i10);
        C3167p c3167p = AbstractC3169r.f43902a;
        if (layout.getEllipsisCount(i10) <= 0 || layout.getParagraphDirection(i10) != 1 || lineLeft >= BitmapDescriptorFactory.HUE_RED) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i10) + layout.getLineStart(i10)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if ((paragraphAlignment == null ? -1 : g1.d.f45078a[paragraphAlignment.ordinal()]) == 1) {
            abs = Math.abs(lineLeft);
            width = (layout.getWidth() - measureText) / 2.0f;
        } else {
            abs = Math.abs(lineLeft);
            width = layout.getWidth() - measureText;
        }
        return width + abs;
    }

    public static final float w(Layout layout, int i10, Paint paint) {
        float width;
        float width2;
        C3167p c3167p = AbstractC3169r.f43902a;
        if (layout.getEllipsisCount(i10) <= 0) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (layout.getParagraphDirection(i10) != -1 || layout.getWidth() >= layout.getLineRight(i10)) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float measureText = paint.measureText("…") + (layout.getLineRight(i10) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i10) + layout.getLineStart(i10)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if ((paragraphAlignment != null ? g1.d.f45078a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i10);
            width2 = (layout.getWidth() - measureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i10);
            width2 = layout.getWidth() - measureText;
        }
        return width - width2;
    }

    public static int x() {
        return EnumC0611g.Login.a();
    }

    public static void y(NetworkRequest networkRequest) {
        try {
            Method z5 = AbstractC2093y.z("insertNetworkRequest", NetworkRequest.class);
            if (z5 != null) {
                z5.invoke(null, networkRequest);
            }
        } catch (Exception e10) {
            Log.e("Shake", "Failed to insert network request", e10);
        }
    }

    public static void z(NotificationEvent notificationEvent) {
        try {
            Method z5 = AbstractC2093y.z("insertNotificationEvent", NotificationEvent.class);
            if (z5 != null) {
                z5.invoke(null, notificationEvent);
            }
        } catch (Exception e10) {
            Log.e("Shake", "Failed to insert notification event", e10);
        }
    }

    public abstract void D(ByteBuffer byteBuffer);

    public abstract void I();

    public abstract int J(ByteBuffer byteBuffer, boolean z5);
}

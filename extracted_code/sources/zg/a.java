package Zg;

import B.V0;
import Hh.C0452h;
import Hh.ComponentCallbacks2C0456l;
import Hh.InterfaceC0448d;
import Hh.K;
import Hh.w;
import I2.C0484b;
import Ih.i;
import Ih.j;
import O4.C0640g;
import P4.y;
import Rh.m;
import Rh.s;
import S0.C0871h0;
import Vb.c;
import a4.C1123a;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import b2.C1439b;
import b2.InterfaceC1440c;
import bb.C1513a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.gson.internal.n;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import db.C2881a;
import de.C2959j;
import e.InterfaceC3078D;
import e3.InterfaceC3177d;
import f4.InterfaceC3273c;
import g0.AbstractC3328c;
import gd.p;
import gd.q;
import io.flutter.plugin.platform.B;
import io.flutter.plugin.platform.g;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.k;
import io.flutter.plugin.platform.l;
import io.flutter.plugin.platform.o;
import io.flutter.plugin.platform.r;
import io.sentry.Breadcrumb;
import io.sentry.C3846c0;
import io.sentry.C3850d1;
import io.sentry.IVersionDetector;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.N;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.T;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.cache.tape.d;
import io.sentry.util.LazyEvaluator;
import j0.f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import k3.AbstractC4011b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.C4321x0;
import nc.C4416t0;
import nc.C4417u;
import nc.C4419v;
import nc.EnumC4411q0;
import o2.C4479d;
import y3.C5299i;
import y3.InterfaceC5297g;
import z2.D;

/* loaded from: classes.dex */
public final class a implements InterfaceC1440c, OnFailureListener, n, InterfaceC3177d, InterfaceC3273c, q, s, i, j, IVersionDetector, d, lb.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19318a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f19319b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f19318a = i10;
        this.f19319b = obj;
    }

    public static Boolean q(String str, List list, List list2) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (str.startsWith((String) it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    public static a x(String str) {
        return new a(29, (TextUtils.isEmpty(str) || str.length() > 1) ? EnumC4411q0.UNINITIALIZED : C4416t0.e(str.charAt(0)));
    }

    @Override // Rh.s
    public void B(int i10, double d7, double d8) {
        r rVar = (r) this.f19319b;
        if (rVar.G(i10)) {
            return;
        }
        l lVar = (l) rVar.f47473o.get(i10);
        if (lVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i10);
        } else {
            int j10 = rVar.j(d7);
            int j11 = rVar.j(d8);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lVar.getLayoutParams();
            layoutParams.topMargin = j10;
            layoutParams.leftMargin = j11;
            lVar.setLayoutParams(layoutParams);
        }
    }

    @Override // Rh.s
    public void J(int i10) {
        View view;
        switch (this.f19318a) {
            case 15:
                r rVar = (r) this.f19319b;
                if (rVar.G(i10)) {
                    view = ((B) rVar.f47470j.get(Integer.valueOf(i10))).g();
                } else {
                    h hVar = (h) rVar.f47472l.get(i10);
                    if (hVar == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i10);
                        break;
                    } else {
                        view = hVar.getView();
                    }
                }
                if (view != null) {
                    view.clearFocus();
                    break;
                } else {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i10);
                    break;
                }
            default:
                h hVar2 = (h) ((io.flutter.plugin.platform.q) this.f19319b).f47454i.get(i10);
                if (hVar2 != null) {
                    View view2 = hVar2.getView();
                    if (view2 != null) {
                        view2.clearFocus();
                        break;
                    } else {
                        Log.e("PlatformViewsController2", "Clearing focus on a null view with id: " + i10);
                        break;
                    }
                } else {
                    Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + i10);
                    break;
                }
        }
    }

    @Override // Rh.s
    public long a(Rh.n nVar) {
        long id2;
        l lVar;
        r rVar = (r) this.f19319b;
        r.a(rVar, nVar);
        double d7 = nVar.f14514d;
        double d8 = nVar.f14513c;
        int i10 = nVar.f14511a;
        SparseArray sparseArray = rVar.f47473o;
        if (sparseArray.get(i10) != null) {
            throw new IllegalStateException(f.f(i10, "Trying to create an already created platform view, view id: "));
        }
        if (rVar.f47466f == null) {
            throw new IllegalStateException(f.f(i10, "Texture registry is null. This means that platform views controller was detached, view id: "));
        }
        if (rVar.f47464d == null) {
            throw new IllegalStateException(f.f(i10, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
        }
        h b7 = rVar.b(nVar, true);
        View view = b7.getView();
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        if (c.V(view, new C4321x0(2, r.f47460x))) {
            if (nVar.f14518h == 2) {
                r.e(19);
                if (rVar.f47465e.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                return -2L;
            }
            if (!rVar.f47479v) {
                r.e(20);
                k h6 = r.h(rVar.f47466f);
                B b8 = B.b(rVar.f47463c, rVar.f47469i, b7, h6, rVar.j(d8), rVar.j(d7), nVar.f14511a, new o(1, rVar, nVar));
                if (b8 != null) {
                    rVar.f47470j.put(Integer.valueOf(i10), b8);
                    View view2 = b7.getView();
                    rVar.f47471k.put(view2.getContext(), view2);
                    return h6.getId();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + nVar.f14512b + " with id: " + i10);
            }
        }
        r.e(23);
        int j10 = rVar.j(d8);
        int j11 = rVar.j(d7);
        if (rVar.f47479v) {
            lVar = new l(rVar.f47463c);
            id2 = -1;
        } else {
            k h10 = r.h(rVar.f47466f);
            l lVar2 = new l(rVar.f47463c, h10);
            id2 = h10.getId();
            lVar = lVar2;
        }
        lVar.setTouchProcessor(rVar.f47462b);
        lVar.b(j10, j11);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(j10, j11);
        int j12 = rVar.j(nVar.f14515e);
        int j13 = rVar.j(nVar.f14516f);
        layoutParams.topMargin = j12;
        layoutParams.leftMargin = j13;
        lVar.setLayoutParams(layoutParams);
        View view3 = b7.getView();
        view3.setLayoutParams(new FrameLayout.LayoutParams(j10, j11));
        view3.setImportantForAccessibility(4);
        lVar.addView(view3);
        lVar.setOnDescendantFocusChangeListener(new o(0, rVar, nVar));
        rVar.f47464d.addView(lVar);
        sparseArray.append(i10, lVar);
        w wVar = rVar.f47464d;
        if (wVar == null) {
            return id2;
        }
        b7.onFlutterViewAttached(wVar);
        return id2;
    }

    @Override // gd.q
    public Iterator b(gd.r rVar, CharSequence charSequence) {
        return new p(this, rVar, charSequence, 0);
    }

    @Override // Rh.s
    public void c(boolean z5) {
        ((r) this.f19319b).f47476r = z5;
    }

    @Override // f4.InterfaceC3273c
    public void d(int i10, Object obj) {
        String str;
        switch (i10) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i10 == 6 || i10 == 7 || i10 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.f19319b).setResultCode(i10);
    }

    @Override // io.sentry.cache.tape.d
    public Object e(byte[] bArr) {
        SentryAndroidOptions sentryAndroidOptions = ((PersistingScopeObserver) this.f19319b).f49010a;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), PersistingScopeObserver.f49007f));
            try {
                Breadcrumb breadcrumb = (Breadcrumb) sentryAndroidOptions.getSerializer().d(bufferedReader, Breadcrumb.class);
                bufferedReader.close();
                return breadcrumb;
            } finally {
            }
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().h(SentryLevel.ERROR, th2, "Error reading entity from scope cache", new Object[0]);
            return null;
        }
    }

    @Override // Rh.s
    public void f(int i10, int i11) {
        View view;
        switch (this.f19318a) {
            case 15:
                r rVar = (r) this.f19319b;
                if (i11 != 0 && i11 != 1) {
                    throw new IllegalStateException(f.e(i11, i10, "Trying to set unknown direction value: ", "(view id: ", ")"));
                }
                if (rVar.G(i10)) {
                    view = ((B) rVar.f47470j.get(Integer.valueOf(i10))).g();
                } else {
                    h hVar = (h) rVar.f47472l.get(i10);
                    if (hVar == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i10);
                        return;
                    }
                    view = hVar.getView();
                }
                if (view != null) {
                    view.setLayoutDirection(i11);
                    return;
                }
                Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i10);
                return;
            default:
                h hVar2 = (h) ((io.flutter.plugin.platform.q) this.f19319b).f47454i.get(i10);
                if (hVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i10);
                    return;
                }
                View view2 = hVar2.getView();
                if (view2 != null) {
                    view2.setLayoutDirection(i11);
                    return;
                }
                Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i10);
                return;
        }
    }

    @Override // b2.InterfaceC1440c
    public Object g(C1439b c1439b) {
        return ((Function1) this.f19319b).invoke(c1439b);
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        return new Bd.o((Context) ((Je.c) this.f19319b).f8487b, new C4419v(9), new C4417u(9), 22);
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        int i10 = this.f19318a;
        Object obj = this.f19319b;
        switch (i10) {
            case 6:
                Class cls = (Class) obj;
                try {
                    return com.google.gson.internal.s.f33313a.a(cls);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
                }
            default:
                Constructor constructor = (Constructor) obj;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e11) {
                    y yVar = Pe.c.f12451a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e11);
                } catch (InstantiationException e12) {
                    throw new RuntimeException("Failed to invoke constructor '" + Pe.c.b(constructor) + "' with no args", e12);
                } catch (InvocationTargetException e13) {
                    throw new RuntimeException("Failed to invoke constructor '" + Pe.c.b(constructor) + "' with no args", e13.getCause());
                }
        }
    }

    @Override // io.sentry.cache.tape.d
    public void i(Comparable comparable, OutputStream outputStream) {
        Breadcrumb breadcrumb = (Breadcrumb) comparable;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, PersistingScopeObserver.f49007f));
        try {
            ((PersistingScopeObserver) this.f19319b).f49010a.getSerializer().b(breadcrumb, bufferedWriter);
            bufferedWriter.close();
        } catch (Throwable th2) {
            try {
                bufferedWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IVersionDetector
    public boolean j() {
        return C3850d1.d().c(((SentryAndroidOptions) this.f19319b).getFatalLogger());
    }

    public void k(T t9) {
        ((N) this.f19319b).getClass();
        if (Build.VERSION.SDK_INT <= 28) {
            String callingPackage = t9.getCallingPackage();
            String packageName = t9.getContext().getPackageName();
            if (callingPackage == null || !callingPackage.equals(packageName)) {
                throw new SecurityException("Provider does not allow for granting of Uri permissions");
            }
        }
    }

    @Override // Rh.s
    public void l(Rh.o oVar) {
        switch (this.f19318a) {
            case 15:
                int i10 = oVar.f14520a;
                r rVar = (r) this.f19319b;
                float f6 = rVar.f47463c.getResources().getDisplayMetrics().density;
                if (rVar.G(i10)) {
                    ((B) rVar.f47470j.get(Integer.valueOf(i10))).c(rVar.i(f6, oVar, true));
                    break;
                } else {
                    h hVar = (h) rVar.f47472l.get(i10);
                    if (hVar == null) {
                        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i10);
                        break;
                    } else {
                        View view = hVar.getView();
                        if (view == null) {
                            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i10);
                            break;
                        } else {
                            view.dispatchTouchEvent(rVar.i(f6, oVar, false));
                            break;
                        }
                    }
                }
            default:
                int i11 = oVar.f14520a;
                io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f19319b;
                float f10 = qVar.f47448c.getResources().getDisplayMetrics().density;
                h hVar2 = (h) qVar.f47454i.get(i11);
                if (hVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i11);
                    break;
                } else {
                    View view2 = hVar2.getView();
                    if (view2 == null) {
                        Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i11);
                        break;
                    } else {
                        long j10 = oVar.f14533p;
                        int i12 = oVar.f14524e;
                        MotionEvent w6 = qVar.f47456k.w(K.c(j10));
                        List<List> list = (List) oVar.f14526g;
                        ArrayList arrayList = new ArrayList();
                        for (List list2 : list) {
                            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                            double d7 = f10;
                            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d7);
                            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d7);
                            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d7);
                            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d7);
                            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d7);
                            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d7);
                            arrayList.add(pointerCoords);
                        }
                        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i12]);
                        if (w6 == null) {
                            List<List> list3 = (List) oVar.f14525f;
                            ArrayList arrayList2 = new ArrayList();
                            for (List list4 : list3) {
                                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                                pointerProperties.id = ((Integer) list4.get(0)).intValue();
                                pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                                arrayList2.add(pointerProperties);
                            }
                            w6 = MotionEvent.obtain(oVar.f14521b.longValue(), oVar.f14522c.longValue(), oVar.f14523d, oVar.f14524e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i12]), pointerCoordsArr, oVar.f14527h, oVar.f14528i, oVar.f14529j, oVar.f14530k, oVar.f14531l, oVar.m, oVar.n, oVar.f14532o);
                        } else if (pointerCoordsArr.length >= 1) {
                            w6.offsetLocation(pointerCoordsArr[0].x - w6.getX(), pointerCoordsArr[0].y - w6.getY());
                        }
                        view2.dispatchTouchEvent(w6);
                        break;
                    }
                }
        }
    }

    public v.j m(Context context, cb.a aVar, C0640g sessionProvider) {
        Drawable drawable;
        C2881a c2881a;
        C1513a c1513a = (C1513a) this.f19319b;
        Intrinsics.d(context, "context");
        Intrinsics.d(sessionProvider, "sessionProvider");
        Km.f d7 = aVar.d();
        if (d7 == null) {
            d7 = new C1123a(24).d();
        }
        String F5 = d7.F();
        v.i iVar = new v.i((F5 == null || (c2881a = (C2881a) sessionProvider.f11127a.get(F5)) == null) ? null : c2881a.c());
        V0 f6 = aVar.f();
        if (f6 != null) {
            Integer u = f6.u();
            if (u != null) {
                iVar.k(u.intValue());
            }
            C2959j z5 = f6.z();
            if (z5 != null) {
                iVar.l(1, z5);
            }
            C2959j v10 = f6.v();
            if (v10 != null) {
                iVar.l(2, v10);
            }
            C2959j w6 = f6.w();
            if (w6 != null) {
                iVar.m(w6);
            }
        }
        Boolean m = aVar.m();
        if (m != null) {
            iVar.y(m.booleanValue());
        }
        Integer k10 = aVar.k();
        if (k10 != null) {
            iVar.u(k10.intValue());
        }
        Boolean l10 = aVar.l();
        if (l10 != null) {
            iVar.v(l10.booleanValue());
        }
        Boolean h6 = aVar.h();
        if (h6 != null) {
            iVar.s(h6.booleanValue());
        }
        Boolean c2 = aVar.c();
        if (c2 != null) {
            iVar.h(c2.booleanValue());
        }
        Boolean g8 = aVar.g();
        if (g8 != null) {
            iVar.n(g8.booleanValue());
        }
        Boolean j10 = aVar.j();
        if (j10 != null) {
            iVar.t(j10.booleanValue());
        }
        V2.r e10 = aVar.e();
        if (e10 != null) {
            String m6 = e10.m();
            if (m6 != null) {
                c1513a.getClass();
                Resources resources = context.getResources();
                int identifier = C1513a.f22981a.a(m6) ? resources.getIdentifier(m6, null, null) : resources.getIdentifier(m6, "drawable", context.getPackageName());
                Bitmap I10 = (identifier == 0 || (drawable = context.getDrawable(identifier)) == null) ? null : android.support.v4.media.session.a.I(drawable);
                if (I10 != null) {
                    iVar.i(I10);
                }
            }
            Integer n = e10.n();
            if (n != null) {
                iVar.j(n.intValue());
            }
        }
        V0 b7 = aVar.b();
        if (b7 != null) {
            String B10 = b7.B();
            c1513a.getClass();
            Resources resources2 = context.getResources();
            int identifier2 = B10 == null ? 0 : C1513a.f22981a.a(B10) ? resources2.getIdentifier(B10, null, null) : resources2.getIdentifier(B10, "anim", context.getPackageName());
            String C9 = b7.C();
            Resources resources3 = context.getResources();
            int identifier3 = C9 == null ? 0 : C1513a.f22981a.a(C9) ? resources3.getIdentifier(C9, null, null) : resources3.getIdentifier(C9, "anim", context.getPackageName());
            if (identifier2 != 0 && identifier3 != 0) {
                iVar.w(context, identifier2, identifier3);
            }
            String x10 = b7.x();
            Resources resources4 = context.getResources();
            int identifier4 = x10 == null ? 0 : C1513a.f22981a.a(x10) ? resources4.getIdentifier(x10, null, null) : resources4.getIdentifier(x10, "anim", context.getPackageName());
            String y6 = b7.y();
            Resources resources5 = context.getResources();
            int identifier5 = y6 != null ? C1513a.f22981a.a(y6) ? resources5.getIdentifier(y6, null, null) : resources5.getIdentifier(y6, "anim", context.getPackageName()) : 0;
            if (identifier4 != 0 && identifier5 != 0) {
                iVar.o(context, identifier4, identifier5);
            }
        }
        C0871h0 i10 = aVar.i();
        if (i10 != null) {
            Double l11 = i10.l();
            if (l11 != null) {
                double doubleValue = l11.doubleValue();
                c1513a.getClass();
                int i11 = (int) ((doubleValue * context.getResources().getDisplayMetrics().density) + 0.5d);
                Integer d8 = i10.d();
                if (d8 == null) {
                    iVar.p(i11);
                } else {
                    iVar.q(i11, d8.intValue());
                }
            }
            Double m8 = i10.m();
            if (m8 != null) {
                double doubleValue2 = m8.doubleValue();
                c1513a.getClass();
                iVar.r((int) ((doubleValue2 * context.getResources().getDisplayMetrics().density) + 0.5d));
            }
            Double e11 = i10.e();
            if (e11 != null) {
                iVar.b((int) e11.doubleValue());
            }
            Boolean g9 = i10.g();
            if (g9 != null) {
                iVar.d(g9.booleanValue());
            }
            Integer h10 = i10.h();
            if (h10 != null) {
                iVar.e(h10.intValue());
            }
            Integer f10 = i10.f();
            if (f10 != null) {
                iVar.c(f10.intValue());
            }
            Integer i12 = i10.i();
            if (i12 != null) {
                iVar.f(i12.intValue());
            }
            Integer k11 = i10.k();
            if (k11 != null) {
                iVar.x(k11.intValue());
            }
            Boolean j11 = i10.j();
            if (j11 != null) {
                iVar.g(j11.booleanValue());
            }
        }
        v.j a2 = iVar.a();
        Intent intent = a2.f56537a;
        Intrinsics.c(intent, "intent");
        Map z6 = d7.z();
        if (z6 != null) {
            intent.putExtra("com.android.browser.headers", Hf.c.q(z6));
        }
        if (intent.getPackage() != null) {
            return a2;
        }
        String F8 = d7.F();
        if (F8 != null) {
            intent.setPackage(F8);
            return a2;
        }
        C4479d w10 = d7.w(context);
        if (Intrinsics.areEqual(d7.D(), Boolean.TRUE)) {
            q1.s.j(a2, context, w10);
            return a2;
        }
        q1.s.i(a2, context, w10);
        return a2;
    }

    public void n(Rh.n nVar) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f19319b;
        C0484b c0484b = qVar.f47446a;
        String str = nVar.f14512b;
        int i10 = nVar.f14511a;
        ByteBuffer byteBuffer = nVar.f14519i;
        io.flutter.plugin.platform.i iVar = (io.flutter.plugin.platform.i) c0484b.f7155a.get(str);
        if (iVar == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        h create = iVar.create(qVar.f47448c, i10, byteBuffer != null ? iVar.getCreateArgsCodec().decodeMessage(byteBuffer) : null);
        View view = create.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(nVar.f14517g);
        qVar.f47454i.put(i10, create);
        w wVar = qVar.f47449d;
        if (wVar == null) {
            return;
        }
        create.onFlutterViewAttached(wVar);
    }

    public CharSequence o(Rh.l lVar) {
        Activity activity = ((g) this.f19319b).f47424a;
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (clipboardManager.hasPrimaryClip()) {
            try {
                try {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null) {
                        if (lVar != null) {
                            if (lVar == Rh.l.f14505a) {
                            }
                        }
                        ClipData.Item itemAt = primaryClip.getItemAt(0);
                        CharSequence text = itemAt.getText();
                        if (text != null) {
                            return text;
                        }
                        try {
                            Uri uri = itemAt.getUri();
                            if (uri == null) {
                                Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                                return null;
                            }
                            String scheme = uri.getScheme();
                            if (!scheme.equals(RemoteMessageConst.Notification.CONTENT)) {
                                Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                                return null;
                            }
                            AssetFileDescriptor openTypedAssetFileDescriptor = activity.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence coerceToText = itemAt.coerceToText(activity);
                            if (openTypedAssetFileDescriptor == null) {
                                return coerceToText;
                            }
                            try {
                                openTypedAssetFileDescriptor.close();
                                return coerceToText;
                            } catch (IOException e10) {
                                charSequence = coerceToText;
                                e = e10;
                                Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                return charSequence;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            charSequence = text;
                        }
                    }
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (FileNotFoundException unused) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return charSequence;
            } catch (SecurityException e13) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e13);
                return charSequence;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ConnectionResult connectionResult;
        if ((exc instanceof Fb.c) && (connectionResult = ((Fb.c) exc).f5104a.f28746d) != null && connectionResult.f28685b == 24) {
            ((com.google.android.gms.net.b) this.f19319b).f30882b.set(SystemClock.elapsedRealtime());
        }
    }

    public ArrayList p(StackTraceElement[] stackTraceElementArr, boolean z5) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z5 || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    io.sentry.protocol.r rVar = new io.sentry.protocol.r();
                    SentryOptions sentryOptions = (SentryOptions) this.f19319b;
                    rVar.f49428k = q(className, sentryOptions.getInAppIncludes(), sentryOptions.getInAppExcludes());
                    rVar.f49423f = className;
                    rVar.f49422e = stackTraceElement.getMethodName();
                    rVar.f49421d = stackTraceElement.getFileName();
                    if (stackTraceElement.getLineNumber() >= 0) {
                        rVar.f49424g = Integer.valueOf(stackTraceElement.getLineNumber());
                    }
                    rVar.m = Boolean.valueOf(stackTraceElement.isNativeMethod());
                    arrayList.add(rVar);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public D r(k3.o oVar, InterfaceC5297g interfaceC5297g, int i10) {
        C2.y yVar = (C2.y) this.f19319b;
        D d7 = null;
        int i11 = 0;
        loop0: while (true) {
            int i12 = 0;
            do {
                int i13 = i12 % 10;
                int i14 = i13 + 10;
                if (i13 == 0 && i12 != 0) {
                    byte[] bArr = yVar.f2399a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i15 = i12 == 0 ? 10 : 1;
                try {
                    oVar.b(i14 - i15, i15, yVar.f2399a);
                    yVar.M(i13);
                    yVar.L(i14);
                    if (yVar.a() < 3) {
                        throw new IndexOutOfBoundsException("position=" + yVar.f2400b + ", limit=" + yVar.f2401c);
                    }
                    int C9 = yVar.C();
                    int i16 = yVar.f2400b - 3;
                    yVar.f2400b = i16;
                    if (C9 != 4801587) {
                        if (AbstractC4011b.k(yVar.i()) != -1) {
                            break loop0;
                        }
                        if (i12 == 0) {
                            yVar.c(20);
                        }
                        i12++;
                    } else {
                        yVar.N(6);
                        int y6 = yVar.y();
                        int i17 = y6 + 10;
                        if (d7 == null) {
                            byte[] bArr2 = new byte[i17];
                            System.arraycopy(yVar.f2399a, i16, bArr2, 0, 10);
                            oVar.b(10, y6, bArr2);
                            d7 = new C5299i(interfaceC5297g).h(i17, bArr2);
                        } else {
                            oVar.w(y6);
                        }
                        i11 += i17;
                    }
                } catch (EOFException unused) {
                }
            } while (i12 <= i10);
        }
        oVar.p();
        oVar.w(i11);
        return d7;
    }

    @Override // Rh.s
    public void s(int i10) {
        switch (this.f19318a) {
            case 15:
                r rVar = (r) this.f19319b;
                SparseArray sparseArray = rVar.m;
                SparseArray sparseArray2 = rVar.f47473o;
                HashMap hashMap = rVar.f47470j;
                SparseArray sparseArray3 = rVar.f47472l;
                h hVar = (h) sparseArray3.get(i10);
                if (hVar != null) {
                    if (hVar.getView() != null) {
                        View view = hVar.getView();
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                    }
                    sparseArray3.remove(i10);
                    try {
                        hVar.dispose();
                    } catch (RuntimeException e10) {
                        Log.e("PlatformViewsController", "Disposing platform view threw an exception", e10);
                    }
                    if (!rVar.G(i10)) {
                        l lVar = (l) sparseArray2.get(i10);
                        if (lVar == null) {
                            Nh.b bVar = (Nh.b) sparseArray.get(i10);
                            if (bVar != null) {
                                bVar.removeAllViews();
                                bVar.b();
                                ViewGroup viewGroup2 = (ViewGroup) bVar.getParent();
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(bVar);
                                }
                                sparseArray.remove(i10);
                                break;
                            }
                        } else {
                            lVar.removeAllViews();
                            lVar.a();
                            lVar.c();
                            ViewGroup viewGroup3 = (ViewGroup) lVar.getParent();
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(lVar);
                            }
                            sparseArray2.remove(i10);
                            break;
                        }
                    } else {
                        B b7 = (B) hashMap.get(Integer.valueOf(i10));
                        View g8 = b7.g();
                        if (g8 != null) {
                            rVar.f47471k.remove(g8.getContext());
                        }
                        b7.d();
                        hashMap.remove(Integer.valueOf(i10));
                        break;
                    }
                } else {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i10);
                    break;
                }
                break;
            default:
                io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f19319b;
                SparseArray sparseArray4 = qVar.f47455j;
                SparseArray sparseArray5 = qVar.f47454i;
                h hVar2 = (h) sparseArray5.get(i10);
                if (hVar2 != null) {
                    if (hVar2.getView() != null) {
                        View view2 = hVar2.getView();
                        ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(view2);
                        }
                    }
                    sparseArray5.remove(i10);
                    try {
                        hVar2.dispose();
                    } catch (RuntimeException e11) {
                        Log.e("PlatformViewsController2", "Disposing platform view threw an exception", e11);
                    }
                    Nh.b bVar2 = (Nh.b) sparseArray4.get(i10);
                    if (bVar2 != null) {
                        bVar2.removeAllViews();
                        bVar2.b();
                        ViewGroup viewGroup5 = (ViewGroup) bVar2.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(bVar2);
                        }
                        sparseArray4.remove(i10);
                        break;
                    }
                } else {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i10);
                    break;
                }
                break;
        }
    }

    @Override // Rh.s
    public void t(Rh.n nVar) {
        r rVar = (r) this.f19319b;
        r.e(19);
        r.a(rVar, nVar);
        if (rVar.f47465e.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
        rVar.b(nVar, false);
        r.e(19);
        if (rVar.f47465e.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void u() {
        androidx.fragment.app.N activity;
        g gVar = (g) this.f19319b;
        InterfaceC0448d interfaceC0448d = gVar.f47426c;
        if (interfaceC0448d != null) {
            ComponentCallbacks2C0456l componentCallbacks2C0456l = (ComponentCallbacks2C0456l) interfaceC0448d;
            C0452h c0452h = componentCallbacks2C0456l.f6584G;
            if (componentCallbacks2C0456l.getArguments().getBoolean("should_automatically_handle_on_back_pressed", false) && (activity = componentCallbacks2C0456l.getActivity()) != null) {
                boolean isEnabled = c0452h.isEnabled();
                if (isEnabled) {
                    c0452h.setEnabled(false);
                }
                activity.getOnBackPressedDispatcher().b().a();
                if (isEnabled) {
                    c0452h.setEnabled(true);
                    return;
                }
                return;
            }
        }
        Activity activity2 = gVar.f47424a;
        if (activity2 instanceof InterfaceC3078D) {
            ((InterfaceC3078D) activity2).getOnBackPressedDispatcher().b().a();
        } else {
            activity2.finish();
        }
    }

    public void v(ArrayList arrayList) {
        g gVar = (g) this.f19319b;
        int i10 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            int ordinal = ((m) arrayList.get(i11)).ordinal();
            if (ordinal == 0) {
                i10 &= -5;
            } else if (ordinal == 1) {
                i10 &= -515;
            }
        }
        gVar.f47428e = i10;
        gVar.b();
    }

    public void w(int i10) {
        View decorView = ((g) this.f19319b).f47424a.getWindow().getDecorView();
        switch (AbstractC3328c.d(i10)) {
            case 0:
                decorView.performHapticFeedback(0);
                break;
            case 1:
                decorView.performHapticFeedback(1);
                break;
            case 2:
                decorView.performHapticFeedback(3);
                break;
            case 3:
                decorView.performHapticFeedback(6);
                break;
            case 4:
                decorView.performHapticFeedback(4);
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(16);
                    break;
                }
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(3);
                    break;
                }
                break;
            case 7:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(17);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.flutter.plugin.platform.p] */
    @Override // Rh.s
    public void z(Rh.r rVar, final Rh.p pVar) {
        r rVar2 = (r) this.f19319b;
        int j10 = rVar2.j(rVar.f14538b);
        int j11 = rVar2.j(rVar.f14539c);
        int i10 = rVar.f14537a;
        if (rVar2.G(i10)) {
            final float g8 = rVar2.g();
            final B b7 = (B) rVar2.f47470j.get(Integer.valueOf(i10));
            io.flutter.plugin.editing.k kVar = rVar2.f47467g;
            if (kVar != null) {
                if (kVar.f47394e.f30155a == 3) {
                    kVar.f47403p = true;
                }
                b7.h();
            }
            b7.j(j10, j11, new Runnable() { // from class: io.flutter.plugin.platform.p
                @Override // java.lang.Runnable
                public final void run() {
                    r rVar3 = (r) Zg.a.this.f19319b;
                    io.flutter.plugin.editing.k kVar2 = rVar3.f47467g;
                    B b8 = b7;
                    if (kVar2 != null) {
                        if (kVar2.f47394e.f30155a == 3) {
                            kVar2.f47403p = false;
                        }
                        SingleViewPresentation singleViewPresentation = b8.f47405a;
                        if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                            b8.f47405a.getView().onInputConnectionUnlocked();
                        }
                    }
                    double g9 = rVar3.f47463c == null ? g8 : rVar3.g();
                    int round = (int) Math.round(b8.f() / g9);
                    int round2 = (int) Math.round(b8.e() / g9);
                    io.flutter.plugin.common.a aVar = pVar.f14535b;
                    HashMap hashMap = new HashMap();
                    hashMap.put(Param.WIDTH, Double.valueOf(round));
                    hashMap.put(Param.HEIGHT, Double.valueOf(round2));
                    aVar.success(hashMap);
                }
            });
            return;
        }
        h hVar = (h) rVar2.f47472l.get(i10);
        l lVar = (l) rVar2.f47473o.get(i10);
        if (hVar == null || lVar == null) {
            Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i10);
            return;
        }
        if (j10 > lVar.getRenderTargetWidth() || j11 > lVar.getRenderTargetHeight()) {
            lVar.b(j10, j11);
        }
        ViewGroup.LayoutParams layoutParams = lVar.getLayoutParams();
        layoutParams.width = j10;
        layoutParams.height = j11;
        lVar.setLayoutParams(layoutParams);
        View view = hVar.getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.width = j10;
            layoutParams2.height = j11;
            view.setLayoutParams(layoutParams2);
        }
        pVar.c(new Hi.g((int) Math.round(lVar.getRenderTargetWidth() / rVar2.g()), (int) Math.round(lVar.getRenderTargetHeight() / rVar2.g()), 3));
    }

    public a(int i10) {
        this.f19318a = i10;
        switch (i10) {
            case 2:
                this.f19319b = new C1513a();
                break;
            case 9:
                this.f19319b = new io.sentry.util.g(2);
                break;
            case 12:
                this.f19319b = new CopyOnWriteArrayList();
                break;
            case 21:
                this.f19319b = new N(C3846c0.f49006a);
                break;
            case 23:
                this.f19319b = new LazyEvaluator(new io.sentry.android.core.performance.d(1));
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                this.f19319b = new io.sentry.transport.n();
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                this.f19319b = new C2.y(10);
                break;
            default:
                this.f19319b = new AtomicInteger(0);
                break;
        }
    }

    public a(boolean z5) {
        this.f19318a = 10;
        this.f19319b = new AtomicBoolean(z5);
    }
}

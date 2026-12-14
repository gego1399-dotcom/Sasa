package Ol;

import E1.AbstractC0266f;
import E6.v;
import Gl.C0415l;
import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.K;
import Qk.Q;
import Qk.U;
import Qk.V;
import Qk.c0;
import Qk.e0;
import V3.H;
import W3.B;
import W3.u;
import W3.w;
import W9.o;
import W9.p;
import ak.InterfaceC1167K;
import ak.InterfaceC1168L;
import ak.InterfaceC1173Q;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import ak.InterfaceC1201t;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.datastore.preferences.protobuf.C1273g;
import bk.InterfaceC1536h;
import ci.C1619d0;
import ci.C1646r0;
import ci.K0;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.model.CountryPickerType;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.internal.measurement.N6;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2843n;
import d1.I;
import d1.J;
import dk.L;
import e0.AbstractC3101e;
import ea.AbstractC3190a;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h1.AbstractC3533l;
import io.flutter.plugin.common.MethodCall;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.LockSupport;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jk.AbstractC3971M;
import jk.AbstractC3976e;
import jk.AbstractC3980i;
import jk.C3965G;
import jk.C3966H;
import jk.C3967I;
import jk.C3979h;
import jk.C3981j;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md.AbstractC4242s;
import md.D;
import o1.EnumC4473j;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import qd.AbstractC4660e;
import t0.C4822c;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4824e;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;
import y.C5252J;
import y.C5253K;
import y.S;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class l {
    public static final void A(Ia.a aVar) {
        int i10;
        int[] iArr = aVar.f7726a;
        if (1 >= iArr.length) {
            return;
        }
        int length = iArr.length;
        if (1 < length) {
            int i11 = 1;
            i10 = 1;
            while (true) {
                int i12 = i11 + 1;
                i10 *= aVar.f7726a[i11];
                if (i12 >= length) {
                    break;
                } else {
                    i11 = i12;
                }
            }
        } else {
            i10 = 1;
        }
        int[] iArr2 = {aVar.f7726a[0], i10};
        aVar.f7726a = iArr2;
        int q5 = v.q(iArr2);
        float[] fArr = new float[q5];
        System.arraycopy(aVar.f7728c, 0, fArr, 0, Math.min(aVar.f7727b, q5));
        aVar.f7728c = fArr;
        aVar.f7727b = q5;
    }

    public static C1619d0 B(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        return new C1619d0(((Double) obj).doubleValue());
    }

    public static K0 C(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new K0((C1646r0) obj, ((Double) obj2).doubleValue());
    }

    public static final Xj.h D(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        Xj.h i10 = abstractC0744z.x().i();
        Intrinsics.c(i10, "constructor.builtIns");
        return i10;
    }

    public static String E(KeyEvent.Callback callback) {
        if (callback == null) {
            return null;
        }
        String canonicalName = callback.getClass().getCanonicalName();
        return canonicalName != null ? canonicalName : callback.getClass().getSimpleName();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    public static final String F(InterfaceC1201t callableMemberDescriptor) {
        C5435f c5435f;
        Intrinsics.d(callableMemberDescriptor, "callableMemberDescriptor");
        InterfaceC1184c G5 = Xj.h.y(callableMemberDescriptor) ? G(callableMemberDescriptor) : null;
        if (G5 != null) {
            InterfaceC1184c k10 = Gk.e.k(G5);
            if (k10 instanceof InterfaceC1168L) {
                Xj.h.y(k10);
                InterfaceC1184c b7 = Gk.e.b(Gk.e.k(k10), C3981j.f50242c);
                if (b7 != null && (c5435f = (C5435f) AbstractC3980i.f50238a.get(Gk.e.g(b7))) != null) {
                    return c5435f.b();
                }
            } else if (k10 instanceof L) {
                int i10 = AbstractC3976e.f50234l;
                LinkedHashMap linkedHashMap = AbstractC3971M.f50213i;
                String e10 = AbstractC4660e.e((L) k10);
                C5435f c5435f2 = e10 == null ? null : (C5435f) linkedHashMap.get(e10);
                if (c5435f2 != null) {
                    return c5435f2.b();
                }
            }
        }
        return null;
    }

    public static final InterfaceC1184c G(InterfaceC1184c interfaceC1184c) {
        Intrinsics.d(interfaceC1184c, "<this>");
        if (!AbstractC3971M.f50214j.contains(interfaceC1184c.getName()) && !AbstractC3980i.f50241d.contains(Gk.e.k(interfaceC1184c).getName())) {
            return null;
        }
        if (interfaceC1184c instanceof InterfaceC1168L ? true : interfaceC1184c instanceof InterfaceC1167K) {
            return Gk.e.b(interfaceC1184c, C3965G.f50194c);
        }
        if (interfaceC1184c instanceof L) {
            return Gk.e.b(interfaceC1184c, C3966H.f50195c);
        }
        return null;
    }

    public static final InterfaceC1184c H(InterfaceC1184c interfaceC1184c) {
        Intrinsics.d(interfaceC1184c, "<this>");
        InterfaceC1184c G5 = G(interfaceC1184c);
        if (G5 != null) {
            return G5;
        }
        int i10 = C3979h.f50237l;
        C5435f name = interfaceC1184c.getName();
        Intrinsics.c(name, "name");
        if (C3979h.b(name)) {
            return Gk.e.b(interfaceC1184c, C3967I.f50196c);
        }
        return null;
    }

    public static final AbstractC0744z I(InterfaceC1173Q interfaceC1173Q) {
        Object obj;
        List upperBounds = interfaceC1173Q.getUpperBounds();
        Intrinsics.c(upperBounds, "upperBounds");
        upperBounds.isEmpty();
        List upperBounds2 = interfaceC1173Q.getUpperBounds();
        Intrinsics.c(upperBounds2, "upperBounds");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1188g j10 = ((AbstractC0744z) next).x().j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            if (interfaceC1186e != null && interfaceC1186e.P1() != 2 && interfaceC1186e.P1() != 5) {
                obj = next;
                break;
            }
        }
        AbstractC0744z abstractC0744z = (AbstractC0744z) obj;
        if (abstractC0744z != null) {
            return abstractC0744z;
        }
        List upperBounds3 = interfaceC1173Q.getUpperBounds();
        Intrinsics.c(upperBounds3, "upperBounds");
        Object J10 = CollectionsKt.J(upperBounds3);
        Intrinsics.c(J10, "upperBounds.first()");
        return (AbstractC0744z) J10;
    }

    public static final EnumC4473j J(J j10, int i10) {
        I i11 = j10.f41635a;
        C2843n c2843n = j10.f41636b;
        if (i11.f41625a.f41673b.length() != 0) {
            int d7 = c2843n.d(i10);
            if ((i10 != 0 && d7 == c2843n.d(i10 - 1)) || (i10 != i11.f41625a.f41673b.length() && d7 == c2843n.d(i10 + 1))) {
                return j10.a(i10);
            }
        }
        return j10.g(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x014b, code lost:
    
        if (r6 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0152, code lost:
    
        return !Xj.h.y(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean K(ak.InterfaceC1186e r12, ak.InterfaceC1184c r13) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.l.K(ak.e, ak.c):boolean");
    }

    public static final boolean L(InterfaceC1173Q typeParameter, Q q5, Set set) {
        Intrinsics.d(typeParameter, "typeParameter");
        List upperBounds = typeParameter.getUpperBounds();
        Intrinsics.c(upperBounds, "typeParameter.upperBounds");
        List<AbstractC0744z> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC0744z upperBound : list) {
            Intrinsics.c(upperBound, "upperBound");
            if (r(upperBound, typeParameter.m().x(), set) && (q5 == null || Intrinsics.areEqual(upperBound.x(), q5))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean M(InterfaceC1173Q interfaceC1173Q, Q q5, int i10) {
        if ((i10 & 2) != 0) {
            q5 = null;
        }
        return L(interfaceC1173Q, q5, null);
    }

    public static int N(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static final int O(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    public static final boolean P(View view) {
        Intrinsics.d(view, "<this>");
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getRootView().getHeight();
        return height - rect.bottom > (height * 15) / 100;
    }

    public static final boolean Q(Context context) {
        Intrinsics.d(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager != null ? activityManager.getProcessesInErrorState() : null;
            int myPid = Process.myPid();
            if (processesInErrorState != null) {
                List<ActivityManager.ProcessErrorStateInfo> list = processesInErrorState;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : list) {
                        if (processErrorStateInfo.pid == myPid && processErrorStateInfo.condition == 2) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Z9.h R(Long l10, Font font) {
        FontFamily fontFamily;
        FontWeight fontWeight;
        FontStyle fontStyle;
        Integer letterSpacing;
        Integer lineHeight;
        int fontSize = font != null ? font.getFontSize() : 12;
        if (font == null || (fontFamily = font.getFontFamily()) == null) {
            fontFamily = AbstractC3190a.f44009a;
        }
        FontFamily fontFamily2 = fontFamily;
        if (font == null || (fontWeight = font.getFontWeight()) == null) {
            fontWeight = FontWeight.Normal;
        }
        FontWeight fontWeight2 = fontWeight;
        if (font == null || (fontStyle = font.getFontStyle()) == null) {
            fontStyle = FontStyle.Normal;
        }
        return new Z9.h(fontSize, fontFamily2, fontStyle, fontWeight2, l10 != null ? l10.longValue() : DefaultColors.DISABLED, (o) null, Integer.valueOf((font == null || (lineHeight = font.getLineHeight()) == null) ? 24 : lineHeight.intValue()), Integer.valueOf((font == null || (letterSpacing = font.getLetterSpacing()) == null) ? 0 : letterSpacing.intValue()), 224);
    }

    public static final e0 S(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        e0 h6 = c0.h(abstractC0744z, true);
        Intrinsics.c(h6, "makeNullable(this)");
        return h6;
    }

    public static final Ia.a T(Ia.a aVar, int i10) {
        float[] fArr;
        int[] iArr = aVar.f7726a;
        int i11 = 0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = (i13 - i10) + 1;
        Ia.a aVar2 = new Ia.a(new int[]{i12, i15, i14});
        float[] fArr2 = aVar.f7728c;
        float[] fArr3 = aVar2.f7728c;
        if (i12 > 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                if (i14 > 0) {
                    int i18 = i11;
                    while (true) {
                        int i19 = i18 + 1;
                        if (i15 > 0) {
                            int i20 = i11;
                            while (true) {
                                int i21 = i20 + 1;
                                int i22 = i20 * i14;
                                int i23 = (i16 * i15 * i14) + i22 + i18;
                                int i24 = (i16 * i13 * i14) + i22 + i18;
                                fArr3[i23] = Float.MIN_VALUE;
                                if (i10 > 0) {
                                    int i25 = i11;
                                    while (true) {
                                        int i26 = i25 + 1;
                                        fArr = fArr2;
                                        fArr3[i23] = Math.max(fArr3[i23], fArr[(i25 * i14) + i24]);
                                        if (i26 >= i10) {
                                            break;
                                        }
                                        fArr2 = fArr;
                                        i25 = i26;
                                    }
                                } else {
                                    fArr = fArr2;
                                }
                                if (i21 >= i15) {
                                    break;
                                }
                                i11 = 0;
                                fArr2 = fArr;
                                i20 = i21;
                            }
                        } else {
                            fArr = fArr2;
                        }
                        if (i19 >= i14) {
                            break;
                        }
                        i11 = 0;
                        fArr2 = fArr;
                        i18 = i19;
                    }
                } else {
                    fArr = fArr2;
                }
                if (i17 >= i12) {
                    break;
                }
                i11 = 0;
                fArr2 = fArr;
                i16 = i17;
            }
        }
        return aVar2;
    }

    public static void U(AbstractC4242s abstractC4242s, long j10) {
        LockSupport.parkNanos(abstractC4242s, Math.min(j10, 2147483647999999999L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0192, code lost:
    
        if (Hl.b.f6708f.c(r0) == false) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List V(Gl.t r35, Gl.r r36) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.l.V(Gl.t, Gl.r):java.util.List");
    }

    public static long W(int i10, String str) {
        int u = u(str, 0, i10, false);
        Matcher matcher = C0415l.m.matcher(str);
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        while (u < i10) {
            int u6 = u(str, u + 1, i10, true);
            matcher.region(u, u6);
            if (i12 == -1 && matcher.usePattern(C0415l.m).matches()) {
                String group = matcher.group(1);
                Intrinsics.c(group, "matcher.group(1)");
                i12 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                Intrinsics.c(group2, "matcher.group(2)");
                i15 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                Intrinsics.c(group3, "matcher.group(3)");
                i16 = Integer.parseInt(group3);
            } else if (i13 == -1 && matcher.usePattern(C0415l.f5947l).matches()) {
                String group4 = matcher.group(1);
                Intrinsics.c(group4, "matcher.group(1)");
                i13 = Integer.parseInt(group4);
            } else {
                if (i14 == -1) {
                    Pattern pattern = C0415l.f5946k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        Intrinsics.c(group5, "matcher.group(1)");
                        Locale US = Locale.US;
                        Intrinsics.c(US, "US");
                        String lowerCase = group5.toLowerCase(US);
                        Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        String pattern2 = pattern.pattern();
                        Intrinsics.c(pattern2, "MONTH_PATTERN.pattern()");
                        i14 = StringsKt.E1(pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i11 == -1 && matcher.usePattern(C0415l.f5945j).matches()) {
                    String group6 = matcher.group(1);
                    Intrinsics.c(group6, "matcher.group(1)");
                    i11 = Integer.parseInt(group6);
                }
            }
            u = u(str, u6 + 1, i10, false);
        }
        if (70 <= i11 && i11 < 100) {
            i11 += 1900;
        }
        if (i11 >= 0 && i11 < 70) {
            i11 += 2000;
        }
        if (i11 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i14 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i13 || i13 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i12 < 0 || i12 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i15 < 0 || i15 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i16 < 0 || i16 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Hl.b.f6707e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i11);
        gregorianCalendar.set(2, i14 - 1);
        gregorianCalendar.set(5, i13);
        gregorianCalendar.set(11, i12);
        gregorianCalendar.set(12, i15);
        gregorianCalendar.set(13, i16);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final void X(Ia.a aVar) {
        float[] fArr = aVar.f7728c;
        int length = fArr.length - 1;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (fArr[i10] < BitmapDescriptorFactory.HUE_RED) {
                fArr[i10] = 0.0f;
            }
            if (i11 > length) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public static final boolean Y(C5252J c5252j, Object obj, Object obj2) {
        Object g8 = c5252j.g(obj);
        if (g8 == null) {
            return false;
        }
        if (!(g8 instanceof C5253K)) {
            if (!Intrinsics.areEqual(g8, obj2)) {
                return false;
            }
            c5252j.k(obj);
            return true;
        }
        C5253K c5253k = (C5253K) g8;
        boolean l10 = c5253k.l(obj2);
        if (l10 && c5253k.g()) {
            c5252j.k(obj);
        }
        return l10;
    }

    public static final void Z(C5252J c5252j, Object obj) {
        boolean z5;
        long[] jArr = c5252j.f57870a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj2 = c5252j.f57871b[i13];
                        Object obj3 = c5252j.f57872c[i13];
                        if (obj3 instanceof C5253K) {
                            C5253K c5253k = (C5253K) obj3;
                            c5253k.l(obj);
                            z5 = c5253k.g();
                        } else {
                            z5 = obj3 == obj;
                        }
                        if (z5) {
                            c5252j.l(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static final void a(Country country, List filteredCountries, Function1 onQueryChanged, Function1 onCountrySelected, Function0 onDismiss, CountryPickerType type, W9.d state, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        Intrinsics.d(filteredCountries, "filteredCountries");
        Intrinsics.d(onQueryChanged, "onQueryChanged");
        Intrinsics.d(onCountrySelected, "onCountrySelected");
        Intrinsics.d(onDismiss, "onDismiss");
        Intrinsics.d(type, "type");
        Intrinsics.d(state, "state");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-724284201);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.d(country == null ? -1 : country.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(filteredCountries) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.h(onQueryChanged) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(onCountrySelected) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(onDismiss) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.d(type.ordinal()) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? c3507s2.f(state) : c3507s2.h(state) ? 1048576 : 524288;
        }
        int i12 = i11;
        if (c3507s2.N(i12 & 1, (599187 & i12) != 599186)) {
            Object K5 = c3507s2.K();
            if (K5 == C3498n.f45850a) {
                K5 = new Mi.c(25);
                c3507s2.g0(K5);
            }
            int i13 = i12 >> 3;
            c3507s = c3507s2;
            im.c.b(country, filteredCountries, onQueryChanged, onDismiss, (Function1) K5, state, p0.h.d(795618518, new J9.m(country, type, onCountrySelected, state, 3), c3507s2), c3507s, (i12 & 14) | 1597440 | (i12 & 112) | (i12 & 896) | (i13 & 7168) | (FontFamily.$stable << 15) | (i13 & 458752));
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new T9.c(country, filteredCountries, onQueryChanged, onCountrySelected, onDismiss, type, state, i10, 0);
        }
    }

    public static final AbstractC0744z a0(AbstractC0744z abstractC0744z, InterfaceC1536h interfaceC1536h) {
        return (abstractC0744z.getAnnotations().isEmpty() && interfaceC1536h.isEmpty()) ? abstractC0744z : abstractC0744z.A().E(AbstractC0722c.r(abstractC0744z.w(), interfaceC1536h));
    }

    public static final void b(p pVar, boolean z5, Function0 onDismiss, Function0 onClick, DesignTokens designTokens, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        Intrinsics.d(onDismiss, "onDismiss");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1076745141);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(pVar) : c3507s2.h(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.h(onDismiss) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(onClick) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.f(interfaceC4837r) ? 131072 : 65536;
        }
        if (c3507s2.N(i11 & 1, (74899 & i11) != 74898)) {
            Utils utils = Utils.INSTANCE;
            int i12 = i11 >> 3;
            c3507s = c3507s2;
            AbstractC3101e.a(z5, onDismiss, null, 0L, null, null, null, utils.m15toComposeColorvNxB06k(utils.formBackgroundColor(designTokens)), BitmapDescriptorFactory.HUE_RED, 5, AbstractC5192a.a(1, utils.m15toComposeColorvNxB06k(utils.formBorderColor(designTokens))), p0.h.d(343646598, new J9.o(pVar, onClick, interfaceC4837r, 1), c3507s2), c3507s, (i12 & 14) | 805306368 | (i12 & 112));
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.j(pVar, z5, onDismiss, onClick, designTokens, interfaceC4837r, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [Qk.e0] */
    public static final e0 b0(AbstractC0744z abstractC0744z) {
        int collectionSizeOrDefault;
        F f6;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        Intrinsics.d(abstractC0744z, "<this>");
        e0 A9 = abstractC0744z.A();
        if (A9 instanceof AbstractC0738t) {
            AbstractC0738t abstractC0738t = (AbstractC0738t) A9;
            F f10 = abstractC0738t.f13054b;
            if (!f10.x().getParameters().isEmpty() && f10.x().j() != null) {
                List parameters = f10.x().getParameters();
                Intrinsics.c(parameters, "constructor.parameters");
                List list = parameters;
                collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault3);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new K((InterfaceC1173Q) it.next()));
                }
                f10 = AbstractC0722c.q(f10, arrayList, null, 2);
            }
            F f11 = abstractC0738t.f13055c;
            if (!f11.x().getParameters().isEmpty() && f11.x().j() != null) {
                List parameters2 = f11.x().getParameters();
                Intrinsics.c(parameters2, "constructor.parameters");
                List list2 = parameters2;
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new K((InterfaceC1173Q) it2.next()));
                }
                f11 = AbstractC0722c.q(f11, arrayList2, null, 2);
            }
            f6 = C.a(f10, f11);
        } else {
            if (!(A9 instanceof F)) {
                throw new NoWhenBranchMatchedException();
            }
            F f12 = (F) A9;
            boolean isEmpty = f12.x().getParameters().isEmpty();
            f6 = f12;
            if (!isEmpty) {
                InterfaceC1188g j10 = f12.x().j();
                f6 = f12;
                if (j10 != null) {
                    List parameters3 = f12.x().getParameters();
                    Intrinsics.c(parameters3, "constructor.parameters");
                    List list3 = parameters3;
                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                    ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new K((InterfaceC1173Q) it3.next()));
                    }
                    f6 = AbstractC0722c.q(f12, arrayList3, null, 2);
                }
            }
        }
        return AbstractC0722c.h(f6, A9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:426:0x0382, code lost:
    
        if (r14.f16592k != r0.f16579f) goto L200;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x043f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0332  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v2, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r42v0, types: [V3.L, V3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(V3.L r42, V3.H r43, t0.InterfaceC4837r r44, t0.InterfaceC4824e r45, kotlin.jvm.functions.Function1 r46, kotlin.jvm.functions.Function1 r47, kotlin.jvm.functions.Function1 r48, kotlin.jvm.functions.Function1 r49, h0.InterfaceC3500o r50, int r51) {
        /*
            Method dump skipped, instructions count: 2586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.l.c(V3.L, V3.H, t0.r, t0.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, h0.o, int):void");
    }

    public static String c0(int i10) {
        return i10 != -1 ? i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED" : "RESULT_OK";
    }

    public static final void d(V3.L l10, Object obj, InterfaceC4837r interfaceC4837r, InterfaceC4824e interfaceC4824e, Map map, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4824e interfaceC4824e2;
        Function1 function16;
        Function1 function17;
        InterfaceC4837r interfaceC4837r2;
        int i11;
        Function1 function18;
        Map map2;
        Function1 function19;
        Function1 function110;
        C3507s c3507s;
        Function1 function111;
        Function1 function112;
        Map map3;
        Function1 function113;
        InterfaceC4824e interfaceC4824e3;
        InterfaceC4837r interfaceC4837r3;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1476019057);
        int i12 = i10 | (c3507s2.h(l10) ? 4 : 2);
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.h(obj) ? 32 : 16;
        }
        int i13 = i12 | 316370304;
        int i14 = 6 | (c3507s2.h(function15) ? ' ' : (char) 16);
        if ((306783379 & i13) == 306783378 && (i14 & 19) == 18 && c3507s2.z()) {
            c3507s2.Q();
            interfaceC4837r3 = interfaceC4837r;
            interfaceC4824e3 = interfaceC4824e;
            map3 = map;
            function113 = function1;
            function111 = function12;
            function110 = function14;
            c3507s = c3507s2;
            function112 = function13;
        } else {
            c3507s2.S();
            if ((i10 & 1) == 0 || c3507s2.x()) {
                interfaceC4824e2 = C4822c.f54971a;
                function16 = u.f17516c;
                function17 = W3.v.f17517c;
                interfaceC4837r2 = C4834o.f54997a;
                i11 = i13 & (-2113929217);
                function18 = function16;
                map2 = t.f50853a;
                function19 = function17;
            } else {
                c3507s2.Q();
                interfaceC4837r2 = interfaceC4837r;
                interfaceC4824e2 = interfaceC4824e;
                map2 = map;
                function16 = function1;
                function17 = function12;
                function19 = function14;
                i11 = i13 & (-2113929217);
                function18 = function13;
            }
            c3507s2.q();
            boolean f6 = ((i14 & 112) == 32) | c3507s2.f(null) | c3507s2.f(obj);
            Object K5 = c3507s2.K();
            if (f6 || K5 == C3498n.f45850a) {
                V3.I i15 = new V3.I(l10.f16730v, obj, map2);
                function15.invoke(i15);
                K5 = i15.a();
                c3507s2.g0(K5);
            }
            Function1 function114 = function16;
            Function1 function115 = function18;
            Function1 function116 = function19;
            InterfaceC4837r interfaceC4837r4 = interfaceC4837r2;
            Function1 function117 = function17;
            c(l10, (H) K5, interfaceC4837r4, interfaceC4824e2, function114, function117, function115, function116, c3507s2, (i11 & 8078) | 100884480);
            function110 = function116;
            c3507s = c3507s2;
            function111 = function117;
            function112 = function115;
            map3 = map2;
            function113 = function114;
            interfaceC4824e3 = interfaceC4824e2;
            interfaceC4837r3 = interfaceC4837r4;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new w(l10, obj, interfaceC4837r3, interfaceC4824e3, map3, function113, function111, function112, function110, function15, i10);
        }
    }

    public static final String d0(InterfaceC3500o interfaceC3500o, int i10) {
        return ((Resources) ((C3507s) interfaceC3500o).j(AndroidCompositionLocals_androidKt.f21100c)).getString(i10);
    }

    public static final void e(V3.L l10, String str, InterfaceC4837r interfaceC4837r, InterfaceC4824e interfaceC4824e, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, InterfaceC3500o interfaceC3500o, int i10) {
        Function1 function16;
        int i11;
        InterfaceC4824e interfaceC4824e2;
        char c2;
        InterfaceC4837r interfaceC4837r2;
        Function1 function17;
        Function1 function18;
        Function1 function19;
        C3507s c3507s;
        Function1 function110;
        Function1 function111;
        Function1 function112;
        Function1 function113;
        InterfaceC4824e interfaceC4824e3;
        InterfaceC4837r interfaceC4837r3;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1840250294);
        int i12 = i10 | (c3507s2.h(l10) ? 4 : 2) | (c3507s2.f(str) ? 32 : 16) | 844852608;
        char c4 = c3507s2.h(function15) ? (char) 4 : (char) 2;
        if ((306783379 & i12) == 306783378 && (c4 & 3) == 2 && c3507s2.z()) {
            c3507s2.Q();
            interfaceC4837r3 = interfaceC4837r;
            interfaceC4824e3 = interfaceC4824e;
            function113 = function1;
            function112 = function12;
            function111 = function13;
            c3507s = c3507s2;
            function110 = function14;
        } else {
            c3507s2.S();
            if ((i10 & 1) == 0 || c3507s2.x()) {
                C4829j c4829j = C4822c.f54971a;
                B b7 = B.f17463c;
                function16 = W3.C.f17464c;
                i11 = i12 & (-264241153);
                interfaceC4824e2 = c4829j;
                c2 = c4;
                interfaceC4837r2 = C4834o.f54997a;
                function17 = b7;
                function18 = function17;
                function19 = function16;
            } else {
                c3507s2.Q();
                interfaceC4837r2 = interfaceC4837r;
                function16 = function12;
                function18 = function13;
                function19 = function14;
                i11 = i12 & (-264241153);
                c2 = c4;
                interfaceC4824e2 = interfaceC4824e;
                function17 = function1;
            }
            c3507s2.q();
            boolean z5 = ((i11 & 112) == 32) | ((c2 & 14) == 4);
            Object K5 = c3507s2.K();
            if (z5 || K5 == C3498n.f45850a) {
                V3.I i13 = new V3.I(l10.f16730v, str);
                function15.invoke(i13);
                K5 = i13.a();
                c3507s2.g0(K5);
            }
            InterfaceC4824e interfaceC4824e4 = interfaceC4824e2;
            Function1 function114 = function16;
            c(l10, (H) K5, interfaceC4837r2, interfaceC4824e4, function17, function114, function18, function19, c3507s2, (i11 & 8078) | 100884480);
            c3507s = c3507s2;
            function110 = function19;
            function111 = function18;
            function112 = function114;
            function113 = function17;
            interfaceC4824e3 = interfaceC4824e4;
            interfaceC4837r3 = interfaceC4837r2;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new W3.t(l10, str, interfaceC4837r3, interfaceC4824e3, function113, function112, function111, function110, function15, i10);
        }
    }

    public static final String e0(String str) {
        Intrinsics.d(str, "<this>");
        String upperCase = new Regex("(.) (.)").d(new Regex("(.)(\\p{Upper})").d(str, "$1_$2"), "$1_$2").toUpperCase(Locale.ROOT);
        Intrinsics.c(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }

    public static final boolean f(InterfaceC3475b0 interfaceC3475b0) {
        return ((Boolean) interfaceC3475b0.getValue()).booleanValue();
    }

    public static final Ia.a f0(Ia.a aVar) {
        int[] iArr = aVar.f7726a;
        int i10 = iArr[0];
        int i11 = iArr[1];
        Ia.a aVar2 = new Ia.a(new int[]{i11, i10});
        float[] fArr = aVar.f7728c;
        float[] fArr2 = aVar2.f7728c;
        if (i10 > 0) {
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i11 > 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        fArr2[(i14 * i10) + i12] = fArr[(i12 * i11) + i14];
                        if (i15 >= i11) {
                            break;
                        }
                        i14 = i15;
                    }
                }
                if (i13 >= i10) {
                    break;
                }
                i12 = i13;
            }
        }
        return aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0186, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r15.K(), java.lang.Integer.valueOf(r8)) == false) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final java.lang.String r32, final java.lang.String r33, final boolean r34, final boolean r35, final kotlin.jvm.functions.Function0 r36, final int r37, final p8.c r38, final java.lang.String r39, h0.InterfaceC3500o r40, final int r41) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.l.g(java.lang.String, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function0, int, p8.c, java.lang.String, h0.o, int):void");
    }

    public static final Ia.a g0(Ia.a aVar) {
        int[] iArr = aVar.f7726a;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        Ia.a aVar2 = new Ia.a(new int[]{i12, i11, i10});
        float[] fArr = aVar.f7728c;
        float[] fArr2 = aVar2.f7728c;
        if (i10 > 0) {
            int i13 = 0;
            while (true) {
                int i14 = i13 + 1;
                if (i11 > 0) {
                    int i15 = 0;
                    while (true) {
                        int i16 = i15 + 1;
                        if (i12 > 0) {
                            int i17 = 0;
                            while (true) {
                                int i18 = i17 + 1;
                                fArr2[j0.f.c(i15, i10, i17 * i10 * i11, i13)] = fArr[j0.f.c(i15, i12, i13 * i11 * i12, i17)];
                                if (i18 >= i12) {
                                    break;
                                }
                                i17 = i18;
                            }
                        }
                        if (i16 >= i11) {
                            break;
                        }
                        i15 = i16;
                    }
                }
                if (i14 >= i10) {
                    break;
                }
                i13 = i14;
            }
        }
        return aVar2;
    }

    public static void h(Pf.a aVar, String str, Object... objArr) {
        String obj;
        if (aVar == null) {
            com.bumptech.glide.c.f(2, null, "The WebView is null for ".concat(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("if(typeof omidBridge!=='undefined'){omidBridge.");
        sb2.append(str);
        sb2.append("(");
        if (objArr.length > 0) {
            for (Object obj2 : objArr) {
                if (obj2 == null) {
                    obj = "null";
                } else {
                    if (obj2 instanceof String) {
                        obj = obj2.toString();
                        if (!obj.startsWith("{")) {
                            sb2.append('\"');
                            sb2.append(obj);
                            sb2.append('\"');
                        }
                    } else {
                        sb2.append(obj2);
                    }
                    sb2.append(",");
                }
                sb2.append(obj);
                sb2.append(",");
            }
            sb2.setLength(sb2.length() - 1);
        }
        sb2.append(")}");
        aVar.a(sb2.toString());
    }

    public static void h0(ListenableFuture listenableFuture) {
        listenableFuture.z(new N6(1, listenableFuture), D.f51784a);
    }

    public static final Jm.a i(MethodCall methodCall) {
        Boolean bool = (Boolean) methodCall.a("isSpeakerphoneOn");
        if (bool == null) {
            throw new IllegalStateException("isSpeakerphoneOn is required");
        }
        boolean booleanValue = bool.booleanValue();
        Boolean bool2 = (Boolean) methodCall.a("stayAwake");
        if (bool2 == null) {
            throw new IllegalStateException("stayAwake is required");
        }
        boolean booleanValue2 = bool2.booleanValue();
        Integer num = (Integer) methodCall.a("contentType");
        if (num == null) {
            throw new IllegalStateException("contentType is required");
        }
        int intValue = num.intValue();
        Integer num2 = (Integer) methodCall.a("usageType");
        if (num2 == null) {
            throw new IllegalStateException("usageType is required");
        }
        int intValue2 = num2.intValue();
        Integer num3 = (Integer) methodCall.a("audioFocus");
        if (num3 == null) {
            throw new IllegalStateException("audioFocus is required");
        }
        int intValue3 = num3.intValue();
        Integer num4 = (Integer) methodCall.a("audioMode");
        if (num4 != null) {
            return new Jm.a(booleanValue, booleanValue2, intValue, intValue2, intValue3, num4.intValue());
        }
        throw new IllegalStateException("audioMode is required");
    }

    public static final void j(C5252J c5252j, Object obj, Object obj2) {
        int f6 = c5252j.f(obj);
        boolean z5 = f6 < 0;
        Object obj3 = z5 ? null : c5252j.f57872c[f6];
        if (obj3 != null) {
            if (obj3 instanceof C5253K) {
                ((C5253K) obj3).a(obj2);
            } else if (obj3 != obj2) {
                C5253K c5253k = new C5253K();
                c5253k.a(obj3);
                c5253k.a(obj2);
                obj2 = c5253k;
            }
            obj2 = obj3;
        }
        if (!z5) {
            c5252j.f57872c[f6] = obj2;
            return;
        }
        int i10 = ~f6;
        c5252j.f57871b[i10] = obj;
        c5252j.f57872c[i10] = obj2;
    }

    public static void k(SpannableStringBuilder spannableStringBuilder, Object obj, int i10, int i11) {
        for (Object obj2 : spannableStringBuilder.getSpans(i10, i11, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i10 && spannableStringBuilder.getSpanEnd(obj2) == i11 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i10, i11, 33);
    }

    public static final void l(Ia.a aVar, Ia.a b7) {
        Intrinsics.d(b7, "b");
        int[] iArr = aVar.f7726a;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        float[] fArr = aVar.f7728c;
        float[] fArr2 = b7.f7728c;
        if (i10 <= 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            int i14 = i13 + 1;
            if (i11 > 0) {
                int i15 = 0;
                while (true) {
                    int i16 = i15 + 1;
                    if (i12 > 0) {
                        int i17 = 0;
                        while (true) {
                            int i18 = i17 + 1;
                            int c2 = j0.f.c(i15, i12, i13 * i11 * i12, i17);
                            fArr[c2] = fArr[c2] + fArr2[i17];
                            if (i18 >= i12) {
                                break;
                            } else {
                                i17 = i18;
                            }
                        }
                    }
                    if (i16 >= i11) {
                        break;
                    } else {
                        i15 = i16;
                    }
                }
            }
            if (i14 >= i10) {
                return;
            } else {
                i13 = i14;
            }
        }
    }

    public static final V m(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        return new V(1, abstractC0744z);
    }

    public static m n() {
        if (m.f11587d) {
            return new m();
        }
        return null;
    }

    public static int o(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) != -1) {
            String permissionToOp = AppOpsManager.permissionToOp(str);
            if (permissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int myUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                } else if (Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    noteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                    if (noteProxyOpNoThrow == 0) {
                        noteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(permissionToOp, myUid, AbstractC0266f.b(context)) : 1;
                    }
                } else {
                    noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
                }
                if (noteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static int p(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
    }

    public static C5252J q() {
        long[] jArr = S.f57898a;
        return new C5252J();
    }

    public static final boolean r(AbstractC0744z abstractC0744z, Q q5, Set set) {
        boolean r5;
        if (Intrinsics.areEqual(abstractC0744z.x(), q5)) {
            return true;
        }
        InterfaceC1188g j10 = abstractC0744z.x().j();
        InterfaceC1189h interfaceC1189h = j10 instanceof InterfaceC1189h ? (InterfaceC1189h) j10 : null;
        List o3 = interfaceC1189h != null ? interfaceC1189h.o() : null;
        Iterable N02 = CollectionsKt.N0(abstractC0744z.t());
        if (!(N02 instanceof Collection) || !((Collection) N02).isEmpty()) {
            Iterator it = N02.iterator();
            do {
                kotlin.collections.w wVar = (kotlin.collections.w) it;
                if (wVar.f50857a.hasNext()) {
                    kotlin.collections.v vVar = (kotlin.collections.v) wVar.next();
                    int i10 = vVar.f50855a;
                    U u = (U) vVar.f50856b;
                    InterfaceC1173Q interfaceC1173Q = o3 != null ? (InterfaceC1173Q) CollectionsKt.P(i10, o3) : null;
                    if ((interfaceC1173Q == null || set == null || !set.contains(interfaceC1173Q)) && !u.c()) {
                        AbstractC0744z b7 = u.b();
                        Intrinsics.c(b7, "argument.type");
                        r5 = r(b7, q5, set);
                    } else {
                        r5 = false;
                    }
                }
            } while (!r5);
            return true;
        }
        return false;
    }

    public static final Ia.a s(Ia.a aVar, Ia.a w6) {
        float[] fArr;
        float[] fArr2;
        Intrinsics.d(w6, "w");
        int[] iArr = aVar.f7726a;
        int i10 = 0;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int[] iArr2 = w6.f7726a;
        int i14 = iArr2[0];
        int i15 = (i12 - i14) + 1;
        int i16 = iArr2[2];
        Ia.a aVar2 = new Ia.a(new int[]{i11, i15, i16});
        float[] fArr3 = aVar.f7728c;
        float[] fArr4 = aVar2.f7728c;
        float[] fArr5 = w6.f7728c;
        if (i11 > 0) {
            int i17 = 0;
            while (true) {
                int i18 = i17 + 1;
                if (i16 > 0) {
                    int i19 = i10;
                    while (true) {
                        int i20 = i19 + 1;
                        if (i15 > 0) {
                            int i21 = i10;
                            while (true) {
                                int i22 = i21 + 1;
                                float f6 = BitmapDescriptorFactory.HUE_RED;
                                if (i14 > 0) {
                                    int i23 = 0;
                                    while (true) {
                                        fArr = fArr3;
                                        int i24 = i23 + 1;
                                        if (i13 > 0) {
                                            int i25 = 0;
                                            while (true) {
                                                fArr2 = fArr5;
                                                int i26 = i25 + 1;
                                                f6 = (fArr[((i23 + i21) * i13) + (i12 * i13 * i17) + i25] * fArr2[(((i23 * i13) + i25) * i16) + i19]) + f6;
                                                if (i26 >= i13) {
                                                    break;
                                                }
                                                i25 = i26;
                                                fArr5 = fArr2;
                                            }
                                        } else {
                                            fArr2 = fArr5;
                                        }
                                        if (i24 >= i14) {
                                            break;
                                        }
                                        fArr5 = fArr2;
                                        i23 = i24;
                                        fArr3 = fArr;
                                    }
                                } else {
                                    fArr = fArr3;
                                    fArr2 = fArr5;
                                }
                                fArr4[j0.f.c(i21, i16, i15 * i16 * i17, i19)] = f6;
                                if (i22 >= i15) {
                                    break;
                                }
                                fArr3 = fArr;
                                fArr5 = fArr2;
                                i21 = i22;
                            }
                        } else {
                            fArr = fArr3;
                            fArr2 = fArr5;
                        }
                        if (i20 >= i16) {
                            break;
                        }
                        fArr3 = fArr;
                        fArr5 = fArr2;
                        i19 = i20;
                        i10 = 0;
                    }
                } else {
                    fArr = fArr3;
                    fArr2 = fArr5;
                }
                if (i18 >= i11) {
                    break;
                }
                fArr3 = fArr;
                fArr5 = fArr2;
                i17 = i18;
                i10 = 0;
            }
        }
        return aVar2;
    }

    public static final V t(AbstractC0744z type, int i10, InterfaceC1173Q interfaceC1173Q) {
        Intrinsics.d(type, "type");
        AbstractC3533l.p(i10, "projectionKind");
        if ((interfaceC1173Q != null ? interfaceC1173Q.X() : 0) == i10) {
            i10 = 1;
        }
        return new V(i10, type);
    }

    public static int u(String str, int i10, int i11, boolean z5) {
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z5)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final Ia.a v(Ia.a aVar, Ia.a w6, Ia.a b7) {
        Intrinsics.d(w6, "w");
        Intrinsics.d(b7, "b");
        int i10 = 0;
        int i11 = aVar.f7726a[0];
        int i12 = b7.f7726a[0];
        int[] iArr = w6.f7726a;
        int i13 = iArr[0];
        int i14 = iArr[1];
        Ia.a aVar2 = new Ia.a(new int[]{i11, i14});
        float[] fArr = aVar.f7728c;
        float[] fArr2 = w6.f7728c;
        float[] fArr3 = aVar2.f7728c;
        if (i11 > 0) {
            int i15 = 0;
            while (true) {
                int i16 = i15 + 1;
                if (i14 > 0) {
                    int i17 = i10;
                    while (true) {
                        int i18 = i17 + 1;
                        int i19 = (i15 * i14) + i17;
                        fArr3[i19] = 0.0f;
                        if (i13 > 0) {
                            int i20 = i10;
                            while (true) {
                                int i21 = i20 + 1;
                                fArr3[i19] = (fArr[(i15 * i13) + i20] * fArr2[(i20 * i14) + i17]) + fArr3[i19];
                                if (i21 >= i13) {
                                    break;
                                }
                                i20 = i21;
                            }
                        }
                        if (i18 >= i14) {
                            break;
                        }
                        i17 = i18;
                        i10 = 0;
                    }
                }
                if (i16 >= i11) {
                    break;
                }
                i15 = i16;
                i10 = 0;
            }
        }
        float[] fArr4 = b7.f7728c;
        float[] fArr5 = aVar2.f7728c;
        if (i11 > 0) {
            int i22 = 0;
            while (true) {
                int i23 = i22 + 1;
                if (i12 > 0) {
                    int i24 = 0;
                    while (true) {
                        int i25 = i24 + 1;
                        int i26 = (i22 * i12) + i24;
                        fArr5[i26] = fArr5[i26] + fArr4[i24];
                        if (i25 >= i12) {
                            break;
                        }
                        i24 = i25;
                    }
                }
                if (i23 >= i11) {
                    break;
                }
                i22 = i23;
            }
        }
        return aVar2;
    }

    public static boolean w(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String x(C1273g c1273g) {
        StringBuilder sb2 = new StringBuilder(c1273g.size());
        for (int i10 = 0; i10 < c1273g.size(); i10++) {
            byte f6 = c1273g.f(i10);
            if (f6 == 34) {
                sb2.append("\\\"");
            } else if (f6 == 39) {
                sb2.append("\\'");
            } else if (f6 != 92) {
                switch (f6) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (f6 < 32 || f6 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((f6 >>> 6) & 3) + 48));
                            sb2.append((char) (((f6 >>> 3) & 7) + 48));
                            sb2.append((char) ((f6 & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) f6);
                            break;
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static final void y(AbstractC0744z abstractC0744z, F f6, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 instanceof InterfaceC1173Q) {
            if (!Intrinsics.areEqual(abstractC0744z.x(), f6.x())) {
                linkedHashSet.add(j10);
                return;
            }
            for (AbstractC0744z upperBound : ((InterfaceC1173Q) j10).getUpperBounds()) {
                Intrinsics.c(upperBound, "upperBound");
                y(upperBound, f6, linkedHashSet, set);
            }
            return;
        }
        InterfaceC1188g j11 = abstractC0744z.x().j();
        InterfaceC1189h interfaceC1189h = j11 instanceof InterfaceC1189h ? (InterfaceC1189h) j11 : null;
        List o3 = interfaceC1189h != null ? interfaceC1189h.o() : null;
        int i10 = 0;
        for (U u : abstractC0744z.t()) {
            int i11 = i10 + 1;
            InterfaceC1173Q interfaceC1173Q = o3 != null ? (InterfaceC1173Q) CollectionsKt.P(i10, o3) : null;
            if ((interfaceC1173Q == null || set == null || !set.contains(interfaceC1173Q)) && !u.c() && !CollectionsKt.D(linkedHashSet, u.b().x().j()) && !Intrinsics.areEqual(u.b().x(), f6.x())) {
                AbstractC0744z b7 = u.b();
                Intrinsics.c(b7, "argument.type");
                y(b7, f6, linkedHashSet, set);
            }
            i10 = i11;
        }
    }

    public static InvocationHandler z() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = D0.o.q();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }
}

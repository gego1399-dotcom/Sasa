package Hf;

import A.AbstractC0032a;
import A0.C0070n;
import A0.C0076u;
import Aj.k;
import B.AbstractC0130d;
import B.G;
import B.K;
import B.Q;
import C2.AbstractC0226t;
import C2.P;
import Cm.l;
import D.C0246t;
import D.q0;
import D0.j;
import Da.g;
import F.C0358t;
import G8.n;
import G8.o;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.C0475s;
import I.r;
import N7.f;
import Ol.d;
import P.y0;
import Q0.InterfaceC0716w;
import Rh.C;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import T0.G0;
import T0.c1;
import W7.p;
import Xj.h;
import a0.AbstractC1050D;
import a0.C1076e;
import a0.C1079h;
import a0.C1082k;
import a0.InterfaceC1083l;
import a1.AbstractC1115o;
import a1.C1111k;
import a1.InterfaceC1098A;
import aa.C1138d;
import ak.InterfaceC1184c;
import am.t;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.widget.EdgeEffect;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Q0;
import androidx.compose.runtime.e;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.f0;
import androidx.lifecycle.n0;
import bk.C1537i;
import bk.InterfaceC1536h;
import ci.C1621e0;
import ci.C1631j0;
import ci.C1646r0;
import ci.EnumC1645q0;
import ci.F0;
import ci.Z;
import com.adjust.sdk.Constants;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.model.PaymentSessionResponse;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.model.CardScheme;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.O2;
import d1.C2843n;
import d1.D;
import d1.H;
import d1.J;
import d1.L;
import d1.y;
import e0.AbstractC3106f1;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import h1.C3515A;
import h1.s;
import il.z;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import jk.AbstractC3980i;
import k2.C4008h;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n7.InterfaceC4344b;
import o1.EnumC4473j;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.AbstractC4629a;
import q1.InterfaceC4633e;
import r2.AbstractC4687a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4826g;
import t0.C4828i;
import t0.C4834o;
import t0.InterfaceC4824e;
import t0.InterfaceC4837r;
import t2.C4843a;
import u1.v;
import u1.w;
import u2.AbstractC4902a;
import x8.AbstractC5192a;
import z0.C5364b;
import z0.C5365c;
import za.i;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static SharedPreferences f6510a;

    /* renamed from: b, reason: collision with root package name */
    public static Constructor f6511b;

    public static Z A(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new Z((C1646r0) obj, ((Double) obj2).doubleValue());
    }

    public static F0 B(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
        C1631j0 c1631j0 = (C1631j0) obj3;
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj4).booleanValue();
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformJointType");
        EnumC1645q0 enumC1645q0 = (EnumC1645q0) obj5;
        Object obj6 = list.get(5);
        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPatternItem>");
        List list2 = (List) obj6;
        Object obj7 = list.get(6);
        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>");
        List list3 = (List) obj7;
        Object obj8 = list.get(7);
        Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCap");
        C1621e0 c1621e0 = (C1621e0) obj8;
        Object obj9 = list.get(8);
        Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCap");
        C1621e0 c1621e02 = (C1621e0) obj9;
        Object obj10 = list.get(9);
        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue3 = ((Boolean) obj10).booleanValue();
        Object obj11 = list.get(10);
        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj11).longValue();
        Object obj12 = list.get(11);
        Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.Long");
        return new F0(str, booleanValue, c1631j0, booleanValue2, enumC1645q0, list2, list3, c1621e0, c1621e02, booleanValue3, longValue, ((Long) obj12).longValue());
    }

    public static final t C(e eVar, InterfaceC3500o interfaceC3500o) {
        Intrinsics.d(eVar, "<this>");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(-1260790148);
        l.f(c3507s, 0);
        t tVar = (t) c3507s.j(eVar);
        c3507s.p(false);
        return tVar;
    }

    public static Drawable D(Context context, int i10) {
        return Q0.b().c(context, i10);
    }

    public static F2.l E(int i10) {
        String str = P.f2293a;
        Locale locale = Locale.US;
        return new F2.l(Uri.parse("rtp://0.0.0.0:" + i10));
    }

    public static final int F(C2843n c2843n, long j10, c1 c1Var) {
        float g8 = c1Var != null ? c1Var.g() : BitmapDescriptorFactory.HUE_RED;
        int i10 = (int) (4294967295L & j10);
        int e10 = c2843n.e(Float.intBitsToFloat(i10));
        if (Float.intBitsToFloat(i10) < c2843n.f(e10) - g8 || Float.intBitsToFloat(i10) > c2843n.b(e10) + g8) {
            return -1;
        }
        int i11 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i11) < (-g8) || Float.intBitsToFloat(i11) > c2843n.f41692d + g8) {
            return -1;
        }
        return e10;
    }

    public static final long G(P.Z z5, C5365c c5365c, int i10) {
        y0 d7 = z5.d();
        C2843n c2843n = d7 != null ? d7.f11994a.f41636b : null;
        InterfaceC0716w c2 = z5.c();
        return (c2843n == null || c2 == null) ? L.f41645b : c2843n.h(c5365c.h(c2.u(0L)), i10, H.f41624b);
    }

    public static ArrayList H(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof EditText) {
            return arrayList;
        }
        if (view instanceof TextView) {
            String obj = ((TextView) view).getText().toString();
            if (obj.length() > 0 && obj.length() < 100) {
                String lowerCase = obj.toLowerCase();
                Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
                arrayList.add(lowerCase);
                return arrayList;
            }
        } else {
            Iterator it = g.b(view).iterator();
            while (it.hasNext()) {
                arrayList.addAll(H((View) it.next()));
            }
        }
        return arrayList;
    }

    public static boolean I(InterfaceC1184c callableMemberDescriptor) {
        Intrinsics.d(callableMemberDescriptor, "callableMemberDescriptor");
        if (!AbstractC3980i.f50241d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (CollectionsKt.D(AbstractC3980i.f50240c, Gk.e.c(callableMemberDescriptor)) && callableMemberDescriptor.o0().isEmpty()) {
            return true;
        }
        if (!h.y(callableMemberDescriptor)) {
            return false;
        }
        Collection overriddenDescriptors = callableMemberDescriptor.k();
        Intrinsics.c(overriddenDescriptors, "overriddenDescriptors");
        Collection<InterfaceC1184c> collection = overriddenDescriptors;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC1184c it : collection) {
            Intrinsics.c(it, "it");
            if (I(it)) {
                return true;
            }
        }
        return false;
    }

    public static Object J(Class cls, Object obj, Method method, Object[] objArr) {
        Constructor constructor = f6511b;
        if (constructor == null) {
            constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            constructor.setAccessible(true);
            f6511b = constructor;
        }
        return ((MethodHandles.Lookup) constructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public static final boolean K(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean L(int i10) {
        return Character.isWhitespace(i10) || i10 == 160;
    }

    public static final boolean M(int i10) {
        int type;
        return (!L(i10) || (type = Character.getType(i10)) == 14 || type == 13 || i10 == 10) ? false : true;
    }

    public static final boolean N(ArrayList arrayList, ArrayList arrayList2) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.w1(str, (String) it2.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final long O(float f6, long j10) {
        return (Float.isNaN(f6) || f6 >= 1.0f) ? j10 : C0076u.b(C0076u.d(j10) * f6, j10);
    }

    public static void P(EditorInfo editorInfo, String[] strArr) {
        editorInfo.contentMimeTypes = strArr;
    }

    public static void Q(Window window, boolean z5) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            j.i(window, z5);
        } else {
            if (i10 >= 30) {
                j.h(window, z5);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static void R(EditorInfo editorInfo, CharSequence charSequence) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            j.k(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i10 >= 30) {
            j.k(editorInfo, charSequence);
            return;
        }
        int i11 = editorInfo.initialSelStart;
        int i12 = editorInfo.initialSelEnd;
        int i13 = i11 > i12 ? i12 : i11;
        if (i11 <= i12) {
            i11 = i12;
        }
        int length = charSequence.length();
        if (i13 < 0 || i11 > length) {
            T(editorInfo, null, 0, 0);
            return;
        }
        int i14 = editorInfo.inputType & 4095;
        if (i14 == 129 || i14 == 225 || i14 == 18) {
            T(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            T(editorInfo, charSequence, i13, i11);
            return;
        }
        int i15 = i11 - i13;
        int i16 = i15 > 1024 ? 0 : i15;
        int i17 = 2048 - i16;
        int min = Math.min(charSequence.length() - i11, i17 - Math.min(i13, (int) (i17 * 0.8d)));
        int min2 = Math.min(i13, i17 - min);
        int i18 = i13 - min2;
        if (Character.isLowSurrogate(charSequence.charAt(i18))) {
            i18++;
            min2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i11 + min) - 1))) {
            min--;
        }
        int i19 = min2 + i16;
        T(editorInfo, i16 != i15 ? TextUtils.concat(charSequence.subSequence(i18, i18 + min2), charSequence.subSequence(i11, min + i11)) : charSequence.subSequence(i18, i19 + min + i18), min2, i19);
    }

    public static void S(EditorInfo editorInfo, boolean z5) {
        if (Build.VERSION.SDK_INT >= 35) {
            T1.a.b(editorInfo, z5);
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z5);
    }

    public static void T(EditorInfo editorInfo, CharSequence charSequence, int i10, int i11) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i10);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i11);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String U(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals(Constants.LONG)) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static CopyOnWriteArrayList V(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((io.sentry.internal.eventprocessor.a) it.next()).f49154a);
            }
        }
        return new CopyOnWriteArrayList(arrayList);
    }

    public static ArrayList W(Throwable th2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th2.toString());
        arrayList.add(th2.getClass().getSimpleName());
        arrayList.add("Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
        return arrayList;
    }

    public static int X(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 != 3) {
            return i10 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static n a(Context context, String publicKey, Environment environment, PaymentSessionResponse paymentSessionResponse, Map map, com.checkout.components.interfaces.localisation.Locale locale, Map map2, DesignTokens designTokens, o oVar, int i10) {
        com.checkout.components.interfaces.localisation.Locale locale2 = (i10 & 64) != 0 ? null : locale;
        Map map3 = (i10 & 128) != 0 ? null : map2;
        Intrinsics.d(context, "context");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(environment, "environment");
        return new n(context, publicKey, environment, locale2, map3, designTokens, paymentSessionResponse, map, kotlin.collections.t.f50853a, oVar);
    }

    public static final void b(InterfaceC1083l interfaceC1083l, InterfaceC4824e interfaceC4824e, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1090171650);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(interfaceC1083l) : c3507s.h(interfaceC1083l) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(interfaceC4824e) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(c4557b) ? 256 : 128;
        }
        boolean z5 = true;
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            boolean z6 = (i11 & 112) == 32;
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !c3507s.f(interfaceC1083l))) {
                z5 = false;
            }
            boolean z10 = z6 | z5;
            Object K5 = c3507s.K();
            if (z10 || K5 == C3498n.f45850a) {
                K5 = new C1082k(interfaceC4824e, interfaceC1083l);
                c3507s.g0(K5);
            }
            u1.h.a((C1082k) K5, null, new v(false, w.f55376a, false), c4557b, c3507s, ((i11 << 3) & 7168) | 384, 2);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(interfaceC1083l, interfaceC4824e, c4557b, i10, 10);
        }
    }

    public static final void c(final int i10, final long j10, InterfaceC3500o interfaceC3500o, final int i11) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(608460002);
        int i12 = (c3507s.d(i10) ? 4 : 2) | i11 | (c3507s.e(j10) ? 32 : 16);
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            K h6 = AbstractC0130d.h(c3507s, 0);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new y(19);
                c3507s.g0(K5);
            }
            B.P p10 = new B.P();
            ((Function1) K5).invoke(p10);
            G c2 = AbstractC0130d.c(h6, 360.0f, AbstractC0130d.g(new Q(p10)), c3507s, 29112, 0);
            F0.a G5 = d.G(i10, c3507s, i12 & 14);
            InterfaceC4837r i13 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, 8, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14);
            boolean f6 = c3507s.f(c2);
            Object K9 = c3507s.K();
            if (f6 || K9 == w6) {
                K9 = new p(13, c2);
                c3507s.g0(K9);
            }
            K0.c.c(G5, "", androidx.compose.ui.graphics.a.a(i13, (Function1) K9), null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(j10, 5), c3507s, 48, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(i10, i11, j10) { // from class: ga.e

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f45261a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f45262b;

                {
                    this.f45262b = j10;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(1);
                    Hf.c.c(this.f45261a, this.f45262b, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void d(InterfaceC4837r interfaceC4837r, Map cardSchemeIcons, Function1 onCardSchemeSelected, CardScheme selectedCardScheme, long j10, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(cardSchemeIcons, "cardSchemeIcons");
        Intrinsics.d(onCardSchemeSelected, "onCardSchemeSelected");
        Intrinsics.d(selectedCardScheme, "selectedCardScheme");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1635087309);
        int i11 = i10 | (c3507s.h(cardSchemeIcons) ? 32 : 16) | (c3507s.h(onCardSchemeSelected) ? 256 : 128) | (c3507s.d(selectedCardScheme.ordinal()) ? 2048 : 1024) | (c3507s.e(j10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            interfaceC4837r2 = interfaceC4837r;
            InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(interfaceC4837r2, "scheme_choice_view");
            C4828i c4828i = C4822c.f54981k;
            boolean h6 = c3507s.h(cardSchemeIcons) | ((i11 & 7168) == 2048) | ((i11 & 896) == 256) | ((i11 & 57344) == 16384);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                C0246t c0246t = new C0246t(cardSchemeIcons, selectedCardScheme, onCardSchemeSelected, j10);
                c3507s.g0(c0246t);
                K5 = c0246t;
            }
            Qb.a.b(a2, null, null, null, c4828i, null, false, null, (Function1) K5, c3507s, 196608);
        } else {
            interfaceC4837r2 = interfaceC4837r;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I7.b(interfaceC4837r2, cardSchemeIcons, onCardSchemeSelected, selectedCardScheme, j10, i10);
        }
    }

    public static final void e(final Z9.c cVar, final boolean z5, final Function0 function0, final long j10, final CardScheme cardScheme, InterfaceC3500o interfaceC3500o, final int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1949729348);
        int i11 = i10 | (c3507s.f(cVar) ? 4 : 2) | (c3507s.g(z5) ? 32 : 16) | (c3507s.h(function0) ? 256 : 128) | (c3507s.e(j10) ? 2048 : 1024) | (c3507s.d(cardScheme.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = new G.j();
                c3507s.g0(K5);
            }
            AbstractC3106f1.b(androidx.compose.ui.platform.a.a(androidx.compose.foundation.a.c(androidx.compose.foundation.layout.c.h(C4834o.f54997a, 44, 34), (G.j) K5, null, false, null, function0, 28), z5 ? "card_scheme_item_selected_".concat(i.r0(cardScheme)) : ""), O.g.a(4), AbstractC3106f1.g(C0076u.f325g, c3507s, 6), null, z5 ? AbstractC5192a.a(2, j10) : null, p0.h.d(-30682862, new C0358t(1, cVar), c3507s), c3507s, 196608, 8);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(z5, function0, j10, cardScheme, i10) { // from class: I7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f7598b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f7599c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f7600d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ CardScheme f7601e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(1);
                    Hf.c.e(Z9.c.this, this.f7598b, this.f7599c, this.f7600d, this.f7601e, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void f(final InterfaceC1083l interfaceC1083l, final boolean z5, final EnumC4473j enumC4473j, final boolean z6, long j10, final float f6, final InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        long j11;
        int i12;
        long j12;
        final boolean z10;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-466280168);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(interfaceC1083l) : c3507s.h(interfaceC1083l) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.d(enumC4473j.ordinal()) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.g(z6) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 1048576 : 524288;
        }
        if (c3507s.N(i11 & 1, (533651 & i11) != 533650)) {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                i12 = i11 & (-57345);
                j12 = 9205357640488583168L;
            } else {
                c3507s.Q();
                i12 = i11 & (-57345);
                j12 = j10;
            }
            c3507s.q();
            if (z5) {
                float f10 = AbstractC1050D.f19429a;
                z10 = (enumC4473j == EnumC4473j.f53335a && !z6) || (enumC4473j == EnumC4473j.f53336b && z6);
            } else {
                float f11 = AbstractC1050D.f19429a;
                z10 = !((enumC4473j == EnumC4473j.f53335a && !z6) || (enumC4473j == EnumC4473j.f53336b && z6));
            }
            C4826g c4826g = z10 ? AbstractC4820a.f54967b : AbstractC4820a.f54966a;
            int i13 = i12 & 14;
            boolean g8 = ((i12 & 112) == 32) | (i13 == 4 || ((i12 & 8) != 0 && c3507s.h(interfaceC1083l))) | c3507s.g(z10);
            Object K5 = c3507s.K();
            if (g8 || K5 == C3498n.f45850a) {
                K5 = new Function1() { // from class: a0.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        InterfaceC1098A interfaceC1098A = (InterfaceC1098A) obj;
                        long a2 = InterfaceC1083l.this.a();
                        ((C1111k) interfaceC1098A).s(AbstractC1050D.f19431c, new C1049C(z5 ? P.N.f11677b : P.N.f11678c, a2, z10 ? EnumC1048B.f19421a : EnumC1048B.f19423c, (9223372034707292159L & a2) != 9205357640488583168L));
                        return Unit.INSTANCE;
                    }
                };
                c3507s.g0(K5);
            }
            long j13 = j12;
            C4826g c4826g2 = c4826g;
            j11 = j13;
            b(interfaceC1083l, c4826g2, p0.h.d(1365123137, new C1076e((c1) c3507s.j(AbstractC0931u0.f15478s), j11, z10, AbstractC1115o.a(interfaceC4837r, false, (Function1) K5), interfaceC1083l), c3507s), c3507s, i13 | 384);
        } else {
            c3507s.Q();
            j11 = j10;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            final long j14 = j11;
            r5.f45846d = new Function2() { // from class: a0.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    Hf.c.f(InterfaceC1083l.this, z5, enumC4473j, z6, j14, f6, interfaceC4837r, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void g(InterfaceC4837r interfaceC4837r, Function0 function0, boolean z5, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2111672474);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | (c3507s.h(function0) ? 32 : 16) | (c3507s.g(z5) ? 256 : 128);
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            AbstractC0461d.a(c3507s, AbstractC4820a.a(androidx.compose.foundation.layout.c.h(interfaceC4837r, AbstractC1050D.f19429a, AbstractC1050D.f19430b), G0.f15252a, new C1079h(function0, z5)));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I9.o(interfaceC4837r, function0, z5, i10);
        }
    }

    public static final void h(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1585045720);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            N7.g gVar = new N7.g(injector);
            String concat = "StorePaymentDetailsConsentViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            f0 i12 = AbstractC4629a.i(kotlin.jvm.internal.w.f50902a.b(f.class), a2, concat, gVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            c3507s = c3507s;
            f fVar = (f) i12;
            boolean areEqual = Intrinsics.areEqual((Boolean) AbstractC4687a.b(fVar.f10588C, c3507s).getValue(), Boolean.TRUE);
            boolean h6 = c3507s.h(fVar);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                O2 o22 = new O2(1, fVar, f.class, "onCheckedChange", "onCheckedChange(Z)V", 0, 20);
                c3507s.g0(o22);
                K5 = o22;
            }
            i(areEqual, (Function1) ((InterfaceC0851g) K5), new W9.p(fVar.f10586A, fVar.f10587B), fVar.f10589y, c3507s, DesignTokens.$stable << 9);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 7);
        }
    }

    public static final void i(final boolean z5, final Function1 function1, final W9.p pVar, final DesignTokens designTokens, InterfaceC3500o interfaceC3500o, final int i10) {
        boolean z6;
        int i11;
        Function1 function12;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1222245531);
        if ((i10 & 6) == 0) {
            z6 = z5;
            i11 = (c3507s.g(z6) ? 4 : 2) | i10;
        } else {
            z6 = z5;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            function12 = function1;
            i11 |= c3507s.h(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            boolean z10 = (i11 & 896) == 256 || ((i11 & 512) != 0 && c3507s.f(pVar));
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (z10 || K5 == w6) {
                C1138d c1138d = pVar.f17848a;
                K5 = W9.p.a(pVar, C1138d.a(c1138d, androidx.compose.foundation.layout.b.i(c1138d.f19884a, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 16, BitmapDescriptorFactory.HUE_RED, 11), null, 126), null, 2);
                c3507s.g0(K5);
            }
            W9.p pVar2 = (W9.p) K5;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, 16, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
            C0475s a2 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, i12);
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
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new Mi.c(1);
                c3507s.g0(K9);
            }
            InterfaceC4837r a10 = AbstractC1115o.a(c4834o, false, (Function1) K9);
            int i13 = DesignTokens.$stable | 196608 | ((i11 >> 9) & 14);
            int i14 = i11 << 6;
            kc.d.e(designTokens, pVar2, z6, function12, a10, "store_payment_details_consent_checkbox", null, c3507s, i13 | (i14 & 896) | (i14 & 7168), 64);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: N7.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    Hf.c.i(z5, function1, pVar, designTokens, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static float j(EdgeEffect edgeEffect, float f6, float f10, InterfaceC4633e interfaceC4633e) {
        float f11 = D.G.f2819a;
        double density = interfaceC4633e.getDensity() * 386.0878f * 160.0f * 0.84f;
        double d7 = D.G.f2819a * density;
        float exp = (float) (Math.exp((D.G.f2820b / D.G.f2821c) * Math.log((Math.abs(f6) * 0.35f) / d7)) * d7);
        int i10 = Build.VERSION.SDK_INT;
        if (exp > (i10 >= 31 ? AbstractC0226t.d(edgeEffect) : 0.0f) * f10) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        int R5 = Mj.a.R(f6);
        if (i10 >= 31) {
            edgeEffect.onAbsorb(R5);
            return f6;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(R5);
        }
        return f6;
    }

    public static final int k(P.Z z5, long j10, c1 c1Var) {
        long u;
        int F5;
        y0 d7 = z5.d();
        if (d7 != null) {
            C2843n c2843n = d7.f11994a.f41636b;
            InterfaceC0716w c2 = z5.c();
            if (c2 != null && (F5 = F(c2843n, (u = c2.u(j10)), c1Var)) != -1) {
                return c2843n.g(C5364b.a(u, (c2843n.b(F5) + c2843n.f(F5)) / 2.0f, 1));
            }
        }
        return -1;
    }

    public static final long l(P.Z z5, C5365c c5365c, C5365c c5365c2, int i10) {
        long G5 = G(z5, c5365c, i10);
        if (L.c(G5)) {
            return L.f41645b;
        }
        long G10 = G(z5, c5365c2, i10);
        if (L.c(G10)) {
            return L.f41645b;
        }
        int i11 = (int) (G5 >> 32);
        int i12 = (int) (G10 & 4294967295L);
        return D.b(Math.min(i11, i11), Math.max(i12, i12));
    }

    public static final boolean m(J j10, int i10) {
        C2843n c2843n = j10.f41636b;
        int d7 = c2843n.d(i10);
        return i10 == j10.f(d7) || i10 == c2843n.c(d7, false) ? j10.g(i10) != j10.a(i10) : j10.a(i10) != j10.a(i10 - 1);
    }

    public static final long n(PointF pointF) {
        float f6 = pointF.x;
        float f10 = pointF.y;
        return (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
    }

    public static synchronized SharedPreferences p(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (c.class) {
            try {
                if (f6510a == null) {
                    f6510a = context.createDeviceProtectedStorageContext().getSharedPreferences("aegis", 0);
                }
                sharedPreferences = f6510a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sharedPreferences;
    }

    public static final Bundle q(Map map) {
        Bundle bundle = new Bundle(map.size());
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    public static final void r(Function1 function1, Object obj, k kVar) {
        z s6 = s(function1, obj, null);
        if (s6 != null) {
            dl.J.s(kVar, s6);
        }
    }

    public static final z s(Function1 function1, Object obj, z zVar) {
        try {
            function1.invoke(obj);
            return zVar;
        } catch (Throwable th2) {
            if (zVar == null || zVar.getCause() == th2) {
                return new z(C.m(obj, "Exception in undelivered element handler for "), th2);
            }
            kotlin.jvm.internal.k.i(zVar, th2);
            return zVar;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String u(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals(Constants.LONG)) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final InterfaceC1536h v(InterfaceC1536h first, InterfaceC1536h second) {
        Intrinsics.d(first, "first");
        Intrinsics.d(second, "second");
        return first.isEmpty() ? second : second.isEmpty() ? first : new C1537i(new InterfaceC1536h[]{first, second});
    }

    public static C3515A w(Integer num, s sVar) {
        if (num != null) {
            return io.sentry.config.a.g(num.intValue(), sVar, 0, 8);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final A0.C0064h x(x0.c r26, float r27) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hf.c.x(x0.c, float):A0.h");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5, types: [Ih.h] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [Lh.a] */
    /* JADX WARN: Type inference failed for: r2v8, types: [D.q0] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static Bitmap y(ByteBuffer byteBuffer, Ih.h hVar) {
        Lh.c cVar;
        Lh.d dVar = new Lh.d();
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
            dVar.f9848b = options.outMimeType;
            dVar.f9852f = options.outHeight;
            dVar.f9853g = options.outWidth;
        } catch (Exception e10) {
            Log.e("BitmapMetadataReader", "Failed to decode image for mime type", e10);
        }
        if ("image/heif".equals(dVar.f9848b)) {
            try {
                L6.C c2 = new L6.C(1, bArr);
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(c2);
                Mj.a.L(dVar, mediaExtractor);
            } catch (Exception e11) {
                Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e11);
            }
            FlutterJNI.nativeImageHeaderCallback(hVar.f8122a, dVar.f9847a, dVar.f9849c);
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    dVar.f9851e = new C4008h(byteArrayInputStream).c();
                    byteArrayInputStream.close();
                } finally {
                }
            } catch (IOException e12) {
                Log.e("ExifMetadataReader", "Failed to read EXIF metadata", e12);
            }
        }
        ?? r22 = 0;
        r22 = 0;
        if ("image/heif".equals(dVar.f9848b)) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 == 36) {
                cVar = new Lh.c(r22, 0);
            } else if (i10 < 36) {
                cVar = new Lh.c(r22, 1);
            }
            r22 = cVar;
        }
        if (r22 == 0) {
            r22 = new q0(hVar);
        }
        return r22.b(byteBuffer, dVar);
    }

    public static final HashSet z(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set f6 = ((Jk.o) it.next()).f();
            if (f6 == null) {
                return null;
            }
            CollectionsKt__MutableCollectionsKt.addAll(hashSet, f6);
        }
        return hashSet;
    }

    public abstract String o();
}

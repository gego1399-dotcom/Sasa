package za;

import A.B;
import B5.b0;
import D.C0229b;
import Ek.w;
import F.Z;
import I.AbstractC0461d;
import I.C0469l;
import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.K;
import Qk.L;
import Qk.M;
import Qk.Q;
import Qk.U;
import Qk.V;
import Rd.A0;
import Rh.C;
import Rj.InterfaceC0849e;
import Uj.n0;
import Uj.r0;
import a1.AbstractC1115o;
import a1.C1108h;
import aa.C1135a;
import aa.C1136b;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1201t;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.Patterns;
import android.util.SparseArray;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bk.C1535g;
import bk.C1537i;
import bk.C1538j;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import ci.C1646r0;
import ci.D0;
import ci.X;
import com.checkout.components.ui.model.CardScheme;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.incognia.PaymentMethod;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import com.talabat.R;
import dk.S;
import fa.AbstractC3286a;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import ha.C3564c;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import nk.G;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.C4546d;
import t0.C4834o;
import t0.InterfaceC4837r;
import xe.C5200d;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes3.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static Object f59103a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Object f59104b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Object f59105c = null;

    /* renamed from: d, reason: collision with root package name */
    public static JSONObject f59106d = null;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f59107e = false;

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f59108f = true;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f59109g = false;

    /* renamed from: h, reason: collision with root package name */
    public static Method f59110h = null;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f59111i = false;

    /* renamed from: j, reason: collision with root package name */
    public static Field f59112j;

    public static final List A(AbstractC0744z abstractC0744z) {
        int collectionSizeOrDefault;
        Intrinsics.d(abstractC0744z, "<this>");
        U(abstractC0744z);
        int l10 = l(abstractC0744z);
        if (l10 == 0) {
            return CollectionsKt.emptyList();
        }
        List subList = abstractC0744z.t().subList(0, l10);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(subList, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = subList.iterator();
        while (it.hasNext()) {
            AbstractC0744z b7 = ((U) it.next()).b();
            Intrinsics.c(b7, "it.type");
            arrayList.add(b7);
        }
        return arrayList;
    }

    public static final float[] C(String str, JSONObject jSONObject) {
        String lowerCase;
        JSONObject jSONObject2;
        String screenName;
        JSONArray jSONArray;
        JSONObject I10;
        if (!f59107e) {
            return null;
        }
        float[] fArr = new float[30];
        for (int i10 = 0; i10 < 30; i10++) {
            fArr[i10] = 0.0f;
        }
        try {
            lowerCase = str.toLowerCase();
            Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
            jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
            screenName = jSONObject.optString("screenname");
            jSONArray = new JSONArray();
            i0(jSONArray, jSONObject2);
            p0(fArr, g0(jSONObject2));
            I10 = I(jSONObject2);
        } catch (JSONException unused) {
        }
        if (I10 == null) {
            return null;
        }
        Intrinsics.c(screenName, "screenName");
        String jSONObject3 = jSONObject2.toString();
        Intrinsics.c(jSONObject3, "viewTree.toString()");
        p0(fArr, d0(I10, jSONArray, screenName, jSONObject3, lowerCase));
        return fArr;
    }

    public static float D(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? W1.b.b(edgeEffect) : BitmapDescriptorFactory.HUE_RED;
    }

    public static Drawable E(Context context, Context context2, int i10, Resources.Theme theme) {
        try {
            if (f59108f) {
                return b0(context2, i10, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return context2.getDrawable(i10);
        } catch (NoClassDefFoundError unused2) {
            f59108f = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = H1.l.f6078a;
        return resources.getDrawable(i10, theme);
    }

    public static final Yj.e G(InterfaceC1188g interfaceC1188g) {
        if (!(interfaceC1188g instanceof InterfaceC1186e) || !Xj.h.I(interfaceC1188g)) {
            return null;
        }
        C5434e h6 = Gk.e.h(interfaceC1188g);
        if (!h6.d() || h6.f59211a.isEmpty()) {
            return null;
        }
        C5200d c5200d = Yj.e.f18958c;
        String b7 = h6.f().b();
        Intrinsics.c(b7, "shortName().asString()");
        C5432c e10 = h6.g().e();
        c5200d.getClass();
        Yj.d n = C5200d.n(b7, e10);
        if (n != null) {
            return n.f18956a;
        }
        return null;
    }

    public static JSONObject I(JSONObject jSONObject) {
        int length;
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            if (optJSONArray == null || (length = optJSONArray.length()) <= 0) {
                return null;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                Intrinsics.c(jSONObject2, "children.getJSONObject(i)");
                JSONObject I10 = I(jSONObject2);
                if (I10 != null) {
                    return I10;
                }
                if (i11 >= length) {
                    return null;
                }
                i10 = i11;
            }
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final G O(InterfaceC1186e interfaceC1186e) {
        InterfaceC1186e interfaceC1186e2;
        InterfaceC1188g j10;
        Intrinsics.d(interfaceC1186e, "<this>");
        int i10 = Gk.e.f5788a;
        Iterator it = interfaceC1186e.m().x().k().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC1186e2 = null;
                break;
            }
            AbstractC0744z abstractC0744z = (AbstractC0744z) it.next();
            if (!Xj.h.w(abstractC0744z)) {
                j10 = abstractC0744z.x().j();
                if (Ck.f.n(j10, 1) || Ck.f.n(j10, 3)) {
                    break;
                }
            }
        }
        Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        interfaceC1186e2 = (InterfaceC1186e) j10;
        if (interfaceC1186e2 == null) {
            return null;
        }
        Jk.o z12 = interfaceC1186e2.z1();
        G g8 = z12 instanceof G ? (G) z12 : null;
        return g8 == null ? O(interfaceC1186e2) : g8;
    }

    public static final AbstractC0744z P(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        U(abstractC0744z);
        if (abstractC0744z.getAnnotations().E0(Xj.m.f18465p) == null) {
            return null;
        }
        return ((U) abstractC0744z.t().get(l(abstractC0744z))).b();
    }

    public static final String R(String str, String activityName, String str2) {
        Intrinsics.d(activityName, "activityName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(" | ");
        sb2.append(activityName);
        String q5 = B.q(sb2, ", ", str);
        if (q5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = q5.toLowerCase();
        Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
        return lowerCase;
    }

    public static final List S(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        U(abstractC0744z);
        List t9 = abstractC0744z.t();
        return t9.subList(((!U(abstractC0744z) || abstractC0744z.getAnnotations().E0(Xj.m.f18465p) == null) ? 0 : 1) + l(abstractC0744z), t9.size() - 1);
    }

    public static final void T(File file) {
        try {
            f59106d = new JSONObject();
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            f59106d = new JSONObject(new String(bArr, kotlin.text.a.f50919a));
            f59103a = y.q(new Pair("ENGLISH", "1"), new Pair("GERMAN", "2"), new Pair("SPANISH", "3"), new Pair("JAPANESE", "4"));
            f59104b = y.q(new Pair("VIEW_CONTENT", "0"), new Pair("SEARCH", "1"), new Pair("ADD_TO_CART", "2"), new Pair("ADD_TO_WISHLIST", "3"), new Pair("INITIATE_CHECKOUT", "4"), new Pair("ADD_PAYMENT_INFO", "5"), new Pair("PURCHASE", "6"), new Pair("LEAD", "7"), new Pair("COMPLETE_REGISTRATION", "8"));
            f59105c = y.q(new Pair("BUTTON_TEXT", "1"), new Pair("PAGE_TITLE", "2"), new Pair("RESOLVED_DOCUMENT_LINK", "3"), new Pair("BUTTON_ID", "4"));
            f59107e = true;
        } catch (Exception unused) {
        }
    }

    public static final boolean U(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 == null) {
            return false;
        }
        Yj.e G5 = G(j10);
        return G5 == Yj.e.f18959d || G5 == Yj.e.f18960e;
    }

    public static final boolean W() {
        return f59107e;
    }

    public static final boolean Y(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        InterfaceC1188g j10 = abstractC0744z.x().j();
        return (j10 != null ? G(j10) : null) == Yj.e.f18960e;
    }

    public static final void a(InterfaceC4837r interfaceC4837r, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-932836462);
        int i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10 | (c3507s.h(function1) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            AbstractC0461d.a(c3507s, androidx.compose.ui.draw.a.a(interfaceC4837r, function1));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(interfaceC4837r, function1, i10, 1);
        }
    }

    public static final boolean a0(String str, Set allowedLengths) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(allowedLengths, "allowedLengths");
        if (allowedLengths.contains(Integer.valueOf(str.length()))) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (Character.isDigit(str.charAt(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void b(InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1270139564);
        int i11 = i10 | 6;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            F0.a G5 = Ol.d.G(R.drawable.cko_card_scanner, c3507s, 0);
            String d02 = Ol.l.d0(c3507s, R.string.cko_card_scanner_content_description);
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 8, BitmapDescriptorFactory.HUE_RED, 11);
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = new Z(17);
                c3507s.g0(K5);
            }
            K0.c.c(G5, d02, androidx.compose.ui.platform.a.a(AbstractC1115o.a(i12, false, (Function1) K5), "card_scanner_icon"), null, null, BitmapDescriptorFactory.HUE_RED, null, c3507s, 0, 120);
            interfaceC4837r = c4834o;
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0469l(interfaceC4837r, i10, 1);
        }
    }

    public static Drawable b0(Context context, int i10, Resources.Theme theme) {
        if (theme != null) {
            C4546d c4546d = new C4546d(context);
            c4546d.f53722b = theme;
            c4546d.a(theme.getResources().getConfiguration());
            context = c4546d;
        }
        return Hf.c.D(context, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(aa.C1136b r106, Y9.b r107, kotlin.jvm.functions.Function1 r108, kotlin.jvm.functions.Function1 r109, java.lang.String r110, h0.InterfaceC3500o r111, int r112, int r113) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za.i.c(aa.b, Y9.b, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, h0.o, int, int):void");
    }

    public static boolean c0(String[] strArr, String[] strArr2) {
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            i10++;
            int length2 = strArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                String str2 = strArr2[i11];
                i11++;
                if (StringsKt.w1(str2, str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void d(Y9.a state, C1135a style, Function0 goToPickerScreen, String testTag, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(state, "state");
        Intrinsics.d(style, "style");
        Intrinsics.d(goToPickerScreen, "goToPickerScreen");
        Intrinsics.d(testTag, "testTag");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1182666536);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(style) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(goToPickerScreen) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(testTag) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            C1136b c1136b = style.f19861a;
            InterfaceC4837r d7 = c1136b.f19864a.d(androidx.compose.foundation.layout.c.f20740a);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new d1.y(21);
                c3507s.g0(K5);
            }
            InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(AbstractC1115o.a(d7, false, (Function1) K5), testTag);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new G.j();
                c3507s.g0(K9);
            }
            G.j jVar = (G.j) K9;
            C1108h c1108h = new C1108h(0);
            boolean z5 = (i11 & 896) == 256;
            Object K10 = c3507s.K();
            if (z5 || K10 == w6) {
                K10 = new b0(7, goToPickerScreen);
                c3507s.g0(K10);
            }
            C1135a a10 = C1135a.a(style, C1136b.a(c1136b, androidx.compose.foundation.a.c(a2, jVar, null, false, c1108h, (Function0) K10, 12), null, null, null, 32764));
            Object K11 = c3507s.K();
            if (K11 == w6) {
                K11 = new d1.y(22);
                c3507s.g0(K11);
            }
            kotlin.jvm.internal.k.e(a10, state, (Function1) K11, null, null, c3507s, ((i11 << 3) & 112) | 384, 24);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3564c(state, style, goToPickerScreen, testTag, i10, 0);
        }
    }

    public static float[] d0(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float f6;
        float[] fArr = new float[30];
        int i10 = 0;
        while (true) {
            f6 = BitmapDescriptorFactory.HUE_RED;
            if (i10 >= 30) {
                break;
            }
            fArr[i10] = 0.0f;
            i10++;
        }
        int length = jSONArray.length();
        fArr[3] = length > 1 ? length - 1.0f : 0.0f;
        try {
            int length2 = jSONArray.length();
            if (length2 > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    Intrinsics.c(jSONObject2, "siblings.getJSONObject(i)");
                    if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                        fArr[9] = fArr[9] + 1.0f;
                    }
                    if (i12 >= length2) {
                        break;
                    }
                    i11 = i12;
                }
            }
        } catch (JSONException unused) {
        }
        fArr[13] = -1.0f;
        fArr[14] = -1.0f;
        String str4 = str + '|' + str3;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        u0(jSONObject, sb3, sb2);
        String sb4 = sb2.toString();
        Intrinsics.c(sb4, "hintSB.toString()");
        String sb5 = sb3.toString();
        Intrinsics.c(sb5, "textSB.toString()");
        fArr[15] = k0("COMPLETE_REGISTRATION", "BUTTON_TEXT", sb5) ? 1.0f : 0.0f;
        fArr[16] = k0("COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[17] = k0("COMPLETE_REGISTRATION", "BUTTON_ID", sb4) ? 1.0f : 0.0f;
        fArr[18] = StringsKt.w1(str2, URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD, false) ? 1.0f : 0.0f;
        fArr[19] = j0("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
        fArr[20] = j0("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
        fArr[21] = j0("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
        fArr[22] = k0("PURCHASE", "BUTTON_TEXT", sb5) ? 1.0f : 0.0f;
        fArr[24] = k0("PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[25] = j0("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", sb5) ? 1.0f : 0.0f;
        fArr[27] = j0("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
        fArr[28] = k0("LEAD", "BUTTON_TEXT", sb5) ? 1.0f : 0.0f;
        if (k0("LEAD", "PAGE_TITLE", str4)) {
            f6 = 1.0f;
        }
        fArr[29] = f6;
        return fArr;
    }

    public static String e(String str) {
        return "SecurityComp10200303: ".concat(str);
    }

    public static final String e0(String str) {
        Intrinsics.d(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        return kotlin.text.p.k1(lowerCase, " ", "_");
    }

    public static void f(String str, String str2) {
        Log.e("SecurityComp10200303: ".concat(str), str2);
    }

    public static float f0(EdgeEffect edgeEffect, float f6, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            return W1.b.c(edgeEffect, f6, f10);
        }
        edgeEffect.onPull(f6, f10);
        return f6;
    }

    public static float[] g0(JSONObject jSONObject) {
        float[] fArr = new float[30];
        int i10 = 0;
        for (int i11 = 0; i11 < 30; i11++) {
            fArr[i11] = 0.0f;
        }
        String optString = jSONObject.optString("text");
        Intrinsics.c(optString, "node.optString(TEXT_KEY)");
        String lowerCase = optString.toLowerCase();
        Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
        String optString2 = jSONObject.optString("hint");
        Intrinsics.c(optString2, "node.optString(HINT_KEY)");
        String lowerCase2 = optString2.toLowerCase();
        Intrinsics.c(lowerCase2, "(this as java.lang.String).toLowerCase()");
        String optString3 = jSONObject.optString("classname");
        Intrinsics.c(optString3, "node.optString(CLASS_NAME_KEY)");
        String lowerCase3 = optString3.toLowerCase();
        Intrinsics.c(lowerCase3, "(this as java.lang.String).toLowerCase()");
        int optInt = jSONObject.optInt("inputtype", -1);
        String[] strArr = {lowerCase, lowerCase2};
        if (c0(new String[]{"$", "amount", "price", "total"}, strArr)) {
            fArr[0] = fArr[0] + 1.0f;
        }
        if (c0(new String[]{URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD, "pwd"}, strArr)) {
            fArr[1] = fArr[1] + 1.0f;
        }
        if (c0(new String[]{"tel", "phone"}, strArr)) {
            fArr[2] = fArr[2] + 1.0f;
        }
        if (c0(new String[]{"search"}, strArr)) {
            fArr[4] = fArr[4] + 1.0f;
        }
        if (optInt >= 0) {
            fArr[5] = fArr[5] + 1.0f;
        }
        if (optInt == 3 || optInt == 2) {
            fArr[6] = fArr[6] + 1.0f;
        }
        if (optInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
            fArr[7] = fArr[7] + 1.0f;
        }
        if (StringsKt.w1(lowerCase3, "checkbox", false)) {
            fArr[8] = fArr[8] + 1.0f;
        }
        if (c0(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
            fArr[10] = fArr[10] + 1.0f;
        }
        if (StringsKt.w1(lowerCase3, "radio", false) && StringsKt.w1(lowerCase3, "button", false)) {
            fArr[12] = fArr[12] + 1.0f;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            int length = optJSONArray.length();
            if (length > 0) {
                while (true) {
                    int i12 = i10 + 1;
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                    Intrinsics.c(jSONObject2, "childViews.getJSONObject(i)");
                    p0(fArr, g0(jSONObject2));
                    if (i12 >= length) {
                        break;
                    }
                    i10 = i12;
                }
            }
        } catch (JSONException unused) {
        }
        return fArr;
    }

    public static final synchronized void h0(C5410b c5410b, p pVar) {
        ArrayList arrayList;
        synchronized (i.class) {
            o r02 = f.r0();
            synchronized (pVar) {
                arrayList = pVar.f59132c;
                pVar.f59132c = new ArrayList();
            }
            r02.a(c5410b, arrayList);
            f.t0(r02);
        }
    }

    public static final void i(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException((i10 != i11 ? j0.f.e(i10, i11, "Both size ", " and step ", " must be greater than zero.") : C.j(i10, "size ", " must be greater than zero.")).toString());
        }
    }

    public static boolean i0(JSONArray jSONArray, JSONObject jSONObject) {
        boolean z5;
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            int length = optJSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (optJSONArray.getJSONObject(i10).optBoolean("is_interacted")) {
                        z5 = true;
                        break;
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            z5 = false;
            boolean z6 = z5;
            JSONArray jSONArray2 = new JSONArray();
            if (z5) {
                int length2 = optJSONArray.length();
                if (length2 > 0) {
                    int i12 = 0;
                    while (true) {
                        int i13 = i12 + 1;
                        jSONArray.put(optJSONArray.getJSONObject(i12));
                        if (i13 >= length2) {
                            break;
                        }
                        i12 = i13;
                    }
                }
                return z6;
            }
            int length3 = optJSONArray.length();
            if (length3 > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    JSONObject child = optJSONArray.getJSONObject(i14);
                    Intrinsics.c(child, "child");
                    if (i0(jSONArray, child)) {
                        jSONArray2.put(child);
                        z6 = true;
                    }
                    if (i15 >= length3) {
                        break;
                    }
                    i14 = i15;
                }
            }
            jSONObject.put("childviews", jSONArray2);
            return z6;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static ClassLoader j(ClassLoader classLoader) {
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader != null ? contextClassLoader : ClassLoader.getSystemClassLoader();
    }

    public static boolean j0(String str, String str2) {
        return Pattern.compile(str).matcher(str2).find();
    }

    public static final InterfaceC3475b0 k(G.j jVar, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (K5 == w6) {
            K5 = androidx.compose.runtime.d.j(Boolean.FALSE);
            c3507s.g0(K5);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
        boolean z5 = (((i10 & 14) ^ 6) > 4 && c3507s.f(jVar)) || (i10 & 6) == 4;
        Object K9 = c3507s.K();
        if (z5 || K9 == w6) {
            K9 = new C0229b(jVar, interfaceC3475b0, null, 7);
            c3507s.g0(K9);
        }
        C3474b.f(c3507s, jVar, (Function2) K9);
        return interfaceC3475b0;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.util.Map] */
    public static boolean k0(String str, String str2, String str3) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        JSONObject jSONObject = f59106d;
        String str4 = null;
        if (jSONObject == null) {
            Intrinsics.k("rules");
            throw null;
        }
        JSONObject optJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
        if (optJSONObject5 == null) {
            optJSONObject = null;
        } else {
            ?? r22 = f59103a;
            if (r22 == 0) {
                Intrinsics.k("languageInfo");
                throw null;
            }
            optJSONObject = optJSONObject5.optJSONObject((String) r22.get("ENGLISH"));
        }
        if (optJSONObject == null || (optJSONObject2 = optJSONObject.optJSONObject("rulesForEvent")) == null) {
            optJSONObject3 = null;
        } else {
            ?? r23 = f59104b;
            if (r23 == 0) {
                Intrinsics.k("eventInfo");
                throw null;
            }
            optJSONObject3 = optJSONObject2.optJSONObject((String) r23.get(str));
        }
        if (optJSONObject3 != null && (optJSONObject4 = optJSONObject3.optJSONObject("positiveRules")) != null) {
            ?? r02 = f59105c;
            if (r02 == 0) {
                Intrinsics.k("textTypeInfo");
                throw null;
            }
            str4 = optJSONObject4.optString((String) r02.get(str2));
        }
        if (str4 == null) {
            return false;
        }
        return j0(str4, str3);
    }

    public static final int l(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        InterfaceC1530b E02 = abstractC0744z.getAnnotations().E0(Xj.m.f18466q);
        if (E02 == null) {
            return 0;
        }
        Ek.g gVar = (Ek.g) y.o(Xj.n.f18478d, E02.a());
        Intrinsics.b(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((Ek.k) gVar).f4298a).intValue();
    }

    public static final ArrayList m(ArrayList arrayList, Collection oldValueParameters, InterfaceC1201t interfaceC1201t) {
        int collectionSizeOrDefault;
        Intrinsics.d(oldValueParameters, "oldValueParameters");
        arrayList.size();
        oldValueParameters.size();
        ArrayList O02 = CollectionsKt.O0(arrayList, oldValueParameters);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(O02, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = O02.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AbstractC0744z abstractC0744z = (AbstractC0744z) pair.f50799a;
            S s6 = (S) pair.f50800b;
            int i10 = s6.f42811f;
            InterfaceC1536h annotations = s6.getAnnotations();
            C5435f name = s6.getName();
            Intrinsics.c(name, "oldParameter.name");
            boolean e32 = s6.e3();
            boolean z5 = s6.f42813h;
            boolean z6 = s6.f42814i;
            AbstractC0744z f6 = s6.f42815j != null ? Gk.e.j(interfaceC1201t).i().f(abstractC0744z) : null;
            InterfaceC1170N b7 = s6.b();
            Intrinsics.c(b7, "oldParameter.source");
            arrayList2.add(new S(interfaceC1201t, null, i10, annotations, name, abstractC0744z, e32, z5, z6, f6, b7));
        }
        return arrayList2;
    }

    public static final F n(Xj.h hVar, InterfaceC1536h interfaceC1536h, AbstractC0744z abstractC0744z, List contextReceiverTypes, List parameterTypes, AbstractC0744z abstractC0744z2, boolean z5) {
        int collectionSizeOrDefault;
        InterfaceC1186e j10;
        Intrinsics.d(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.d(parameterTypes, "parameterTypes");
        ArrayList arrayList = new ArrayList(contextReceiverTypes.size() + parameterTypes.size() + (abstractC0744z != null ? 1 : 0) + 1);
        List list = contextReceiverTypes;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Ol.l.m((AbstractC0744z) it.next()));
        }
        arrayList.addAll(arrayList2);
        A0.c(arrayList, abstractC0744z != null ? Ol.l.m(abstractC0744z) : null);
        int i10 = 0;
        for (Object obj : parameterTypes) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(Ol.l.m((AbstractC0744z) obj));
            i10 = i11;
        }
        arrayList.add(Ol.l.m(abstractC0744z2));
        int size = contextReceiverTypes.size() + parameterTypes.size() + (abstractC0744z == null ? 0 : 1);
        if (z5) {
            j10 = hVar.u(size);
        } else {
            C5435f c5435f = Xj.n.f18475a;
            j10 = hVar.j("Function" + size);
        }
        InterfaceC1536h interfaceC1536h2 = C1535g.f23178a;
        if (abstractC0744z != null) {
            C5432c c5432c = Xj.m.f18465p;
            if (!interfaceC1536h.y0(c5432c)) {
                List annotations = CollectionsKt.i0(interfaceC1536h, new C1538j(hVar, c5432c, t.f50853a));
                Intrinsics.d(annotations, "annotations");
                interfaceC1536h = annotations.isEmpty() ? interfaceC1536h2 : new C1537i(0, annotations);
            }
        }
        if (!contextReceiverTypes.isEmpty()) {
            int size2 = contextReceiverTypes.size();
            C5432c c5432c2 = Xj.m.f18466q;
            if (!interfaceC1536h.y0(c5432c2)) {
                List annotations2 = CollectionsKt.i0(interfaceC1536h, new C1538j(hVar, c5432c2, z.m(new Pair(Xj.n.f18478d, new Ek.k(size2)))));
                Intrinsics.d(annotations2, "annotations");
                if (!annotations2.isEmpty()) {
                    interfaceC1536h2 = new C1537i(0, annotations2);
                }
                interfaceC1536h = interfaceC1536h2;
            }
        }
        return Qk.C.b(AbstractC0722c.x(interfaceC1536h), j10, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n0(pi.C4595f r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof pi.C4597h
            if (r0 == 0) goto L13
            r0 = r5
            pi.h r0 = (pi.C4597h) r0
            int r1 = r0.f54019l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54019l = r1
            goto L18
        L13:
            pi.h r0 = new pi.h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f54018k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f54019l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            pi.f r4 = r0.f54017j
            kotlin.ResultKt.a(r5)
            goto L49
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.a(r5)
            Ci.c r5 = r4.d()
            io.ktor.utils.io.t r5 = r5.c()
            r0.f54017j = r4
            r0.f54019l = r3
            java.lang.Object r5 = io.ktor.utils.io.J.m(r5, r0)
            if (r5 != r1) goto L49
            return r1
        L49:
            pl.i r5 = (pl.InterfaceC4609i) r5
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r5, r0)
            r0 = -1
            byte[] r5 = pl.AbstractC4611k.e(r5, r0)
            pi.i r0 = new pi.i
            oi.b r1 = r4.f54013a
            Bi.b r2 = r4.c()
            Ci.c r4 = r4.d()
            r0.<init>(r1, r2, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: za.i.n0(pi.f, Cj.c):java.lang.Object");
    }

    public static final L o(InterfaceC1186e from, InterfaceC1186e to) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Intrinsics.d(from, "from");
        Intrinsics.d(to, "to");
        from.o().size();
        to.o().size();
        List o3 = from.o();
        Intrinsics.c(o3, "from.declaredTypeParameters");
        List list = o3;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1173Q) it.next()).v());
        }
        List o10 = to.o();
        Intrinsics.c(o10, "to.declaredTypeParameters");
        List list2 = o10;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            F m = ((InterfaceC1173Q) it2.next()).m();
            Intrinsics.c(m, "it.defaultType");
            arrayList2.add(Ol.l.m(m));
        }
        return new L(1, y.x(CollectionsKt.O0(arrayList, arrayList2)));
    }

    public static final n0 p(InterfaceC0849e interfaceC0849e, List arguments, boolean z5, List annotations) {
        InterfaceC1188g descriptor;
        M m;
        int collectionSizeOrDefault;
        U k10;
        Intrinsics.d(interfaceC0849e, "<this>");
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(annotations, "annotations");
        Uj.B b7 = interfaceC0849e instanceof Uj.B ? (Uj.B) interfaceC0849e : null;
        if (b7 == null || (descriptor = b7.getDescriptor()) == null) {
            throw new r0("Cannot create type for an unsupported classifier: " + interfaceC0849e + " (" + interfaceC0849e.getClass() + ')');
        }
        Q v10 = descriptor.v();
        Intrinsics.c(v10, "descriptor.typeConstructor");
        List parameters = v10.getParameters();
        Intrinsics.c(parameters, "typeConstructor.parameters");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            M.f12994b.getClass();
            m = M.f12995c;
        } else {
            M.f12994b.getClass();
            m = M.f12995c;
        }
        List parameters2 = v10.getParameters();
        Intrinsics.c(parameters2, "typeConstructor.parameters");
        List list = arguments;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Rj.B b8 = (Rj.B) obj;
            n0 n0Var = (n0) b8.f14557b;
            AbstractC0744z abstractC0744z = n0Var != null ? n0Var.f16355a : null;
            Rj.C c2 = b8.f14556a;
            int i12 = c2 == null ? -1 : Sj.c.f15107a[c2.ordinal()];
            if (i12 == -1) {
                Object obj2 = parameters2.get(i10);
                Intrinsics.c(obj2, "parameters[index]");
                k10 = new K((InterfaceC1173Q) obj2);
            } else if (i12 == 1) {
                Intrinsics.checkNotNull(abstractC0744z);
                k10 = new V(1, abstractC0744z);
            } else if (i12 == 2) {
                Intrinsics.checkNotNull(abstractC0744z);
                k10 = new V(2, abstractC0744z);
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Intrinsics.checkNotNull(abstractC0744z);
                k10 = new V(3, abstractC0744z);
            }
            arrayList.add(k10);
            i10 = i11;
        }
        return new n0(Qk.C.c(m, v10, arrayList, z5), null);
    }

    public static void p0(float[] fArr, float[] fArr2) {
        int length = fArr.length - 1;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            fArr[i10] = fArr[i10] + fArr2[i10];
            if (i11 > length) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public static boolean q(Object obj, Object obj2) {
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
                int nextInt = ((x) it).nextInt();
                if (!q(objArr[nextInt], objArr2[nextInt])) {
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
                int nextInt2 = ((x) it2).nextInt();
                if (!q(list.get(nextInt2), list2.get(nextInt2))) {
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
            if (!map2.containsKey(entry.getKey()) || !q(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static final CardScheme q0(String str) {
        Intrinsics.d(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        String obj = StringsKt.g2(new Regex("[ -_]").d(lowerCase, "")).toString();
        switch (obj.hashCode()) {
            case -2106302000:
                if (!obj.equals("chinaunionpay")) {
                    return null;
                }
                return CardScheme.UNION_PAY;
            case -2038717326:
                if (obj.equals(PaymentMethod.MASTERCARD_BRAND)) {
                    return CardScheme.MASTERCARD;
                }
                return null;
            case -2023486861:
                if (!obj.equals("dinersclub")) {
                    return null;
                }
                return CardScheme.DINERS_CLUB;
            case -1331704771:
                if (!obj.equals("diners")) {
                    return null;
                }
                return CardScheme.DINERS_CLUB;
            case -1166973566:
                if (obj.equals("jaywan")) {
                    return CardScheme.JAYWAN;
                }
                return null;
            case -885176496:
                if (!obj.equals("americanexpress")) {
                    return null;
                }
                return CardScheme.AMERICAN_EXPRESS;
            case -561831805:
                if (!obj.equals("mastercardmada")) {
                    return null;
                }
                return CardScheme.MADA;
            case -296504455:
                if (!obj.equals("unionpay")) {
                    return null;
                }
                return CardScheme.UNION_PAY;
            case 105033:
                if (obj.equals("jcb")) {
                    return CardScheme.JCB;
                }
                return null;
            case 116014:
                if (!obj.equals("upi")) {
                    return null;
                }
                return CardScheme.UNION_PAY;
            case 2997727:
                if (!obj.equals(PaymentMethod.AMERICAN_EXPRESS_BRAND)) {
                    return null;
                }
                return CardScheme.AMERICAN_EXPRESS;
            case 3343633:
                if (!obj.equals("mada")) {
                    return null;
                }
                return CardScheme.MADA;
            case 3619905:
                if (obj.equals(PaymentMethod.VISA_BRAND)) {
                    return CardScheme.VISA;
                }
                return null;
            case 182304182:
                if (obj.equals("cartesbancaires")) {
                    return CardScheme.CARTES_BANCAIRES;
                }
                return null;
            case 273184745:
                if (obj.equals("discover")) {
                    return CardScheme.DISCOVER;
                }
                return null;
            case 827497775:
                if (obj.equals("maestro")) {
                    return CardScheme.MASTERCARD;
                }
                return null;
            case 917518075:
                if (!obj.equals("dinersclubinternational")) {
                    return null;
                }
                return CardScheme.DINERS_CLUB;
            case 1577072850:
                if (!obj.equals("visamada")) {
                    return null;
                }
                return CardScheme.MADA;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object r(java.util.ArrayList r11, io.ktor.utils.io.InterfaceC3796t r12, Qi.a r13, java.nio.charset.Charset r14, Cj.c r15) {
        /*
            boolean r0 = r15 instanceof Ji.e
            if (r0 == 0) goto L13
            r0 = r15
            Ji.e r0 = (Ji.e) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            Ji.e r0 = new Ji.e
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f8546l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            Qi.a r13 = r0.f8545k
            io.ktor.utils.io.t r12 = r0.f8544j
            kotlin.ResultKt.a(r15)
            goto L5d
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            kotlin.ResultKt.a(r15)
            S4.j r6 = new S4.j
            r15 = 2
            r6.<init>(r15, r11)
            Ji.d r5 = new Ji.d
            r10 = 0
            r9 = r12
            r8 = r13
            r7 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            Ji.f r11 = new Ji.f
            r12 = 0
            r11.<init>(r9, r4, r12)
            r0.f8544j = r9
            r0.f8545k = r8
            r0.m = r3
            java.lang.Object r15 = gl.a0.o(r5, r11, r0)
            if (r15 != r1) goto L5b
            return r1
        L5b:
            r13 = r8
            r12 = r9
        L5d:
            if (r15 != 0) goto L8c
            boolean r11 = r12.e()
            if (r11 != 0) goto L66
            return r12
        L66:
            Rj.y r11 = r13.f12949b
            if (r11 == 0) goto L73
            boolean r11 = r11.a()
            if (r11 != r3) goto L73
            Ii.b r11 = Ii.b.f8125a
            return r11
        L73:
            Ji.a r11 = new Ji.a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "No suitable converter found for "
            r12.<init>(r14)
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "message"
            kotlin.jvm.internal.Intrinsics.d(r12, r13)
            r11.<init>(r12, r4)
            throw r11
        L8c:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: za.i.r(java.util.ArrayList, io.ktor.utils.io.t, Qi.a, java.nio.charset.Charset, Cj.c):java.lang.Object");
    }

    public static final String r0(CardScheme cardScheme) {
        Intrinsics.d(cardScheme, "<this>");
        switch (AbstractC3286a.f44642a[cardScheme.ordinal()]) {
            case 1:
                return "american_express";
            case 2:
                return "cartes_bancaires";
            case 3:
                return "diners_club_international";
            case 4:
                return "discover";
            case 5:
                return "jaywan";
            case 6:
                return "jcb";
            case 7:
                return "mada";
            case 8:
                return "maestro";
            case 9:
                return PaymentMethod.MASTERCARD_BRAND;
            case 10:
                return "upi";
            case 11:
                return PaymentMethod.VISA_BRAND;
            case 12:
                return SystemUtils.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static boolean s(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = R1.W.f13115a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        R1.V a2 = R1.V.a(view);
        WeakReference weakReference2 = a2.f13114c;
        if (weakReference2 == null || weakReference2.get() != keyEvent) {
            a2.f13114c = new WeakReference(keyEvent);
            if (a2.f13113b == null) {
                a2.f13113b = new SparseArray();
            }
            SparseArray sparseArray = a2.f13113b;
            if (keyEvent.getAction() != 1 || (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                sparseArray.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
            }
            if (weakReference != null) {
                View view2 = (View) weakReference.get();
                if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                    return true;
                }
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x00fc, code lost:
    
        if ((r1 >= 28 ? false : R1.V.a(r8).b(r8, r10)) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean t(R1.InterfaceC0767l r7, android.view.View r8, android.view.Window.Callback r9, android.view.KeyEvent r10) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za.i.t(R1.l, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    public static final C5435f u(AbstractC0744z abstractC0744z) {
        String str;
        InterfaceC1530b E02 = abstractC0744z.getAnnotations().E0(Xj.m.f18467r);
        if (E02 != null) {
            Object s02 = CollectionsKt.s0(E02.a().values());
            w wVar = s02 instanceof w ? (w) s02 : null;
            if (wVar != null && (str = (String) wVar.f4298a) != null) {
                if (!C5435f.f(str)) {
                    str = null;
                }
                if (str != null) {
                    return C5435f.e(str);
                }
            }
        }
        return null;
    }

    public static void u0(JSONObject jSONObject, StringBuilder sb2, StringBuilder sb3) {
        int length;
        String optString = jSONObject.optString("text", "");
        Intrinsics.c(optString, "view.optString(TEXT_KEY, \"\")");
        String lowerCase = optString.toLowerCase();
        Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
        String optString2 = jSONObject.optString("hint", "");
        Intrinsics.c(optString2, "view.optString(HINT_KEY, \"\")");
        String lowerCase2 = optString2.toLowerCase();
        Intrinsics.c(lowerCase2, "(this as java.lang.String).toLowerCase()");
        if (lowerCase.length() > 0) {
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        if (lowerCase2.length() > 0) {
            sb3.append(lowerCase2);
            sb3.append(" ");
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
        if (optJSONArray == null || (length = optJSONArray.length()) <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            try {
                JSONObject currentChildView = optJSONArray.getJSONObject(i10);
                Intrinsics.c(currentChildView, "currentChildView");
                u0(currentChildView, sb2, sb3);
            } catch (JSONException unused) {
            }
            if (i11 >= length) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public static ai.t v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return new ai.t((String) obj, (Map) obj2);
    }

    public static List v0(Throwable th2) {
        if (th2 instanceof bh.h) {
            bh.h hVar = (bh.h) th2;
            return CollectionsKt.listOf(hVar.f23142a, hVar.f23143b, hVar.f23144c);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static X w(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        return new X((C1646r0) obj);
    }

    public static boolean w0(byte b7) {
        return b7 > -65;
    }

    public static D0 x(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        return new D0(longValue, ((Long) obj2).longValue());
    }

    public static ii.j y(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        return new ii.j(booleanValue, booleanValue2, (Map) obj3);
    }

    public static ji.t z(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        return new ji.t(longValue, ((Long) obj2).longValue());
    }

    public abstract int B(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int F();

    public abstract int H();

    public abstract int J();

    public abstract Object K(Continuation continuation);

    public abstract int L();

    public abstract int M(View view);

    public abstract int N(CoordinatorLayout coordinatorLayout);

    public abstract int Q();

    public abstract boolean V(float f6);

    public abstract boolean X(View view);

    public abstract boolean Z(float f6, float f10);

    public abstract int g(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float h(int i10);

    public abstract Object l0(Uri uri, InputEvent inputEvent, Continuation continuation);

    public abstract Object m0(Uri uri, Continuation continuation);

    public abstract boolean o0(View view, float f6);

    public abstract void s0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10);

    public abstract void t0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11);
}

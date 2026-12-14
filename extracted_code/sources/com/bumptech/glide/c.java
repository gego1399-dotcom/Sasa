package com.bumptech.glide;

import A.AbstractC0032a;
import A0.C0070n;
import A0.M;
import B.C0124a;
import B.F;
import B5.b0;
import Bk.B;
import E6.v;
import G0.C0397f;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.E;
import I.g0;
import I.i0;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import Rj.z;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import Uj.r0;
import V3.N;
import V3.O;
import V3.P;
import a1.AbstractC1115o;
import a1.C1108h;
import aa.C1138d;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.f0;
import androidx.lifecycle.n0;
import androidx.recyclerview.widget.LinearLayoutManager;
import ci.C1633k0;
import ci.K;
import com.checkout.address.model.State;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.firebase.messaging.C2634d;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.talabat.R;
import d1.L;
import d9.AbstractC2870b;
import e0.AbstractC3100d1;
import e0.AbstractC3106f1;
import g0.AbstractC3328c;
import gi.C3384G;
import gi.EnumC3382E;
import gl.l0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import h1.AbstractC3533l;
import i1.w;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.x;
import kotlin.text.StringsKt;
import nk.I;
import o1.C4475l;
import ok.C4536a;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONException;
import org.json.JSONObject;
import q1.AbstractC4629a;
import q1.q;
import q1.s;
import r2.AbstractC4687a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import z9.C5405b;
import z9.InterfaceC5404a;
import z9.InterfaceC5406c;
import zk.C5435f;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Wf.a f25485a;

    /* renamed from: b, reason: collision with root package name */
    public static C0397f f25486b;

    public static String A(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.h(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon package", e10);
            return null;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon package", e11);
            return null;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon package", e12);
            return null;
        }
    }

    public static int B(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.o(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e10);
            return -1;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e11);
            return -1;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e12);
            return -1;
        }
    }

    public static Uri C(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.p(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon uri", e10);
            return null;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon uri", e11);
            return null;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon uri", e12);
            return null;
        }
    }

    public static boolean D() {
        return ProcessLifecycleOwner.f21678i.f21684f.f21754d.compareTo(EnumC1343q.f21743d) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean E(android.view.View r8) {
        /*
            boolean r0 = r8 instanceof android.widget.TextView
            r1 = 0
            if (r0 == 0) goto Lb5
            android.widget.TextView r8 = (android.widget.TextView) r8
            int r0 = r8.getInputType()
            r2 = 128(0x80, float:1.794E-43)
            r3 = 1
            if (r0 != r2) goto L12
            r0 = r3
            goto L18
        L12:
            android.text.method.TransformationMethod r0 = r8.getTransformationMethod()
            boolean r0 = r0 instanceof android.text.method.PasswordTransformationMethod
        L18:
            if (r0 != 0) goto Lb4
            java.lang.String r0 = Da.g.i(r8)
            kotlin.text.Regex r2 = new kotlin.text.Regex
            java.lang.String r4 = "\\s"
            r2.<init>(r4)
            java.lang.String r4 = ""
            java.lang.String r0 = r2.d(r0, r4)
            int r2 = r0.length()
            r4 = 12
            if (r2 < r4) goto L49
            r4 = 19
            if (r2 <= r4) goto L38
            goto L49
        L38:
            int r2 = r2 - r3
            if (r2 < 0) goto L62
            r4 = r1
            r5 = r4
        L3d:
            int r6 = r2 + (-1)
            char r2 = r0.charAt(r2)
            boolean r7 = java.lang.Character.isDigit(r2)
            if (r7 != 0) goto L4b
        L49:
            r0 = r1
            goto L68
        L4b:
            int r2 = androidx.room.I.S0(r2)
            if (r4 == 0) goto L5a
            int r2 = r2 * 2
            r7 = 9
            if (r2 <= r7) goto L5a
            int r2 = r2 % 10
            int r2 = r2 + r3
        L5a:
            int r5 = r5 + r2
            r4 = r4 ^ 1
            if (r6 >= 0) goto L60
            goto L63
        L60:
            r2 = r6
            goto L3d
        L62:
            r5 = r1
        L63:
            int r5 = r5 % 10
            if (r5 != 0) goto L49
            r0 = r3
        L68:
            if (r0 != 0) goto Lb4
            int r0 = r8.getInputType()
            r2 = 96
            if (r0 != r2) goto L74
            r0 = r3
            goto L75
        L74:
            r0 = r1
        L75:
            if (r0 != 0) goto Lb4
            int r0 = r8.getInputType()
            r2 = 112(0x70, float:1.57E-43)
            if (r0 != r2) goto L81
            r0 = r3
            goto L82
        L81:
            r0 = r1
        L82:
            if (r0 != 0) goto Lb4
            int r0 = r8.getInputType()
            r2 = 3
            if (r0 != r2) goto L8d
            r0 = r3
            goto L8e
        L8d:
            r0 = r1
        L8e:
            if (r0 != 0) goto Lb4
            int r0 = r8.getInputType()
            r2 = 32
            if (r0 != r2) goto L9a
            r8 = r3
            goto Lb0
        L9a:
            java.lang.String r8 = Da.g.i(r8)
            int r0 = r8.length()
            if (r0 != 0) goto La6
            r8 = r1
            goto Lb0
        La6:
            java.util.regex.Pattern r0 = android.util.Patterns.EMAIL_ADDRESS
            java.util.regex.Matcher r8 = r0.matcher(r8)
            boolean r8 = r8.matches()
        Lb0:
            if (r8 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r1
        Lb4:
            return r3
        Lb5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.E(android.view.View):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0329  */
    /* JADX WARN: Type inference failed for: r10v7, types: [na.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void F(V2.r r49, com.checkout.risk.z r50, java.lang.Double r51, java.lang.Double r52, java.lang.Double r53, java.lang.Double r54, java.lang.String r55, java.lang.String r56, com.checkout.risk.D r57, int r58) {
        /*
            Method dump skipped, instructions count: 1171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.F(V2.r, com.checkout.risk.z, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.String, java.lang.String, com.checkout.risk.D, int):void");
    }

    public static void G() {
        SharedPreferences sharedPreferences = Fa.h.f5091a;
        ConcurrentHashMap purchaseDetailsMap = Fa.f.f5068w;
        ConcurrentHashMap skuDetailsMap = Fa.f.f5069x;
        Intrinsics.d(purchaseDetailsMap, "purchaseDetailsMap");
        Intrinsics.d(skuDetailsMap, "skuDetailsMap");
        Fa.h.a();
        CopyOnWriteArraySet copyOnWriteArraySet = Fa.h.f5092b;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        for (Map.Entry entry : y.y(purchaseDetailsMap).entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject = (JSONObject) entry.getValue();
            try {
                if (jSONObject.has("purchaseToken")) {
                    String string = jSONObject.getString("purchaseToken");
                    if (Fa.h.f5093c.containsKey(string)) {
                        purchaseDetailsMap.remove(str);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((Object) string);
                        sb2.append(';');
                        sb2.append(currentTimeMillis);
                        copyOnWriteArraySet.add(sb2.toString());
                    }
                }
            } catch (Exception unused) {
            }
        }
        SharedPreferences sharedPreferences2 = Fa.h.f5091a;
        if (sharedPreferences2 == null) {
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        sharedPreferences2.edit().putStringSet("PURCHASE_DETAILS_SET", copyOnWriteArraySet).apply();
        HashMap hashMap = new HashMap(purchaseDetailsMap);
        long currentTimeMillis2 = System.currentTimeMillis() / 1000;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            String str2 = (String) entry2.getKey();
            JSONObject jSONObject2 = (JSONObject) entry2.getValue();
            JSONObject jSONObject3 = (JSONObject) skuDetailsMap.get(str2);
            if (jSONObject2 != null && jSONObject2.has("purchaseTime")) {
                try {
                    if (currentTimeMillis2 - (jSONObject2.getLong("purchaseTime") / 1000) <= 86400 && jSONObject3 != null) {
                        String jSONObject4 = jSONObject2.toString();
                        Intrinsics.c(jSONObject4, "purchaseDetail.toString()");
                        String jSONObject5 = jSONObject3.toString();
                        Intrinsics.c(jSONObject5, "skuDetail.toString()");
                        linkedHashMap.put(jSONObject4, jSONObject5);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            String str3 = (String) entry3.getKey();
            String str4 = (String) entry3.getValue();
            if (str3 != null && str4 != null) {
                Ha.g.a(str3, str4, false);
            }
        }
        Fa.f.f5068w.clear();
    }

    public static final O H(Function1 optionsBuilder) {
        Intrinsics.d(optionsBuilder, "optionsBuilder");
        P p10 = new P();
        optionsBuilder.invoke(p10);
        boolean z5 = p10.f16615b;
        N n = p10.f16614a;
        n.f16600a = z5;
        n.f16601b = p10.f16616c;
        int i10 = p10.f16617d;
        boolean z6 = p10.f16618e;
        boolean z10 = p10.f16619f;
        n.f16602c = i10;
        n.f16603d = z6;
        n.f16604e = z10;
        return new O(n.f16600a, n.f16601b, n.f16602c, n.f16603d, n.f16604e, n.f16605f, n.f16606g);
    }

    public static final String I(C5435f c5435f) {
        Intrinsics.d(c5435f, "<this>");
        String b7 = c5435f.b();
        Intrinsics.c(b7, "asString()");
        if (!B.f2080a.contains(b7)) {
            for (int i10 = 0; i10 < b7.length(); i10++) {
                char charAt = b7.charAt(i10);
                if (Character.isLetterOrDigit(charAt) || charAt == '_') {
                }
            }
            String b8 = c5435f.b();
            Intrinsics.c(b8, "asString()");
            return b8;
        }
        StringBuilder sb2 = new StringBuilder();
        String b10 = c5435f.b();
        Intrinsics.c(b10, "asString()");
        sb2.append("`".concat(b10));
        sb2.append('`');
        return sb2.toString();
    }

    public static final String J(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5435f c5435f = (C5435f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(I(c5435f));
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static final String K(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.d(lowerRendered, "lowerRendered");
        Intrinsics.d(lowerPrefix, "lowerPrefix");
        Intrinsics.d(upperRendered, "upperRendered");
        Intrinsics.d(upperPrefix, "upperPrefix");
        Intrinsics.d(foldedPrefix, "foldedPrefix");
        if (!kotlin.text.p.m1(lowerRendered, lowerPrefix, false) || !kotlin.text.p.m1(upperRendered, upperPrefix, false)) {
            return null;
        }
        String substring = lowerRendered.substring(lowerPrefix.length());
        Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
        String substring2 = upperRendered.substring(upperPrefix.length());
        Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
        String concat = foldedPrefix.concat(substring);
        if (Intrinsics.areEqual(substring, substring2)) {
            return concat;
        }
        if (!Q(substring, substring2)) {
            return null;
        }
        return concat + '!';
    }

    public static final void L(Context context) {
        Class<?> cls;
        Fa.f fVar;
        try {
            cls = Class.forName("com.android.billingclient.api.Purchase");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return;
        }
        synchronized (Fa.f.f5065s) {
            AtomicBoolean atomicBoolean = Fa.f.f5066t;
            if (atomicBoolean.get()) {
                fVar = Fa.f.u;
            } else {
                v.r(context);
                atomicBoolean.set(true);
                fVar = Fa.f.u;
            }
        }
        if (fVar != null && Fa.f.f5067v.get()) {
            Fa.h.a();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = Fa.h.f5091a;
            if (sharedPreferences == null) {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
            long j10 = sharedPreferences.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
            if (j10 == 0 || currentTimeMillis - j10 >= RemoteMessageConst.DEFAULT_TTL) {
                SharedPreferences sharedPreferences2 = Fa.h.f5091a;
                if (sharedPreferences2 == null) {
                    Intrinsics.k("sharedPreferences");
                    throw null;
                }
                sharedPreferences2.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", currentTimeMillis).apply();
                Aa.c cVar = new Aa.c(8, fVar, new Fa.b(2));
                Class cls2 = fVar.f5078i;
                Vb.c.I(fVar.f5072c, fVar.f5071b, fVar.f5083p, "inapp", Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new F4.c(fVar, cVar, 1)));
                return;
            }
            Fa.b bVar = new Fa.b(3);
            Object I10 = Vb.c.I(fVar.f5073d, Vb.c.I(fVar.f5072c, fVar.f5071b, fVar.f5079j, "inapp"), fVar.f5080k, new Object[0]);
            List list = I10 instanceof List ? (List) I10 : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object I11 = Vb.c.I(fVar.f5074e, it.next(), fVar.f5081l, new Object[0]);
                    String str = I11 instanceof String ? (String) I11 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("productId")) {
                            String skuID = jSONObject.getString("productId");
                            arrayList.add(skuID);
                            ConcurrentHashMap concurrentHashMap = Fa.f.f5068w;
                            Intrinsics.c(skuID, "skuID");
                            concurrentHashMap.put(skuID, jSONObject);
                        }
                    }
                }
                fVar.a(arrayList, bVar);
            } catch (JSONException unused2) {
            }
        }
    }

    public static C4536a M(int i10, boolean z5, I i11, int i12) {
        boolean z6 = (i12 & 1) != 0 ? false : z5;
        boolean z10 = (i12 & 2) == 0;
        if ((i12 & 4) != 0) {
            i11 = null;
        }
        AbstractC3533l.p(i10, "<this>");
        return new C4536a(i10, z10, z6, i11 != null ? kotlin.collections.o.i(i11) : null, 34);
    }

    public static byte[] N(C2634d c2634d) {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, Math.max(128, Integer.highestOneBit(0) * 2));
        int i10 = 0;
        while (i10 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i10);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i11 = 0;
            while (i11 < min2) {
                int read = c2634d.read(bArr, i11, min2 - i11);
                if (read == -1) {
                    return j(arrayDeque, i10);
                }
                i11 += read;
                i10 += read;
            }
            long j10 = min * (min < 4096 ? 4 : 2);
            min = j10 > 2147483647L ? Integer.MAX_VALUE : j10 < -2147483648L ? LinearLayoutManager.INVALID_OFFSET : (int) j10;
        }
        if (c2634d.read() == -1) {
            return j(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static final ExtractedText O(w wVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = wVar.f46637a.f41673b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j10 = wVar.f46638b;
        extractedText.selectionStart = L.f(j10);
        extractedText.selectionEnd = L.e(j10);
        extractedText.flags = !StringsKt.x1(wVar.f46637a.f41673b, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final Class P(String fqName, ClassLoader classLoader) {
        Intrinsics.d(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final boolean Q(String lower, String upper) {
        Intrinsics.d(lower, "lower");
        Intrinsics.d(upper, "upper");
        if (Intrinsics.areEqual(lower, kotlin.text.p.k1(upper, "?", ""))) {
            return true;
        }
        if (kotlin.text.p.d1(upper, "?", false) && Intrinsics.areEqual(lower.concat("?"), upper)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(lower);
        sb2.append(")?");
        return Intrinsics.areEqual(sb2.toString(), upper);
    }

    public static ArrayList R(Throwable th2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th2.toString());
        arrayList.add(th2.getClass().getSimpleName());
        arrayList.add("Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
        return arrayList;
    }

    public static List S(Throwable th2) {
        if (th2 instanceof ab.f) {
            ab.f fVar = (ab.f) th2;
            return CollectionsKt.listOf(fVar.f19902a, fVar.f19903b, null);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
    }

    public static List T(Throwable th2) {
        if (th2 instanceof ei.d) {
            ei.d dVar = (ei.d) th2;
            return CollectionsKt.listOf(dVar.f44131a, dVar.f44132b, null);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static final void a(DesignTokens designTokens, W9.p pVar, Function0 onClick, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-461354038);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(onClick) ? 256 : 128;
        }
        int i12 = i11 | 3072;
        if (c3507s.N(i12 & 1, (i12 & 1171) != 1170)) {
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r e10 = androidx.compose.foundation.a.e(androidx.compose.ui.platform.a.a(c4834o, "rm_get_to_know_us_sheet"), null, new C1108h(0), onClick, 11);
            i0 a2 = g0.a(AbstractC0467j.g(4), C4822c.f54981k, c3507s, 54);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, e10);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d7 = q.d(c0876k, c3507s, a2, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s, hashCode, d7);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            K0.c.c(Ol.d.G(R.drawable.cko_ic_info, c3507s, 0), null, androidx.compose.foundation.layout.c.g(c4834o, 16), null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(M.d(Utils.INSTANCE.secondaryColor(designTokens)), 5), c3507s, 432, 56);
            Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
            c3507s.p(true);
            interfaceC4837r2 = c4834o;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(designTokens, pVar, onClick, interfaceC4837r2, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0359  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(O8.a r51, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r52, G9.b r53, java.lang.String r54, java.util.List r55, Q9.a r56, boolean r57, boolean r58, int r59, kotlin.jvm.functions.Function0 r60, kotlin.jvm.functions.Function2 r61, kotlin.jvm.functions.Function1 r62, kotlin.jvm.functions.Function0 r63, h0.InterfaceC3500o r64, int r65, int r66) {
        /*
            Method dump skipped, instructions count: 1127
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.b(O8.a, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens, G9.b, java.lang.String, java.util.List, Q9.a, boolean, boolean, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, h0.o, int, int):void");
    }

    public static final void c(DiComponent di2, Function0 goToChallengeView, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(di2, "di");
        Intrinsics.d(goToChallengeView, "goToChallengeView");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2009323753);
        int i11 = i10 | (c3507s.f(di2) ? 4 : 2) | (c3507s.h(goToChallengeView) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            InterfaceC5404a authInfoRepository = di2.authInfoRepository();
            C5405b c5405b = (C5405b) authInfoRepository;
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(c5405b.f59066b, c3507s, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(c5405b.f59068d, c3507s, 0);
            InterfaceC5406c challengeRepository = di2.challengeRepository();
            String str = "OTPViewModel_" + b7.getValue() + "_" + b8.getValue();
            int i12 = i11 & 14;
            boolean h6 = c3507s.h(challengeRepository) | (i12 == 4) | c3507s.h(authInfoRepository);
            Object K5 = c3507s.K();
            Object obj = C3498n.f45850a;
            if (h6 || K5 == obj) {
                K5 = new C0124a(challengeRepository, di2, authInfoRepository, 4);
                c3507s.g0(K5);
            }
            Function1 function1 = (Function1) K5;
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            x xVar = kotlin.jvm.internal.w.f50902a;
            InterfaceC0848d b10 = xVar.b(H9.l.class);
            ai.n nVar = new ai.n(4);
            nVar.a(xVar.b(H9.l.class), function1);
            f0 i13 = AbstractC4629a.i(b10, a2, str, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            c3507s = c3507s;
            final H9.l lVar = (H9.l) i13;
            InterfaceC3475b0 b11 = AbstractC4687a.b(lVar.f6280L, c3507s);
            boolean z5 = i12 == 4;
            Object K9 = c3507s.K();
            if (z5 || K9 == obj) {
                K9 = K0.c.Q(di2.styleProvider());
                c3507s.g0(K9);
            }
            G9.b bVar = (G9.b) K9;
            boolean h10 = c3507s.h(lVar);
            Object K10 = c3507s.K();
            if (h10 || K10 == obj) {
                K10 = new S7.f(lVar, null, 18);
                c3507s.g0(K10);
            }
            C3474b.f(c3507s, lVar, (Function2) K10);
            boolean h11 = c3507s.h(lVar);
            Object K11 = c3507s.K();
            if (h11 || K11 == obj) {
                final int i14 = 0;
                K11 = new Function1() { // from class: H9.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Object value;
                        G9.g gVar;
                        ArrayList arrayList;
                        switch (i14) {
                            case 0:
                                h0.I DisposableEffect = (h0.I) obj2;
                                Intrinsics.d(DisposableEffect, "$this$DisposableEffect");
                                return new k(0, lVar);
                            default:
                                String clipboardText = (String) obj2;
                                Intrinsics.d(clipboardText, "clipboardText");
                                l lVar2 = lVar;
                                l0 l0Var = lVar2.f6279K;
                                boolean z6 = false;
                                if (!((G9.g) l0Var.getValue()).f5706b) {
                                    StringBuilder sb2 = new StringBuilder();
                                    int length = clipboardText.length();
                                    for (int i15 = 0; i15 < length; i15++) {
                                        char charAt = clipboardText.charAt(i15);
                                        if (Character.isDigit(charAt)) {
                                            sb2.append(charAt);
                                        }
                                    }
                                    String sb3 = sb2.toString();
                                    if (sb3.length() == ((G9.g) l0Var.getValue()).f5705a.size()) {
                                        do {
                                            value = l0Var.getValue();
                                            gVar = (G9.g) value;
                                            arrayList = new ArrayList(sb3.length());
                                            for (int i16 = 0; i16 < sb3.length(); i16++) {
                                                arrayList.add(Integer.valueOf(androidx.room.I.S0(sb3.charAt(i16))));
                                            }
                                        } while (!l0Var.h(value, G9.g.a(gVar, arrayList, false, null, 0, 10)));
                                        lVar2.x();
                                        z6 = true;
                                    }
                                }
                                return Boolean.valueOf(z6);
                        }
                    }
                };
                c3507s.g0(K11);
            }
            C3474b.d(lVar, (Function1) K11, c3507s);
            O8.a resourceProvider = di2.resourceProvider();
            DesignTokens designTokens = di2.designTokens();
            String str2 = (String) b7.getValue();
            List list = ((G9.g) b11.getValue()).f5705a;
            Q9.a aVar = ((G9.g) b11.getValue()).f5707c;
            G9.g gVar = (G9.g) b11.getValue();
            boolean z6 = (gVar.f5706b || CollectionsKt.D((List) G9.g.f5704e.getValue(), gVar.f5707c)) ? false : true;
            boolean z10 = ((G9.g) b11.getValue()).f5706b;
            int i15 = ((G9.g) b11.getValue()).f5708d;
            boolean h12 = c3507s.h(lVar);
            Object K12 = c3507s.K();
            if (h12 || K12 == obj) {
                K12 = new B.I(9, lVar);
                c3507s.g0(K12);
            }
            Function0 function0 = (Function0) K12;
            boolean h13 = c3507s.h(lVar);
            Object K13 = c3507s.K();
            if (h13 || K13 == obj) {
                K13 = new F(4, lVar);
                c3507s.g0(K13);
            }
            Function2 function2 = (Function2) K13;
            boolean h14 = c3507s.h(lVar);
            Object K14 = c3507s.K();
            if (h14 || K14 == obj) {
                final int i16 = 1;
                K14 = new Function1() { // from class: H9.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Object value;
                        G9.g gVar2;
                        ArrayList arrayList;
                        switch (i16) {
                            case 0:
                                h0.I DisposableEffect = (h0.I) obj2;
                                Intrinsics.d(DisposableEffect, "$this$DisposableEffect");
                                return new k(0, lVar);
                            default:
                                String clipboardText = (String) obj2;
                                Intrinsics.d(clipboardText, "clipboardText");
                                l lVar2 = lVar;
                                l0 l0Var = lVar2.f6279K;
                                boolean z62 = false;
                                if (!((G9.g) l0Var.getValue()).f5706b) {
                                    StringBuilder sb2 = new StringBuilder();
                                    int length = clipboardText.length();
                                    for (int i152 = 0; i152 < length; i152++) {
                                        char charAt = clipboardText.charAt(i152);
                                        if (Character.isDigit(charAt)) {
                                            sb2.append(charAt);
                                        }
                                    }
                                    String sb3 = sb2.toString();
                                    if (sb3.length() == ((G9.g) l0Var.getValue()).f5705a.size()) {
                                        do {
                                            value = l0Var.getValue();
                                            gVar2 = (G9.g) value;
                                            arrayList = new ArrayList(sb3.length());
                                            for (int i162 = 0; i162 < sb3.length(); i162++) {
                                                arrayList.add(Integer.valueOf(androidx.room.I.S0(sb3.charAt(i162))));
                                            }
                                        } while (!l0Var.h(value, G9.g.a(gVar2, arrayList, false, null, 0, 10)));
                                        lVar2.x();
                                        z62 = true;
                                    }
                                }
                                return Boolean.valueOf(z62);
                        }
                    }
                };
                c3507s.g0(K14);
            }
            b(resourceProvider, designTokens, bVar, str2, list, aVar, z6, z10, i15, function0, function2, (Function1) K14, goToChallengeView, c3507s, 8 | (DesignTokens.$stable << 3), (i11 << 3) & 896);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(di2, goToChallengeView, i10, 4);
        }
    }

    public static final void d(String text, c9.c designTokens, InterfaceC4837r interfaceC4837r, Function0 onClick, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(text, "text");
        Intrinsics.d(designTokens, "designTokens");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(681713803);
        int i11 = (c3507s.f(text) ? 4 : 2) | i10;
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(onClick) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            interfaceC4837r2 = interfaceC4837r;
            d.d(androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.d(interfaceC4837r, new C1108h(0), onClick, 3), 8, 2), AbstractC2870b.a(designTokens), designTokens.f23614b.f23650f, text, 0, null, c3507s, (i11 << 9) & 7168, 48);
        } else {
            interfaceC4837r2 = interfaceC4837r;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(text, designTokens, interfaceC4837r2, onClick, i10);
        }
    }

    public static final void e(String text, c9.d font, long j10, InterfaceC4837r interfaceC4837r, Function0 onClick, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(text, "text");
        Intrinsics.d(font, "font");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-771745652);
        int i11 = i10 | (c3507s.f(text) ? 4 : 2) | (c3507s.f(font) ? 32 : 16) | (c3507s.e(j10) ? 256 : 128) | (c3507s.h(onClick) ? 131072 : 65536);
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            interfaceC4837r2 = interfaceC4837r;
            d.d(androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.d(interfaceC4837r2, new C1108h(0), onClick, 3), 8, 2), j10, font, text, 0, C4475l.f53340c, c3507s, ((i11 << 9) & 7168) | ((i11 >> 3) & 112) | ((i11 << 3) & 896) | 196608, 16);
        } else {
            interfaceC4837r2 = interfaceC4837r;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I7.b(text, font, j10, interfaceC4837r2, onClick, i10);
        }
    }

    public static void f(int i10, Exception exc, String str) {
        Wf.a aVar;
        if (TextUtils.isEmpty(str) || (aVar = f25485a) == null) {
            return;
        }
        int i11 = Wf.d.f18022a[AbstractC3328c.d(i10)];
        if (i11 == 1) {
            aVar.d(str);
            return;
        }
        if (i11 == 2) {
            aVar.i(str);
        } else if (i11 == 3) {
            aVar.w(str);
        } else {
            if (i11 != 4) {
                return;
            }
            aVar.e(str, exc);
        }
    }

    public static final void g(final State state, final boolean z5, final Function0 onClick, C1138d c1138d, final C1138d codeStyle, long j10, final long j11, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        long j12;
        final C1138d nameStyle = c1138d;
        Intrinsics.d(state, "state");
        Intrinsics.d(onClick, "onClick");
        Intrinsics.d(nameStyle, "nameStyle");
        Intrinsics.d(codeStyle, "codeStyle");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-888752125);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(state) : c3507s.h(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(onClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(nameStyle) : c3507s.h(nameStyle) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s.f(codeStyle) : c3507s.h(codeStyle) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.e(j10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.e(j11) ? 1048576 : 524288;
        }
        if (c3507s.N(i11 & 1, (599187 & i11) != 599186)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = androidx.compose.runtime.d.j(state.getCode());
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = androidx.compose.runtime.d.j(state.getDisplayName());
                c3507s.g0(K9);
            }
            InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) K9;
            boolean z6 = (i11 & 896) == 256;
            Object K10 = c3507s.K();
            if (z6 || K10 == w6) {
                K10 = new b0(11, onClick);
                c3507s.g0(K10);
            }
            int i12 = i11;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r d7 = androidx.compose.foundation.a.e(c4834o, null, null, (Function0) K10, 15).d(androidx.compose.foundation.layout.c.f20740a);
            Object K11 = c3507s.K();
            if (K11 == w6) {
                K11 = new d1.y(26);
                c3507s.g0(K11);
            }
            InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(AbstractC1115o.a(d7, false, (Function1) K11), (String) interfaceC3475b02.getValue());
            Q0.M d8 = AbstractC0471n.d(C4822c.f54971a, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, a2);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, d8, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            InterfaceC4837r e10 = androidx.compose.foundation.layout.b.e(c4834o, 16);
            i0 a10 = g0.a(AbstractC0467j.g(12), C4822c.f54981k, c3507s, 54);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, e10);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a10, c0872i);
            C3474b.q(c3507s, l11, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                AbstractC0032a.k(hashCode2, c3507s, hashCode2, c0872i3);
            }
            C3474b.q(c3507s, c4, c0872i4);
            int i13 = 6;
            Ol.d.c(codeStyle, new Y9.d(interfaceC3475b0, i13), c3507s, (i12 >> 12) & 14);
            Y9.d dVar = new Y9.d(interfaceC3475b02, i13);
            nameStyle = c1138d;
            InterfaceC4837r interfaceC4837r = nameStyle.f19884a;
            if (!(((double) 1.0f) > 0.0d)) {
                J.a.a("invalid weight; must be greater than zero");
            }
            Ol.d.c(C1138d.a(nameStyle, interfaceC4837r.d(new LayoutWeightElement(1.0f, true)), null, 126), dVar, c3507s, 0);
            j12 = j10;
            AbstractC3100d1.a(z5, null, null, false, AbstractC3106f1.h(j12, j11, c3507s), c3507s, ((i12 >> 3) & 14) | 48, 44);
            c3507s.p(true);
            c3507s.p(true);
        } else {
            j12 = j10;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            final long j13 = j12;
            r5.f45846d = new Function2() { // from class: l7.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    com.bumptech.glide.c.g(State.this, z5, onClick, nameStyle, codeStyle, j13, j11, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static void h(String str) {
        f(1, null, str);
    }

    public static void i(String str) {
        f(4, null, str);
    }

    public static byte[] j(ArrayDeque arrayDeque, int i10) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i10) {
            return bArr;
        }
        int length = i10 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i10);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i10 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static final TokenizableComponent k(k9.j jVar, String instrumentReference) {
        Object obj;
        Intrinsics.d(jVar, "<this>");
        Intrinsics.d(instrumentReference, "instrumentReference");
        Iterator it = ((k9.k) jVar.n.f45566a.getValue()).f50606b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((StoredCardInstrument) obj).getInstrumentReference(), instrumentReference)) {
                break;
            }
        }
        StoredCardInstrument storedCardInstrument = (StoredCardInstrument) obj;
        if (storedCardInstrument == null) {
            return null;
        }
        return jVar.f50604y.a(instrumentReference, storedCardInstrument.getScheme(), storedCardInstrument.getSchemeLocal(), new com.deliveryhero.perseus.e(14, jVar));
    }

    public static void l(String str) {
        f(3, null, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0143, code lost:
    
        if (m(r1.getValue(), r4.getValue()) == false) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m(java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.m(java.lang.Object, java.lang.Object):boolean");
    }

    public static int n(Object obj) {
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
                i11 = (i11 * 31) + n(objArr[i10]);
                i10++;
            }
            return i11;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i11 = (i11 * 31) + n(it.next());
            }
            return i11;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                i10 += n(entry.getValue()) ^ (n(entry.getKey()) * 31);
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

    public static boolean o(double d7, double d8) {
        if ((d7 == 0.0d ? 0.0d : d7) == (d8 != 0.0d ? d8 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d7) && Double.isNaN(d8);
    }

    public static final byte[] p(CharsetEncoder charsetEncoder, CharSequence input, int i10, int i11) {
        Intrinsics.d(charsetEncoder, "<this>");
        Intrinsics.d(input, "input");
        if (input instanceof String) {
            if (i10 == 0) {
                String str = (String) input;
                if (i11 == str.length()) {
                    byte[] bytes = str.getBytes(charsetEncoder.charset());
                    Intrinsics.c(bytes, "getBytes(...)");
                    return bytes;
                }
            }
            String substring = ((String) input).substring(i10, i11);
            Intrinsics.c(substring, "substring(...)");
            byte[] bytes2 = substring.getBytes(charsetEncoder.charset());
            Intrinsics.c(bytes2, "getBytes(...)");
            return bytes2;
        }
        ByteBuffer encode = charsetEncoder.encode(CharBuffer.wrap(input, i10, i11));
        byte[] bArr = null;
        if (encode.hasArray() && encode.arrayOffset() == 0) {
            byte[] array = encode.array();
            if (array.length == encode.remaining()) {
                bArr = array;
            }
        }
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[encode.remaining()];
        encode.get(bArr2);
        return bArr2;
    }

    public static boolean q(float f6, float f10) {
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

    public static K r(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Any");
        return new K(obj);
    }

    public static C1633k0 s(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj).doubleValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new C1633k0(doubleValue, ((Double) obj2).doubleValue());
    }

    public static C3384G t(List list) {
        String str = (String) list.get(0);
        Object obj = list.get(1);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
        return new C3384G(str, (EnumC3382E) obj);
    }

    public static final int u(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                return height * (config == Bitmap.Config.ALPHA_8 ? 1 : (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) ? 2 : config == Bitmap.Config.RGBA_F16 ? 8 : 4);
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC0848d v(InterfaceC0849e interfaceC0849e) {
        InterfaceC1186e interfaceC1186e;
        if (interfaceC0849e instanceof InterfaceC0848d) {
            return (InterfaceC0848d) interfaceC0849e;
        }
        if (!(interfaceC0849e instanceof z)) {
            throw new r0("Cannot calculate JVM erasure for type: " + interfaceC0849e);
        }
        List upperBounds = ((z) interfaceC0849e).getUpperBounds();
        Iterator it = upperBounds.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Rj.y yVar = (Rj.y) next;
            Intrinsics.b(yVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC1188g j10 = ((Uj.n0) yVar).f16355a.x().j();
            interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            if (interfaceC1186e != null && interfaceC1186e.P1() != 2 && interfaceC1186e.P1() != 5) {
                interfaceC1186e = next;
                break;
            }
        }
        Rj.y yVar2 = (Rj.y) interfaceC1186e;
        if (yVar2 == null) {
            yVar2 = (Rj.y) CollectionsKt.L(upperBounds);
        }
        return yVar2 != null ? w(yVar2) : kotlin.jvm.internal.w.f50902a.b(Object.class);
    }

    public static final InterfaceC0848d w(Rj.y yVar) {
        InterfaceC0849e b7 = yVar.b();
        if (b7 != null) {
            return v(b7);
        }
        throw new r0("Cannot calculate JVM erasure for type: " + yVar);
    }

    public static final String x(Charset charset) {
        Intrinsics.d(charset, "<this>");
        String name = charset.name();
        Intrinsics.c(name, "name(...)");
        return name;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.Lazy] */
    public static final Window y(View view) {
        Field field;
        Intrinsics.d(view, "<this>");
        Object obj = io.sentry.android.replay.F.f48736a;
        View rootView = view.getRootView();
        Intrinsics.c(rootView, "getRootView(...)");
        Class cls = (Class) io.sentry.android.replay.F.f48736a.getValue();
        if (cls == null || !cls.isInstance(rootView) || (field = (Field) io.sentry.android.replay.F.f48737b.getValue()) == null) {
            return null;
        }
        Object obj2 = field.get(rootView);
        Intrinsics.b(obj2, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj2;
    }

    public static int z(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.g(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon resource", e10);
            return 0;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon resource", e11);
            return 0;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon resource", e12);
            return 0;
        }
    }
}

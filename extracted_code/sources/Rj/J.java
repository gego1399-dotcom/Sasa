package Rj;

import A.AbstractC0032a;
import A.X;
import Ad.g0;
import B5.T;
import C2.InterfaceC0214g;
import D.C0230c;
import F2.InterfaceC0375h;
import He.C0428i;
import He.InterfaceC0438t;
import He.f0;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0459b;
import I.C0460c;
import I.C0465h;
import I.C0475s;
import I.r;
import Q0.M;
import Rd.A0;
import Rj.J;
import S0.AbstractC0882q;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import S0.InterfaceC0879n;
import T0.AbstractC0931u0;
import a0.C1055I;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.inputmethodservice.InputMethodService;
import android.net.Uri;
import android.os.Process;
import android.system.Os;
import android.view.View;
import android.view.WindowInsets;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import ci.C1625g0;
import ci.C1631j0;
import ci.C1646r0;
import com.checkout.components.core.data.remote.CardCvvTokenizeApi;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.component.CardCvvComponentFactory;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.CardCvvComponentConfig;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.model.CardScheme;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.internal.measurement.C2282q7;
import com.google.android.gms.internal.measurement.F7;
import com.google.firebase.FirebaseApp;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import e0.AbstractC3106f1;
import ei.C3217a;
import ff.C3309c;
import ff.EnumC3307a;
import ff.EnumC3308b;
import gl.j0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import i0.L;
import io.sentry.protocol.User;
import j0.C3901b;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import k2.C4002b;
import k2.C4003c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.G;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l4.C4137f;
import l4.C4140i;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.InterfaceC4633e;
import q1.q;
import q1.s;
import q1.t;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import t8.AbstractC4864c;
import u8.C4910c;
import ud.C4922b;
import xj.C5218b;
import y.C5248F;

/* loaded from: classes4.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f14574a;

    /* renamed from: b, reason: collision with root package name */
    public static f0 f14575b;

    public static int A(le.r rVar) {
        int i10 = 0;
        if (rVar.isEmpty()) {
            return 0;
        }
        if (rVar.F0()) {
            return 1;
        }
        ge.k.b("Unexpected node type: " + rVar.getClass(), rVar instanceof le.f);
        Iterator it = rVar.iterator();
        while (it.hasNext()) {
            i10 += A(((le.p) it.next()).f51416b);
        }
        return i10;
    }

    public static final void B() {
        try {
            if (f14575b == null) {
                f0 f0Var = (f0) ((C0428i) ((InterfaceC0438t) FirebaseApp.d().get(InterfaceC0438t.class))).f6465o.get();
                Intrinsics.d(f0Var, "<set-?>");
                f14575b = f0Var;
            }
            f0 f0Var2 = f14575b;
            if (f0Var2 == null) {
                Intrinsics.k("sharedSessionRepository");
                throw null;
            }
            if (f0Var2.f6437i) {
                if (f0Var2 != null) {
                    f0Var2.b();
                } else {
                    Intrinsics.k("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static WindowInsets C(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, FragmentContainerView fragmentContainerView, WindowInsets windowInsets) {
        Intrinsics.d(onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
        WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(fragmentContainerView, windowInsets);
        Intrinsics.c(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
        return onApplyWindowInsets;
    }

    public static void D(H3.e eVar, int i10, InterfaceC0214g interfaceC0214g) {
        long i11 = eVar.i(i10);
        List f6 = eVar.f(i11);
        if (f6.isEmpty()) {
            return;
        }
        if (i10 == eVar.n() - 1) {
            throw new IllegalStateException();
        }
        long i12 = eVar.i(i10 + 1) - eVar.i(i10);
        if (i12 > 0) {
            interfaceC0214g.accept(new H3.b(f6, i11, i12));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x003c, code lost:
    
        if (r3 != 1918990112) goto L4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v15, types: [j3.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList E(C2.y r30) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rj.J.E(C2.y):java.util.ArrayList");
    }

    public static Rh.J F(C4922b c4922b) {
        g0 t9 = g0.t(c4922b.c(), com.google.crypto.tink.shaded.protobuf.r.a());
        if (t9.p() > 0) {
            return new Rh.J(t9);
        }
        throw new GeneralSecurityException("empty keyset");
    }

    public static byte[] G(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static final List H(InterfaceC4645c interfaceC4645c) {
        int k10 = Vb.c.k(interfaceC4645c, User.JsonKeys.ID);
        int k11 = Vb.c.k(interfaceC4645c, "seq");
        int k12 = Vb.c.k(interfaceC4645c, RemoteMessageConst.FROM);
        int k13 = Vb.c.k(interfaceC4645c, RemoteMessageConst.TO);
        C5218b g8 = kotlin.collections.o.g();
        while (interfaceC4645c.l2()) {
            g8.add(new C4137f((int) interfaceC4645c.getLong(k10), interfaceC4645c.M1(k12), (int) interfaceC4645c.getLong(k11), interfaceC4645c.M1(k13)));
        }
        return CollectionsKt.v0(kotlin.collections.o.a(g8));
    }

    public static final C4140i I(InterfaceC4643a interfaceC4643a, String str, boolean z5) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        InterfaceC4645c p22 = interfaceC4643a.p2("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int k10 = Vb.c.k(p22, "seqno");
            int k11 = Vb.c.k(p22, "cid");
            int k12 = Vb.c.k(p22, "name");
            int k13 = Vb.c.k(p22, "desc");
            if (k10 != -1 && k11 != -1 && k12 != -1 && k13 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (p22.l2()) {
                    if (((int) p22.getLong(k11)) >= 0) {
                        int i10 = (int) p22.getLong(k10);
                        String M1 = p22.M1(k12);
                        String str2 = p22.getLong(k13) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i10), M1);
                        linkedHashMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                List w02 = CollectionsKt.w0(linkedHashMap.entrySet(), new C1.g(16));
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(w02, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = w02.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List G02 = CollectionsKt.G0(arrayList);
                List w03 = CollectionsKt.w0(linkedHashMap2.entrySet(), new C1.g(17));
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(w03, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                Iterator it2 = w03.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                C4140i c4140i = new C4140i(str, z5, G02, CollectionsKt.G0(arrayList2));
                A0.n(p22, null);
                return c4140i;
            }
            A0.n(p22, null);
            return null;
        } finally {
        }
    }

    public static Bitmap J(Bitmap bitmap) {
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - min) / 2, (bitmap.getHeight() - min) / 2, min, min);
        Intrinsics.c(createBitmap, "createBitmap(...)");
        Bitmap createBitmap2 = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Intrinsics.c(createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap2);
        Paint paint = new Paint(1);
        float f6 = min;
        canvas.drawRoundRect(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f6, f6), 16.0f, 16.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(createBitmap, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, paint);
        if (!Intrinsics.areEqual(createBitmap, bitmap)) {
            createBitmap.recycle();
        }
        return createBitmap2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [W7.s] */
    public static final W7.s K(final Context context, final Locale locale, final Map map, final DesignTokens designTokens, final CardCvvTokenizeApi cardCvvTokenizeApi, final String publicKey, final Ig.r errorResponseAdapter, final C4910c logger, final String paymentSessionId) {
        Intrinsics.d(context, "context");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(cardCvvTokenizeApi, "cardCvvTokenizeApi");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(errorResponseAdapter, "errorResponseAdapter");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        return new CardCvvComponentFactory() { // from class: W7.s
            @Override // com.checkout.components.interfaces.component.CardCvvComponentFactory
            public final TokenizableComponent create(String str, String str2, Function0 onChange) {
                Set<Integer> set;
                Set<Integer> cvvLength;
                Intrinsics.d(onChange, "onChange");
                ComponentName.CardCvv cardCvv = new ComponentName.CardCvv(new G8.j(new G8.h(new t(0, onChange), 1), 1));
                Locale locale2 = locale;
                java.util.Locale b7 = Q8.b.b(locale2);
                K8.c cVar = logger;
                CardCvvComponentConfig cardCvvComponentConfig = new CardCvvComponentConfig(cardCvv, context, b7, map, designTokens, new P2.u(25, new Km.f(cardCvvTokenizeApi, publicKey, cVar, new K8.b(((C4910c) cVar).f55395b, paymentSessionId, cardCvv), errorResponseAdapter)), AbstractC4864c.b(locale2));
                CardScheme q02 = str != null ? za.i.q0(za.i.e0(str)) : null;
                CardScheme q03 = str2 != null ? za.i.q0(za.i.e0(str2)) : null;
                Set<Integer> set2 = kotlin.collections.u.f50854a;
                if (q02 == null || (set = q02.getCvvLength()) == null) {
                    set = set2;
                }
                if (q03 != null && (cvvLength = q03.getCvvLength()) != null) {
                    set2 = cvvLength;
                }
                Set<Integer> q5 = G.q(set, set2);
                if (q5.isEmpty()) {
                    q5 = CardScheme.UNKNOWN.getCvvLength();
                }
                return new S7.b(cardCvvComponentConfig, new U7.a(q5));
            }
        };
    }

    public static Bitmap L(Bitmap bitmap) {
        if (bitmap.getWidth() <= 100 && bitmap.getHeight() <= 100) {
            return bitmap;
        }
        float min = Math.min(100.0f / bitmap.getWidth(), 100.0f / bitmap.getHeight());
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
        Intrinsics.c(createScaledBitmap, "createScaledBitmap(...)");
        if (!Intrinsics.areEqual(createScaledBitmap, bitmap)) {
            bitmap.recycle();
        }
        return createScaledBitmap;
    }

    public static final void M(L l10, int i10, Object obj) {
        l10.f46526e[(l10.f46527f - l10.f46522a[l10.f46523b - 1].f46521c) + i10] = obj;
    }

    public static final void N(L l10, int i10, Object obj, int i11, Object obj2) {
        int i12 = l10.f46527f - l10.f46522a[l10.f46523b - 1].f46521c;
        Object[] objArr = l10.f46526e;
        objArr[i10 + i12] = obj;
        objArr[i12 + i11] = obj2;
    }

    public static void O(HashMap hashMap) {
        SharedPreferences sharedPreferences = ya.o.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        Ba.q qVar = Ba.q.DATASETID;
        Object obj = hashMap.get(qVar.a());
        Ba.q qVar2 = Ba.q.URL;
        Object obj2 = hashMap.get(qVar2.a());
        Ba.q qVar3 = Ba.q.ACCESSKEY;
        Object obj3 = hashMap.get(qVar3.a());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString(qVar.a(), obj.toString());
        edit.putString(qVar2.a(), obj2.toString());
        edit.putString(qVar3.a(), obj3.toString());
        edit.apply();
        io.sentry.util.g gVar = Na.D.f10601c;
        io.sentry.util.g.m(ya.A.f58366c, "Rj.J".toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public static boolean P(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i10 = 0; i10 < bArr2.length; i10++) {
                if (bArr[i10] == bArr2[i10]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Q(H3.e r12, H3.l r13, C2.InterfaceC0214g r14) {
        /*
            long r0 = r13.f6151a
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto Le
            r4 = r5
            goto L27
        Le:
            int r4 = r12.c(r0)
            r6 = -1
            if (r4 != r6) goto L19
            int r4 = r12.n()
        L19:
            if (r4 <= 0) goto L27
            int r6 = r4 + (-1)
            long r6 = r12.i(r6)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            int r4 = r4 + (-1)
        L27:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L51
            int r2 = r12.n()
            if (r4 >= r2) goto L51
            java.util.List r7 = r12.f(r0)
            long r2 = r12.i(r4)
            boolean r6 = r7.isEmpty()
            if (r6 != 0) goto L51
            long r8 = r13.f6151a
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 >= 0) goto L51
            H3.b r6 = new H3.b
            long r10 = r2 - r8
            r6.<init>(r7, r8, r10)
            r14.accept(r6)
            r2 = 1
            goto L52
        L51:
            r2 = r5
        L52:
            r3 = r4
        L53:
            int r6 = r12.n()
            if (r3 >= r6) goto L5f
            D(r12, r3, r14)
            int r3 = r3 + 1
            goto L53
        L5f:
            boolean r13 = r13.f6152b
            if (r13 == 0) goto L87
            if (r2 == 0) goto L67
            int r4 = r4 + (-1)
        L67:
            if (r5 >= r4) goto L6f
            D(r12, r5, r14)
            int r5 = r5 + 1
            goto L67
        L6f:
            if (r2 == 0) goto L87
            H3.b r6 = new H3.b
            java.util.List r7 = r12.f(r0)
            long r8 = r12.i(r4)
            long r12 = r12.i(r4)
            long r10 = r0 - r12
            r6.<init>(r7, r8, r10)
            r14.accept(r6)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Rj.J.Q(H3.e, H3.l, C2.g):void");
    }

    public static ContextWrapper R(Context context) {
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            if (!(context2 instanceof Activity) && !(context2 instanceof InputMethodService)) {
                ContextWrapper contextWrapper = (ContextWrapper) context2;
                if (contextWrapper.getBaseContext() == null) {
                    return contextWrapper;
                }
                context2 = contextWrapper.getBaseContext();
                Intrinsics.c(context2, "iterator.baseContext");
            }
            return (ContextWrapper) context2;
        }
        throw new IllegalArgumentException("Context " + context + " is not a UiContext");
    }

    public static final void S(int i10, String str, String str2) {
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i10 + ", but was '" + str.charAt(i10) + '\'');
    }

    public static void T(Rh.J j10, C4922b c4922b) {
        if (!((SharedPreferences.Editor) c4922b.f55477b).putString((String) c4922b.f55476a, androidx.room.I.T0(((g0) j10.f14492b).c())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    public static IOException U(C2282q7 c2282q7, Uri uri, IOException iOException, String str) {
        try {
            F7 f72 = new F7();
            f72.f29668a = true;
            File file = (File) c2282q7.a(uri, f72);
            return file.exists() ? file.isFile() ? file.canRead() ? file.canWrite() ? W(file, iOException, str) : W(file, iOException, str) : file.canWrite() ? W(file, iOException, str) : W(file, iOException, str) : file.canRead() ? file.canWrite() ? W(file, iOException, str) : W(file, iOException, str) : file.canWrite() ? W(file, iOException, str) : W(file, iOException, str) : W(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    public static Object V(V2.r... rVarArr) {
        return Y(Process.class, "isIsolated", rVarArr);
    }

    public static IOException W(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            return parentFile.isDirectory() ? parentFile.canRead() ? parentFile.canWrite() ? X(file, iOException, str) : X(file, iOException, str) : parentFile.canWrite() ? X(file, iOException, str) : X(file, iOException, str) : parentFile.canRead() ? parentFile.canWrite() ? X(file, iOException, str) : X(file, iOException, str) : parentFile.canWrite() ? X(file, iOException, str) : X(file, iOException, str);
        }
        return X(file, iOException, str);
    }

    public static IOException X(File file, IOException iOException, String str) {
        String concat;
        try {
            java.util.Locale locale = java.util.Locale.US;
            String str2 = " canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "] protoName[" + str + "]";
            StringBuilder sb2 = new StringBuilder(str2.length() + 16);
            sb2.append("Inoperable file:");
            sb2.append(str2);
            concat = sb2.toString();
            try {
                String str3 = " mode[" + Os.stat(file.getCanonicalPath()).st_mode + "]";
                StringBuilder sb3 = new StringBuilder(concat.length() + str3.length());
                sb3.append(concat);
                sb3.append(str3);
                concat = sb3.toString();
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            concat = "Inoperable file:".concat(" failed");
        }
        return new IOException(concat, iOException);
    }

    public static Object Y(Class cls, String str, V2.r... rVarArr) {
        int length = rVarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        for (int i10 = 0; i10 < rVarArr.length; i10++) {
            V2.r rVar = rVarArr[i10];
            rVar.getClass();
            clsArr[i10] = (Class) rVar.f16520b;
            objArr[i10] = rVarArr[i10].f16521c;
        }
        return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
    }

    public static final void a(final V3.L navController, final boolean z5, final DiComponent di2, final q1.t layoutDirection, InterfaceC3500o interfaceC3500o, final int i10) {
        Intrinsics.d(navController, "navController");
        Intrinsics.d(di2, "di");
        Intrinsics.d(layoutDirection, "layoutDirection");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1743944461);
        int i11 = i10 | (c3507s.h(navController) ? 4 : 2) | (c3507s.g(z5) ? 32 : 16) | (c3507s.f(di2) ? 256 : 128) | (c3507s.d(layoutDirection.ordinal()) ? 2048 : 1024);
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            int i12 = i11 & 896;
            boolean z6 = i12 == 256;
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (z6 || K5 == w6) {
                K5 = di2.styleProvider();
                c3507s.g0(K5);
            }
            final B9.c cVar = (B9.c) K5;
            boolean z10 = i12 == 256;
            Object K9 = c3507s.K();
            if (z10 || K9 == w6) {
                K9 = di2.resourceProvider();
                c3507s.g0(K9);
            }
            final O8.a aVar = (O8.a) K9;
            boolean z11 = i12 == 256;
            Object K10 = c3507s.K();
            if (z11 || K10 == w6) {
                K10 = di2.designTokens();
                c3507s.g0(K10);
            }
            final DesignTokens designTokens = (DesignTokens) K10;
            Utils utils = Utils.INSTANCE;
            long m15toComposeColorvNxB06k = utils.m15toComposeColorvNxB06k(utils.backgroundColor(designTokens));
            Object K11 = c3507s.K();
            if (K11 == w6) {
                K11 = new T(27);
                c3507s.g0(K11);
            }
            AbstractC2205j0.b((Function0) K11, navController, m15toComposeColorvNxB06k, "GetToKnowUsDialog", p0.h.d(-903468696, new Kj.n() { // from class: D9.a
                @Override // Kj.n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    final Function0 dismissBottomSheet = (Function0) obj;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    Intrinsics.d(dismissBottomSheet, "dismissBottomSheet");
                    if ((intValue & 6) == 0) {
                        intValue |= ((C3507s) interfaceC3500o2).h(dismissBottomSheet) ? 4 : 2;
                    }
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.N(intValue & 1, (intValue & 19) != 18)) {
                        final boolean z12 = z5;
                        final B9.c cVar2 = cVar;
                        final O8.a aVar2 = aVar;
                        final DesignTokens designTokens2 = designTokens;
                        final DiComponent diComponent = di2;
                        AbstractC2093y.d(t.this, p0.h.d(-1856854555, new Function2() { // from class: D9.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj4;
                                int intValue2 = ((Integer) obj5).intValue();
                                int i13 = 0;
                                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                                if (c3507s3.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                                    C0460c c0460c = AbstractC0467j.f6825a;
                                    C0475s a2 = r.a(new C0465h(8, false, new C0459b(C4822c.f54980j, 0)), C4822c.m, c3507s3, 6);
                                    int hashCode = Long.hashCode(c3507s3.f45926T);
                                    InterfaceC3489i0 l10 = c3507s3.l();
                                    C4834o c4834o = C4834o.f54997a;
                                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s3, c4834o);
                                    C0876k c0876k = InterfaceC0877l.f14859d0;
                                    c0876k.getClass();
                                    C0874j c0874j = C0876k.f14845b;
                                    c3507s3.Z();
                                    if (c3507s3.f45925S) {
                                        c3507s3.k(c0874j);
                                    } else {
                                        c3507s3.j0();
                                    }
                                    C0872i d7 = q.d(c0876k, c3507s3, a2, c3507s3, l10);
                                    if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(hashCode))) {
                                        s.b(hashCode, c3507s3, hashCode, d7);
                                    }
                                    C0872i c0872i = C0876k.f14847d;
                                    C3474b.q(c3507s3, c2, c0872i);
                                    InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.f20740a, 16, BitmapDescriptorFactory.HUE_RED, 2);
                                    M d8 = AbstractC0471n.d(C4822c.f54976f, false);
                                    int hashCode2 = Long.hashCode(c3507s3.f45926T);
                                    InterfaceC3489i0 l11 = c3507s3.l();
                                    InterfaceC4837r c4 = AbstractC4820a.c(c3507s3, g8);
                                    c3507s3.Z();
                                    if (c3507s3.f45925S) {
                                        c3507s3.k(c0874j);
                                    } else {
                                        c3507s3.j0();
                                    }
                                    C0872i d10 = q.d(c0876k, c3507s3, d8, c3507s3, l11);
                                    if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(hashCode2))) {
                                        s.b(hashCode2, c3507s3, hashCode2, d10);
                                    }
                                    C3474b.q(c3507s3, c4, c0872i);
                                    DesignTokens designTokens3 = designTokens2;
                                    C4557b d11 = p0.h.d(-405430658, new d(designTokens3, i13), c3507s3);
                                    Function0<Unit> function0 = dismissBottomSheet;
                                    AbstractC3106f1.d(function0, null, false, null, d11, c3507s3, 196608, 30);
                                    c3507s3.p(true);
                                    if (z12) {
                                        c3507s3.W(-1837870420);
                                        M9.e.a(cVar2, aVar2, designTokens3, function0, androidx.compose.foundation.layout.b.g(c4834o, 32, BitmapDescriptorFactory.HUE_RED, 2), c3507s3, 24640 | (DesignTokens.$stable << 6));
                                        c3507s3.p(false);
                                    } else {
                                        c3507s3.W(-1837493150);
                                        diComponent.kmpRememberMe().InfoDialogView(function0, androidx.compose.foundation.layout.b.g(c4834o, 32, BitmapDescriptorFactory.HUE_RED, 2), c3507s3, (CheckoutKMPRememberMe.$stable << 6) | 48, 0);
                                        c3507s3 = c3507s3;
                                        c3507s3.p(false);
                                    }
                                    c3507s3.p(true);
                                } else {
                                    c3507s3.Q();
                                }
                                return Unit.INSTANCE;
                            }
                        }, c3507s2), c3507s2, 48);
                    } else {
                        c3507s2.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), c3507s, ((i11 << 3) & 112) | 27654);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(z5, di2, layoutDirection, i10) { // from class: D9.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f3421b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ DiComponent f3422c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ t f3423d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(1);
                    J.a(V3.L.this, this.f3421b, this.f3422c, this.f3423d, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(t0.InterfaceC4837r r36, K.s r37, I.b0 r38, boolean r39, F.C0343l r40, boolean r41, D.C0240m r42, t0.InterfaceC4823d r43, I.InterfaceC0466i r44, t0.C4828i r45, I.InterfaceC0464g r46, kotlin.jvm.functions.Function1 r47, h0.InterfaceC3500o r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1163
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rj.J.b(t0.r, K.s, I.b0, boolean, F.l, boolean, D.m, t0.d, I.i, t0.i, I.g, kotlin.jvm.functions.Function1, h0.o, int, int, int):void");
    }

    public static final void c(Function0 function0, String str, InterfaceC4837r interfaceC4837r, EnumC3307a enumC3307a, EnumC3308b enumC3308b, float f6, boolean z5, InterfaceC3500o interfaceC3500o, int i10) {
        float f10;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-101155437);
        int i11 = (i10 & 14) == 0 ? (c3507s.h(function0) ? 4 : 2) | i10 : i10;
        if ((i10 & 112) == 0) {
            i11 |= c3507s.f(str) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 256 : 128;
        }
        if ((i10 & 7168) == 0) {
            i11 |= c3507s.f(enumC3307a) ? 2048 : 1024;
        }
        if ((57344 & i10) == 0) {
            i11 |= c3507s.f(enumC3308b) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i12 = i11 | 196608;
        if ((3670016 & i10) == 0) {
            i12 |= c3507s.g(z5) ? 1048576 : 524288;
        }
        if ((2995931 & i12) == 599186 && c3507s.z()) {
            c3507s.Q();
            f10 = f6;
        } else {
            f10 = 100;
            int i02 = (int) ((InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h)).i0(f10);
            Object[] objArr = {enumC3307a, enumC3308b, Integer.valueOf(i02), str};
            c3507s.R(null, -568225417, null, 0);
            int i13 = 0;
            boolean z6 = false;
            for (int i14 = 4; i13 < i14; i14 = 4) {
                z6 |= c3507s.f(objArr[i13]);
                i13++;
            }
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (z6 || K5 == w6) {
                K5 = new X3.h(enumC3307a, enumC3308b, i02, str);
                c3507s.g0(K5);
            }
            c3507s.p(false);
            Function1 function1 = (Function1) K5;
            Boolean valueOf = Boolean.valueOf(z5);
            c3507s.R(null, 511388516, null, 0);
            boolean f11 = c3507s.f(valueOf) | c3507s.f(function0);
            Object K9 = c3507s.K();
            if (f11 || K9 == w6) {
                K9 = new X(z5, function0, 1);
                c3507s.g0(K9);
            }
            c3507s.p(false);
            androidx.compose.ui.viewinterop.a.a(function1, interfaceC4837r, (Function1) K9, c3507s, (i12 >> 3) & 112, 0);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 == null) {
            return;
        }
        r5.f45846d = new C3309c(function0, str, interfaceC4837r, enumC3307a, enumC3308b, f10, z5, i10);
    }

    public static final void d(InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1854833411);
        int i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = C1055I.f19440a;
                c3507s.g0(K5);
            }
            M m = (M) K5;
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, m, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            c4557b.invoke(c3507s, 6);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(interfaceC4837r, c4557b, i10, 13);
        }
    }

    public static final void e(final DesignTokens designTokens, boolean z5, CheckoutKMPRememberMe kmpRememberMe, W9.p pVar, Function0 onInfoClick, final String str, W9.p pVar2, W9.p pVar3, Z9.c overflowImageStyle, List list, final SavedCardRowItem addCardItem, Function0 onLogoutClick, final W9.p pVar4, final boolean z6, final Function1 onDefaultPaymentChanged, C4557b c4557b, boolean z10, W9.a aVar, W9.p pVar5, Function0 onPayButtonClick, j0 paymentStateFlow, InterfaceC3500o interfaceC3500o, int i10, int i11, int i12) {
        int i13;
        int i14;
        W9.p pVar6;
        int i15;
        C3507s c3507s;
        C4557b d7;
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(onInfoClick, "onInfoClick");
        Intrinsics.d(overflowImageStyle, "overflowImageStyle");
        Intrinsics.d(addCardItem, "addCardItem");
        Intrinsics.d(onLogoutClick, "onLogoutClick");
        Intrinsics.d(onDefaultPaymentChanged, "onDefaultPaymentChanged");
        Intrinsics.d(onPayButtonClick, "onPayButtonClick");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1947902835);
        if ((i10 & 6) == 0) {
            i13 = i10 | ((i10 & 8) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 4 : 2);
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= c3507s2.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i13 |= (i10 & 512) == 0 ? c3507s2.f(kmpRememberMe) : c3507s2.h(kmpRememberMe) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= (i10 & 4096) == 0 ? c3507s2.f(pVar) : c3507s2.h(pVar) ? 2048 : 1024;
        }
        int i16 = i10 & 24576;
        int i17 = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        if (i16 == 0) {
            i13 |= c3507s2.h(onInfoClick) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c3507s2.f(str) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= (i10 & 2097152) == 0 ? c3507s2.f(pVar2) : c3507s2.h(pVar2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= (i10 & 16777216) == 0 ? c3507s2.f(pVar3) : c3507s2.h(pVar3) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= (i10 & 134217728) == 0 ? c3507s2.f(overflowImageStyle) : c3507s2.h(overflowImageStyle) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= c3507s2.h(list) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i14 = i11 | ((i11 & 8) == 0 ? c3507s2.f(addCardItem) : c3507s2.h(addCardItem) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c3507s2.h(onLogoutClick) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= (i11 & 512) == 0 ? c3507s2.f(pVar4) : c3507s2.h(pVar4) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c3507s2.g(z6) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c3507s2.h(onDefaultPaymentChanged)) {
                i17 = 16384;
            }
            i14 |= i17;
        }
        if ((i11 & 196608) == 0) {
            i14 |= c3507s2.h(c4557b) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= c3507s2.g(z10) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= (i11 & 16777216) == 0 ? c3507s2.f(aVar) : c3507s2.h(aVar) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            pVar6 = pVar5;
            i14 |= (i11 & 134217728) == 0 ? c3507s2.f(pVar6) : c3507s2.h(pVar6) ? 67108864 : 33554432;
        } else {
            pVar6 = pVar5;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= c3507s2.h(onPayButtonClick) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (c3507s2.h(paymentStateFlow) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if (c3507s2.N(i13 & 1, ((i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 3) == 2) ? false : true)) {
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(paymentStateFlow, c3507s2, i15 & 14);
            boolean z11 = ((CharSequence) pVar6.f17849b.f18696a.getValue()).length() > 0;
            if (z10 || z11) {
                c3507s2.W(-669102778);
                c3507s = c3507s2;
                d7 = p0.h.d(-1849181887, new R9.d(z11, pVar5, z10, aVar, onPayButtonClick, designTokens, b7), c3507s);
                c3507s.p(false);
            } else {
                c3507s2.W(-668282239);
                c3507s2.p(false);
                d7 = null;
                c3507s = c3507s2;
            }
            final C4557b c4557b2 = d7;
            im.c.d(list, str, null, designTokens, "rm_wallet_list_item_", c4557b2, null, c4557b, p0.h.d(-1112055898, new Function2() { // from class: R9.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C4557b d8;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C3507s c3507s3 = (C3507s) interfaceC3500o2;
                    if (c3507s3.N(intValue & 1, (intValue & 3) != 2)) {
                        SavedCardRowItem savedCardRowItem = addCardItem;
                        boolean areEqual = Intrinsics.areEqual(str, savedCardRowItem.getId());
                        Kj.n nVar = c4557b2;
                        if (nVar == null) {
                            c3507s3.W(2120989539);
                            c3507s3.p(false);
                            d8 = null;
                        } else {
                            c3507s3.W(2120989540);
                            d8 = p0.h.d(1359322841, new h(nVar, savedCardRowItem, 0), c3507s3);
                            c3507s3.p(false);
                        }
                        kc.d.l(designTokens, savedCardRowItem, areEqual, null, pVar4, z6, onDefaultPaymentChanged, "rm_set_default_card_checkbox", "rm_wallet_add_card", d8, null, false, false, null, c3507s3, DesignTokens.$stable | 113246208 | (SavedCardRowItem.$stable << 3), 0, 15368);
                    } else {
                        c3507s3.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), p0.h.d(805319527, new J9.f(designTokens, pVar2, pVar3, overflowImageStyle, onLogoutClick), c3507s), p0.h.d(-434522059, new R9.f(z5, kmpRememberMe, designTokens, pVar, onInfoClick), c3507s), null, c3507s, ((i13 >> 27) & 14) | 905994240 | ((i13 >> 12) & 112) | (DesignTokens.$stable << 9) | ((i13 << 9) & 7168) | ((i14 << 6) & 29360128), 6, 2116);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new R9.g(designTokens, z5, kmpRememberMe, pVar, onInfoClick, str, pVar2, pVar3, overflowImageStyle, list, addCardItem, onLogoutClick, pVar4, z6, onDefaultPaymentChanged, c4557b, z10, aVar, pVar5, onPayButtonClick, paymentStateFlow, i10, i11, i12);
        }
    }

    public static final String f(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        al.k k22 = al.m.k2(I.f14573a, type);
        return ((Class) al.m.m2(k22)).getName() + kotlin.text.p.i1(al.m.c2(k22), "[]");
    }

    public static String g(String str) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(new BigInteger("10".concat(str), 16).toByteArray());
            wrap.get();
            return String.format("%08x-%04x-%04x-%04x-%04x%08x", Integer.valueOf(wrap.order(ByteOrder.LITTLE_ENDIAN).getInt()), Short.valueOf(wrap.getShort()), Short.valueOf(wrap.getShort()), Short.valueOf(wrap.order(ByteOrder.BIG_ENDIAN).getShort()), Short.valueOf(wrap.getShort()), Integer.valueOf(wrap.getInt()));
        } catch (NumberFormatException | BufferUnderflowException unused) {
            return null;
        }
    }

    public static void h(InterfaceC0375h interfaceC0375h) {
        if (interfaceC0375h != null) {
            try {
                interfaceC0375h.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void i(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static final S.c j(InterfaceC0879n interfaceC0879n) {
        S.f fVar;
        R.a aVar = new R.a();
        AbstractC0882q.r(interfaceC0879n, V.c.f16416a, new B9.e(new B9.e(24, aVar), new C0230c(1, aVar, R.a.class, "addFilter", "addFilter$foundation_release(Lkotlin/jvm/functions/Function1;)V", 0, 7)));
        C5248F c5248f = new C5248F();
        C5248F c5248f2 = aVar.f13067a;
        Object[] objArr = c5248f2.f57893a;
        int i10 = c5248f2.f57894b;
        int i11 = 0;
        boolean z5 = true;
        S.b bVar = null;
        while (true) {
            fVar = S.f.f14628b;
            if (i11 >= i10) {
                break;
            }
            S.b bVar2 = (S.b) objArr[i11];
            if (!z5 || bVar2 != fVar) {
                if (bVar2 != fVar || bVar != fVar) {
                    if (bVar2 != fVar) {
                        C5248F c5248f3 = aVar.f13068b;
                        Object[] objArr2 = c5248f3.f57893a;
                        int i12 = c5248f3.f57894b;
                        for (int i13 = 0; i13 < i12; i13++) {
                            if (((Boolean) ((Function1) objArr2[i13]).invoke(bVar2)).booleanValue()) {
                            }
                        }
                    }
                    c5248f.g(bVar2);
                    z5 = false;
                    bVar = bVar2;
                }
                z5 = false;
                break;
            }
            i11++;
        }
        if (((S.b) (c5248f.d() ? null : c5248f.f57893a[c5248f.f57894b - 1])) == fVar) {
            c5248f.k(c5248f.f57894b - 1);
        }
        C3901b c3901b = c5248f.f57853c;
        if (c3901b == null) {
            c3901b = new C3901b(1, c5248f);
            c5248f.f57853c = c3901b;
        }
        return new S.c(c3901b);
    }

    public static final Type k(y yVar, boolean z5) {
        InterfaceC0849e b7 = yVar.b();
        if (b7 instanceof z) {
            return new G((z) b7);
        }
        if (!(b7 instanceof InterfaceC0848d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + yVar);
        }
        InterfaceC0848d interfaceC0848d = (InterfaceC0848d) b7;
        Class B10 = z5 ? A2.k.B(interfaceC0848d) : A2.k.A(interfaceC0848d);
        List e10 = yVar.e();
        if (e10.isEmpty()) {
            return B10;
        }
        if (!B10.isArray()) {
            return o(B10, e10);
        }
        if (B10.getComponentType().isPrimitive()) {
            return B10;
        }
        B b8 = (B) CollectionsKt.t0(e10);
        if (b8 == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + yVar);
        }
        C c2 = b8.f14556a;
        y yVar2 = b8.f14557b;
        int i10 = c2 == null ? -1 : H.f14572a[c2.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return B10;
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(yVar2);
        Type k10 = k(yVar2, false);
        return k10 instanceof Class ? B10 : new C0845a(k10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] l(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            jArr[i10] = iArr[i10];
        }
        return jArr;
    }

    public static void m(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    public static void n(C4002b c4002b, C4003c c4003c, int i10) {
        byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        while (i10 > 0) {
            int min = Math.min(i10, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            int read = c4002b.read(bArr, 0, min);
            if (read != min) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i10 -= read;
            c4003c.write(bArr, 0, read);
        }
    }

    public static final F o(Class cls, List list) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault3);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(w((B) it.next()));
            }
            return new F(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(w((B) it2.next()));
            }
            return new F(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        F o3 = o(declaringClass, list.subList(length, list.size()));
        List subList = list.subList(0, length);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(subList, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
        Iterator it3 = subList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(w((B) it3.next()));
        }
        return new F(cls, o3, arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap p(java.lang.String r8) {
        /*
            java.lang.String r0 = "BitmapLoader"
            java.lang.String r1 = "Download failed: "
            java.lang.String r2 = "Rejected non-http(s) vendor logo URL: "
            r3 = 0
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            java.lang.String r5 = r4.getProtocol()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            if (r5 == 0) goto L24
            java.util.Locale r6 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            java.lang.String r5 = r5.toLowerCase(r6)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            java.lang.String r6 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.c(r5, r6)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            goto L25
        L1e:
            r8 = move-exception
            goto L9a
        L21:
            r2 = move-exception
            r4 = r3
            goto L8b
        L24:
            r5 = r3
        L25:
            java.lang.String r6 = "http"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            if (r6 != 0) goto L3d
            java.lang.String r6 = "https"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            if (r5 != 0) goto L3d
            java.lang.String r2 = r2.concat(r8)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            android.util.Log.w(r0, r2)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            return r3
        L3d:
            java.net.URLConnection r2 = r4.openConnection()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            java.lang.String r4 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.Intrinsics.b(r2, r4)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r4 = 15000(0x3a98, float:2.102E-41)
            r2.setConnectTimeout(r4)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r2.setReadTimeout(r4)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r4 = 1
            r2.setDoInput(r4)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r2.setInstanceFollowRedirects(r4)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r2.connect()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            int r4 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 == r5) goto L66
            r2.disconnect()
            return r3
        L66:
            java.io.InputStream r4 = r2.getInputStream()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r4)     // Catch: java.lang.Throwable -> L84
            P4.y.A(r4, r3)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            if (r5 == 0) goto L80
            android.graphics.Bitmap r3 = L(r5)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            goto L80
        L78:
            r8 = move-exception
            r3 = r2
            goto L9a
        L7b:
            r4 = move-exception
            r7 = r4
            r4 = r2
            r2 = r7
            goto L8b
        L80:
            r2.disconnect()
            return r3
        L84:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L86
        L86:
            r6 = move-exception
            P4.y.A(r4, r5)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            throw r6     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
        L8b:
            java.lang.String r8 = r1.concat(r8)     // Catch: java.lang.Throwable -> L98
            android.util.Log.e(r0, r8, r2)     // Catch: java.lang.Throwable -> L98
            if (r4 == 0) goto L97
            r4.disconnect()
        L97:
            return r3
        L98:
            r8 = move-exception
            r3 = r4
        L9a:
            if (r3 == 0) goto L9f
            r3.disconnect()
        L9f:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Rj.J.p(java.lang.String):android.graphics.Bitmap");
    }

    public static long q(le.n nVar) {
        long j10 = 8;
        if (!(nVar instanceof le.i) && !(nVar instanceof le.o)) {
            if (nVar instanceof le.a) {
                j10 = 4;
            } else {
                if (!(nVar instanceof le.v)) {
                    throw new IllegalArgumentException("Unknown leaf node type: " + nVar.getClass());
                }
                j10 = ((le.v) nVar).f51423c.length() + 2;
            }
        }
        if (nVar.f51410a.isEmpty()) {
            return j10;
        }
        return q((le.n) nVar.f51410a) + j10 + 24;
    }

    public static long r(le.r rVar) {
        if (rVar.isEmpty()) {
            return 4L;
        }
        if (rVar.F0()) {
            return q((le.n) rVar);
        }
        ge.k.b("Unexpected node type: " + rVar.getClass(), rVar instanceof le.f);
        Iterator it = rVar.iterator();
        long j10 = 1;
        while (it.hasNext()) {
            j10 = j10 + r5.f51415a.f51393a.length() + 4 + r(((le.p) it.next()).f51416b);
        }
        if (rVar.j0().isEmpty()) {
            return j10;
        }
        return q((le.n) rVar.j0()) + j10 + 12;
    }

    public static final void s(long j10, byte[] bArr, int i10, int i11, int i12) {
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = kotlin.text.d.f50933a[(int) ((j10 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            bArr[i10] = (byte) (i15 >> 8);
            i10 += 2;
            bArr[i16] = (byte) i15;
            if (i13 == i14) {
                return;
            } else {
                i13--;
            }
        }
    }

    public static C1625g0 t(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
        C1631j0 c1631j0 = (C1631j0) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
        C1631j0 c1631j02 = (C1631j0) obj3;
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj4).booleanValue();
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj5).longValue();
        Object obj6 = list.get(5);
        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj6).doubleValue();
        Object obj7 = list.get(6);
        Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        C1646r0 c1646r0 = (C1646r0) obj7;
        Object obj8 = list.get(7);
        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue2 = ((Double) obj8).doubleValue();
        Object obj9 = list.get(8);
        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
        return new C1625g0(booleanValue, c1631j0, c1631j02, booleanValue2, longValue, doubleValue, c1646r0, doubleValue2, (String) obj9);
    }

    public static ei.b u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.CacheRetrievalType");
        C3217a c3217a = (C3217a) list.get(1);
        Object obj2 = list.get(2);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        return new ei.b((ei.c) obj, c3217a, (List) obj2);
    }

    public static final Type w(B b7) {
        C c2 = b7.f14556a;
        if (c2 == null) {
            return K.f14576c;
        }
        y yVar = b7.f14557b;
        Intrinsics.checkNotNull(yVar);
        int ordinal = c2.ordinal();
        if (ordinal == 0) {
            return k(yVar, true);
        }
        if (ordinal == 1) {
            return new K(null, k(yVar, true));
        }
        if (ordinal == 2) {
            return new K(k(yVar, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final long x(int i10, byte[] bArr) {
        return (bArr[i10 + 7] & 255) | ((bArr[i10] & 255) << 56) | ((bArr[i10 + 1] & 255) << 48) | ((bArr[i10 + 2] & 255) << 40) | ((bArr[i10 + 3] & 255) << 32) | ((bArr[i10 + 4] & 255) << 24) | ((bArr[i10 + 5] & 255) << 16) | ((bArr[i10 + 6] & 255) << 8);
    }

    public static Object y(Future future) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th2) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final int z() {
        Oj.d dVar = Oj.e.f11472a;
        if (Integer.compareUnsigned(127, 0) > 0) {
            return UInt.m78constructorimpl(Oj.e.f11473b.d(LinearLayoutManager.INVALID_OFFSET, -2147483521) ^ LinearLayoutManager.INVALID_OFFSET);
        }
        throw new IllegalArgumentException(Vb.c.d(new UInt(0), new UInt(127)).toString());
    }

    public abstract void v(Tc.t tVar, float f6, float f10);
}

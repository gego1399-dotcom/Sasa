package x8;

import A.AbstractC0032a;
import A.B;
import A0.C0070n;
import A0.M;
import A0.T;
import Ck.f;
import Cm.l;
import D.C0230c;
import D.C0248v;
import D.I;
import Fi.AbstractC0378c;
import Fi.C;
import Fi.InterfaceC0391p;
import Gk.e;
import H7.b;
import I.AbstractC0467j;
import I.C0462e;
import I.C0475s;
import I.g0;
import I.i0;
import N3.g;
import P.C0651a;
import P.RunnableC0674s;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.C0988s;
import Xj.d;
import a1.C1108h;
import aa.C1135a;
import aa.C1138d;
import ak.InterfaceC1168L;
import ak.InterfaceC1186e;
import am.y;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import b9.C1483C;
import b9.C1485E;
import bh.C1524b;
import ci.B0;
import ci.C0;
import com.adjust.sdk.Constants;
import com.bumptech.glide.c;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.O2;
import com.talabat.R;
import d1.x;
import d9.AbstractC2870b;
import d9.C2876h;
import de.C2957h;
import e.C3077C;
import e0.AbstractC3091a1;
import ea.AbstractC3190a;
import em.C3224a;
import f9.C3285e;
import gl.C3434V;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import ii.C3767b;
import io.sentry.C3889v;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import kotlin.text.p;
import le.h;
import le.j;
import le.r;
import le.v;
import n7.InterfaceC4344b;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import pi.C4590a;
import pi.C4591b;
import pi.C4592c;
import pi.C4595f;
import pl.AbstractC4610j;
import pl.InterfaceC4609i;
import q1.AbstractC4629a;
import q1.q;
import q1.s;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4828i;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import ya.o;
import za.i;
import zk.C5431b;
import zk.C5435f;

/* renamed from: x8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5192a {
    public static final PublicKey A(String str) {
        byte[] decode = Base64.decode(p.k1(p.k1(p.k1(str, "\n", ""), "-----BEGIN PUBLIC KEY-----", ""), "-----END PUBLIC KEY-----", ""), 0);
        Intrinsics.c(decode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode));
        Intrinsics.c(generatePublic, "kf.generatePublic(x509publicKey)");
        return generatePublic;
    }

    public static final String B(String kid) {
        Intrinsics.d(kid, "kid");
        HashSet hashSet = o.f58431a;
        URL url = new URL(Constants.SCHEME, Intrinsics.j(o.f58444p, "www."), "/.well-known/oauth/openid/keys/");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        o.c().execute(new RunnableC0674s(url, objectRef, kid, reentrantLock, newCondition, 1));
        reentrantLock.lock();
        try {
            newCondition.await(5000L, TimeUnit.MILLISECONDS);
            reentrantLock.unlock();
            return (String) objectRef.f50892a;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static byte[] C(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            int length = upperCase.length() / 2;
            byte[] bArr = new byte[length];
            try {
                byte[] bytes = upperCase.getBytes(Constants.ENCODING);
                for (int i10 = 0; i10 < length; i10++) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("0x");
                    int i11 = i10 * 2;
                    sb2.append(new String(new byte[]{bytes[i11]}, Constants.ENCODING));
                    bArr[i10] = (byte) (((byte) (Byte.decode(sb2.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i11 + 1]}, Constants.ENCODING)).byteValue());
                }
                return bArr;
            } catch (UnsupportedEncodingException | NumberFormatException e10) {
                i.f("HexUtil", "hex string 2 byte array exception : " + e10.getMessage());
                return new byte[0];
            }
        } catch (Throwable th2) {
            i.f("HexUtil", "hex string toUpperCase exception : " + th2.getMessage());
            return new byte[0];
        }
    }

    public static boolean D(int i10) {
        if (i10 == 0) {
            return false;
        }
        ThreadLocal threadLocal = I1.a.f6915a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i10);
        int green = Color.green(i10);
        int blue = Color.blue(i10);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d7 = red / 255.0d;
        double pow = d7 < 0.04045d ? d7 / 12.92d : Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
        double d8 = green / 255.0d;
        double pow2 = d8 < 0.04045d ? d8 / 12.92d : Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
        double d10 = blue / 255.0d;
        double pow3 = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
        double d11 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
        dArr[1] = d11;
        dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
        return d11 / 100.0d > 0.5d;
    }

    public static boolean E(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C3889v) it.next()).f49629a.equalsIgnoreCase(null)) {
                return true;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((C3889v) it2.next()).b(null)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean F(InterfaceC1168L interfaceC1168L) {
        Intrinsics.d(interfaceC1168L, "<this>");
        return interfaceC1168L.g() == null;
    }

    public static final boolean G(InterfaceC1186e interfaceC1186e) {
        LinkedHashSet linkedHashSet = d.f18393a;
        if (!f.l(interfaceC1186e)) {
            return false;
        }
        LinkedHashSet linkedHashSet2 = d.f18393a;
        C5431b f6 = e.f(interfaceC1186e);
        return CollectionsKt.D(linkedHashSet2, f6 != null ? f6.f() : null);
    }

    public static boolean H(r rVar) {
        if (rVar.j0().isEmpty()) {
            return rVar.isEmpty() || (rVar instanceof le.i) || (rVar instanceof v) || (rVar instanceof h);
        }
        return false;
    }

    public static int I(float f6, int i10, int i11) {
        return I1.a.b(I1.a.d(i11, Math.round(Color.alpha(i11) * f6)), i10);
    }

    public static r J(C2957h c2957h, Object obj) {
        String str;
        j jVar = j.f51404e;
        r f6 = k.f(obj, jVar);
        if (f6 instanceof le.o) {
            f6 = new le.i(Double.valueOf(((le.o) f6).f51412c), jVar);
        }
        if (H(f6)) {
            return f6;
        }
        StringBuilder sb2 = new StringBuilder();
        if (c2957h != null) {
            str = "Path '" + c2957h + "'";
        } else {
            str = "Node";
        }
        throw new Yd.d(B.q(sb2, str, " contains invalid priority: Must be a string, double, ServerValue, or null"));
    }

    public static String K(InterfaceC4609i interfaceC4609i, Charset charset, int i10) {
        if ((i10 & 1) != 0) {
            charset = kotlin.text.a.f50919a;
        }
        Intrinsics.d(interfaceC4609i, "<this>");
        Intrinsics.d(charset, "charset");
        return Intrinsics.areEqual(charset, kotlin.text.a.f50919a) ? AbstractC4610j.b(interfaceC4609i) : com.bumptech.glide.d.q(charset.newDecoder(), interfaceC4609i);
    }

    public static C4590a L(C4595f c4595f, Function1 function1) {
        InterfaceC0391p headers = c4595f.d().a();
        Intrinsics.d(c4595f, "<this>");
        Intrinsics.d(headers, "headers");
        C4590a c4590a = new C4590a(c4595f.f54013a);
        c4590a.f54014b = new C4591b(c4590a, c4595f.c(), 0);
        c4590a.f54015c = new C4592c(c4590a, c4595f.d(), function1, headers);
        return c4590a;
    }

    public static g M(g gVar, String[] strArr, Map map) {
        int i10 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i10 < length) {
                    gVar2.a((g) map.get(strArr[i10]));
                    i10++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    gVar.a((g) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return gVar;
    }

    public static final byte[] N(String str, Charset charset) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(charset, "charset");
        Charset charset2 = kotlin.text.a.f50919a;
        if (!Intrinsics.areEqual(charset, charset2)) {
            return c.p(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        kotlin.collections.o.c(0, length, str.length());
        CharsetEncoder newEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer encode = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (encode.hasArray() && encode.arrayOffset() == 0) {
            int remaining = encode.remaining();
            byte[] array = encode.array();
            Intrinsics.checkNotNull(array);
            if (remaining == array.length) {
                byte[] array2 = encode.array();
                Intrinsics.checkNotNull(array2);
                return array2;
            }
        }
        byte[] bArr = new byte[encode.remaining()];
        encode.get(bArr);
        return bArr;
    }

    public static final double O(long j10) {
        return ((j10 >>> 11) * 2048) + (j10 & 2047);
    }

    public static final boolean P(PublicKey publicKey, String data, String signature) {
        Intrinsics.d(data, "data");
        Intrinsics.d(signature, "signature");
        try {
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKey);
            byte[] bytes = data.getBytes(kotlin.text.a.f50919a);
            Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
            signature2.update(bytes);
            byte[] decode = Base64.decode(signature, 8);
            Intrinsics.c(decode, "decode(signature, Base64.URL_SAFE)");
            return signature2.verify(decode);
        } catch (Exception unused) {
            return false;
        }
    }

    public static List Q(Throwable th2) {
        if (th2 instanceof C3767b) {
            C3767b c3767b = (C3767b) th2;
            return CollectionsKt.listOf(c3767b.f47182a, c3767b.f47183b, null);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static String R(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b7 : bArr) {
            if (b7 == 34) {
                sb2.append("\\\"");
            } else if (b7 == 39) {
                sb2.append("\\'");
            } else if (b7 != 92) {
                switch (b7) {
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
                        if (b7 < 32 || b7 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b7 >>> 6) & 3) + 48));
                            sb2.append((char) (((b7 >>> 3) & 7) + 48));
                            sb2.append((char) ((b7 & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) b7);
                            break;
                        }
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static final C0248v a(float f6, long j10) {
        return new C0248v(f6, new T(j10));
    }

    public static final void b(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1054197894);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            G7.e eVar = new G7.e(injector);
            String concat = "CardNumberViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            G7.d dVar = (G7.d) AbstractC4629a.i(w.f50902a.b(I7.a.class), a2, concat, eVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            boolean z5 = dVar instanceof I7.a;
            String str = z5 ? "card_number_input" : dVar instanceof b ? "card_holder_name_input" : dVar instanceof L7.a ? "expiry_date_input" : dVar instanceof J7.a ? "cvv_input" : null;
            if (z5) {
                c3507s.W(-1386530849);
                l.g((I7.a) dVar, c3507s, 0);
                c3507s.p(false);
            } else {
                c3507s.W(-1386447707);
                C1135a y6 = dVar.y();
                Y9.a x10 = dVar.x();
                boolean h6 = c3507s.h(dVar);
                Object K5 = c3507s.K();
                W w6 = C3498n.f45850a;
                if (h6 || K5 == w6) {
                    K5 = new C0230c(dVar, 1);
                    c3507s.g0(K5);
                }
                InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K5;
                boolean h10 = c3507s.h(dVar);
                Object K9 = c3507s.K();
                if (h10 || K9 == w6) {
                    K9 = new C0230c(dVar, 2);
                    c3507s.g0(K9);
                }
                k.e(y6, x10, (Function1) ((InterfaceC0851g) K9), (Function1) interfaceC0851g, str, c3507s, 0, 0);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 1);
        }
    }

    public static final void c(C2876h c2876h, c9.c cVar, boolean z5, Function0 function0, C1483C c1483c, C1483C c1483c2, C1483C c1483c3, boolean z6, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1218963081);
        int i11 = i10 | (c3507s.h(c2876h) ? 4 : 2) | (c3507s.g(z5) ? 256 : 128) | (c3507s.h(function0) ? 2048 : 1024) | (c3507s.f(c1483c) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s.f(c1483c2) ? 131072 : 65536) | (c3507s.f(c1483c3) ? 1048576 : 524288) | (c3507s.g(z6) ? 8388608 : 4194304) | (c3507s.h(function1) ? 67108864 : 33554432);
        if (!c3507s.N(i11 & 1, (38347923 & i11) != 38347922)) {
            c3507s.Q();
        } else if (z5) {
            c3507s.W(-180308151);
            C4834o c4834o = C4834o.f54997a;
            AbstractC3091a1.a(androidx.compose.foundation.layout.c.k(c4834o, 32), AbstractC2870b.h(cVar), BitmapDescriptorFactory.HUE_RED, M.d(cVar.f23613a.f23611l), 0, c3507s, 6);
            c.d(c2876h.a((y) W8.d.m.getValue(), c3507s, (i11 << 3) & 112), cVar, androidx.compose.ui.platform.a.a(c4834o, "rm_challenge_different_method_button"), function0, c3507s, (i11 & 7168) | 432);
            c3507s.p(false);
        } else {
            c3507s.W(-179828147);
            int i12 = i11 & 126;
            int i13 = i11 >> 6;
            k.b(c2876h, cVar, c1483c, c1483c2, c1483c3, z6, function1, c3507s, (i13 & 3670016) | i12 | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13));
            c3507s = c3507s;
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H9.i(c2876h, cVar, z5, function0, c1483c, c1483c2, c1483c3, z6, function1, i10);
        }
    }

    public static final void d(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1306668090);
        if (c3507s.N(i10 & 1, i10 != 0)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                C3224a c3224a = V8.a.f16904e;
                A8.a aVar = c3224a != null ? c3224a.f44247a : null;
                if (aVar == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K5 = (C2876h) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(C2876h.class), null);
                    c3507s.g0(K5);
                } catch (Exception e10) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C2876h.class).v(), ": ", e10.getMessage()));
                }
            }
            C2876h c2876h = (C2876h) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                C3224a c3224a2 = V8.a.f16904e;
                A8.a aVar2 = c3224a2 != null ? c3224a2.f44247a : null;
                if (aVar2 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K9 = (c9.c) ((nm.a) aVar2.f693e).f53315d.a(w.f50902a.b(c9.c.class), null);
                    c3507s.g0(K9);
                } catch (Exception e11) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(c9.c.class).v(), ": ", e11.getMessage()));
                }
            }
            c9.c cVar = (c9.c) K9;
            Object K10 = c3507s.K();
            if (K10 == w6) {
                C3224a c3224a3 = V8.a.f16904e;
                A8.a aVar3 = c3224a3 != null ? c3224a3.f44247a : null;
                if (aVar3 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K10 = (C1485E) ((nm.a) aVar3.f693e).f53315d.a(w.f50902a.b(C1485E.class), null);
                    c3507s.g0(K10);
                } catch (Exception e12) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C1485E.class).v(), ": ", e12.getMessage()));
                }
            }
            C1485E c1485e = (C1485E) K10;
            Object K11 = c3507s.K();
            if (K11 == w6) {
                C3224a c3224a4 = V8.a.f16904e;
                A8.a aVar4 = c3224a4 != null ? c3224a4.f44247a : null;
                if (aVar4 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K11 = (T8.a) ((nm.a) aVar4.f693e).f53315d.a(w.f50902a.b(T8.a.class), null);
                    c3507s.g0(K11);
                } catch (Exception e13) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(T8.a.class).v(), ": ", e13.getMessage()));
                }
            }
            T8.a aVar5 = (T8.a) K11;
            boolean f6 = c3507s.f((String) androidx.compose.runtime.d.b(aVar5.f15670b, c3507s, 0).getValue()) | c3507s.f((String) androidx.compose.runtime.d.b(aVar5.f15672d, c3507s, 0).getValue());
            Object K12 = c3507s.K();
            if (f6 || K12 == w6) {
                C3224a c3224a5 = V8.a.f16904e;
                A8.a aVar6 = c3224a5 != null ? c3224a5.f44247a : null;
                if (aVar6 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K12 = (C3285e) ((nm.a) aVar6.f693e).f53315d.a(w.f50902a.b(C3285e.class), null);
                    c3507s.g0(K12);
                } catch (Exception e14) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C3285e.class).v(), ": ", e14.getMessage()));
                }
            }
            C3285e c3285e = (C3285e) K12;
            Z8.c cVar2 = (Z8.c) androidx.compose.runtime.d.b(new C3434V(c3285e.f44638B), c3507s, 0).getValue();
            C1483C c1483c = cVar2.f19162c;
            C1483C c1483c2 = cVar2.f19163d;
            C1483C c1483c3 = cVar2.f19161b;
            boolean z5 = cVar2.f19164e;
            boolean z6 = c1485e.f22899i;
            boolean h6 = c3507s.h(c3285e);
            Object K13 = c3507s.K();
            if (h6 || K13 == w6) {
                K13 = new O2(1, c3285e, C3285e.class, "createChallenge", "createChallenge$rememberme_release(Lcom/checkout/components/kmp/rememberme/shared/model/Hint;)V", 0, 11);
                c3507s.g0(K13);
            }
            InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K13;
            boolean h10 = c3507s.h(c3285e);
            Object K14 = c3507s.K();
            if (h10 || K14 == w6) {
                K14 = new I(0, c3285e, C3285e.class, "cancelChallengeRequest", "cancelChallengeRequest$rememberme_release()V", 0, 16);
                c3507s.g0(K14);
            }
            c(c2876h, cVar, z5, (Function0) ((InterfaceC0851g) K14), c1483c3, c1483c, c1483c2, z6, (Function1) interfaceC0851g, c3507s, 48);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new x(i10, 16);
        }
    }

    public static final void e(G9.b bVar, DesignTokens designTokens, Function0 onChangeClick, Function0 onInfoClick, Function0 function0, boolean z5, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Function0 function02;
        boolean z6;
        boolean z10;
        G9.b bVar2 = bVar;
        Function0 onContinueWithoutSavedDetailsClick = function0;
        W9.p pVar = bVar2.f5685k;
        W9.p pVar2 = bVar2.f5684j;
        Intrinsics.d(onChangeClick, "onChangeClick");
        Intrinsics.d(onInfoClick, "onInfoClick");
        Intrinsics.d(onContinueWithoutSavedDetailsClick, "onContinueWithoutSavedDetailsClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1196128949);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(bVar2) : c3507s.h(bVar2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(onChangeClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(onInfoClick) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(onContinueWithoutSavedDetailsClick) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.g(z5) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.h(c4557b) ? 1048576 : 524288;
        }
        int i12 = i11;
        if (c3507s.N(i12 & 1, (599187 & i12) != 599186)) {
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0462e c0462e = AbstractC0467j.f6827c;
            C0475s a2 = I.r.a(c0462e, C4822c.m, c3507s, 0);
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
            C0872i d7 = q.d(c0876k, c3507s, a2, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s, hashCode, d7);
            }
            C0872i c0872i = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i);
            Utils utils = Utils.INSTANCE;
            InterfaceC4837r d8 = androidx.compose.foundation.a.a(fillElement, M.d(utils.backgroundColor(designTokens)), utils.toFormShape(designTokens)).d(new BorderModifierNodeElement(1, new T(M.d(utils.borderColor(designTokens))), utils.toFormShape(designTokens)));
            C0475s a10 = I.r.a(c0462e, C4822c.n, c3507s, 48);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, d8);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d10 = q.d(c0876k, c3507s, a10, c3507s, l11);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                s.b(hashCode2, c3507s, hashCode2, d10);
            }
            C3474b.q(c3507s, c4, c0872i);
            float f6 = 12;
            float f10 = 16;
            float f11 = 8;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r h6 = androidx.compose.foundation.layout.b.h(c4834o, f10, f6, f11, f6);
            C4828i c4828i = C4822c.f54981k;
            i0 a11 = g0.a(AbstractC0467j.f6825a, c4828i, c3507s, 48);
            int hashCode3 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l12 = c3507s.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s, h6);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d11 = q.d(c0876k, c3507s, a11, c3507s, l12);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode3))) {
                s.b(hashCode3, c3507s, hashCode3, d11);
            }
            C3474b.q(c3507s, c10, c0872i);
            C1138d c1138d = pVar2.f17848a;
            InterfaceC4837r interfaceC4837r = c1138d.f19884a;
            if (!(((double) 1.0f) > 0.0d)) {
                J.a.a("invalid weight; must be greater than zero");
            }
            Ol.d.c(C1138d.a(c1138d, interfaceC4837r.d(new LayoutWeightElement(1.0f, true)), null, 126), pVar2.f17849b, c3507s, 0);
            C1138d c1138d2 = pVar.f17848a;
            function02 = onChangeClick;
            Ol.d.c(C1138d.a(c1138d2, androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.e(androidx.compose.foundation.layout.b.e(androidx.compose.ui.platform.a.a(c1138d2.f19884a, "rm_auth_close"), 6), null, new C1108h(0), function02, 11), f11, 2), null, 126), pVar.f17849b, c3507s, 0);
            c3507s.p(true);
            int i13 = i12 >> 3;
            int i14 = DesignTokens.$stable | (i13 & 14);
            kotlin.jvm.internal.j.d(designTokens, c3507s, i14);
            c4557b.invoke(c3507s, Integer.valueOf((i12 >> 18) & 14));
            if (z5) {
                z6 = false;
                z10 = true;
                bVar2 = bVar;
                c3507s.W(-1292576615);
            } else {
                c3507s.W(-1289344121);
                kotlin.jvm.internal.j.d(designTokens, c3507s, i14);
                InterfaceC4837r d12 = androidx.compose.foundation.layout.b.e(c4834o, f10).d(fillElement);
                i0 a12 = g0.a(AbstractC0467j.f6830f, c4828i, c3507s, 54);
                int hashCode4 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l13 = c3507s.l();
                InterfaceC4837r c11 = AbstractC4820a.c(c3507s, d12);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C0872i d13 = q.d(c0876k, c3507s, a12, c3507s, l13);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode4))) {
                    s.b(hashCode4, c3507s, hashCode4, d13);
                }
                C3474b.q(c3507s, c11, c0872i);
                com.bumptech.glide.d.b(designTokens, null, c3507s, i14);
                bVar2 = bVar;
                c.a(designTokens, bVar2.f5687o, onInfoClick, null, c3507s, i14 | (i13 & 896));
                z10 = true;
                c3507s.p(true);
                z6 = false;
            }
            c3507s.p(z6);
            c3507s.p(z10);
            onContinueWithoutSavedDetailsClick = function0;
            k.c(bVar2.f5688p, onContinueWithoutSavedDetailsClick, c3507s, (i12 >> 9) & 112);
            c3507s.p(z10);
        } else {
            function02 = onChangeClick;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I9.p(bVar2, designTokens, function02, onInfoClick, onContinueWithoutSavedDetailsClick, z5, c4557b, i10);
        }
    }

    public static final void f(long j10, C1138d style, Y9.d state, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-751533692);
        int i11 = i10 | (c3507s.e(j10) ? 4 : 2) | (c3507s.f(style) ? 32 : 16) | (c3507s.f(state) ? 256 : 128);
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            C4828i c4828i = C4822c.f54981k;
            float f6 = AbstractC3190a.f44010b;
            InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
            i0 a2 = g0.a(AbstractC0467j.g(f6), c4828i, c3507s, 48);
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
            K0.c.c(Ol.d.G(R.drawable.cko_ic_error, c3507s, 0), ((Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b)).getString(R.string.cko_content_description_error_icon), null, null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(j10, 5), c3507s, 0, 60);
            Ol.d.c(style, state, c3507s, (i11 >> 3) & 126);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0651a(j10, style, state, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0107, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11.K(), java.lang.Integer.valueOf(r12)) == false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(int r22, W9.e r23, W9.e r24, java.lang.String r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function0 r27, h0.InterfaceC3500o r28, int r29) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.AbstractC5192a.g(int, W9.e, W9.e, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, h0.o, int):void");
    }

    public static final void h(InterfaceC4837r interfaceC4837r, androidx.compose.runtime.e eVar, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C4557b c4557b2 = U.k.f15938a;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-714464401);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(eVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(c4557b2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(c4557b) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = androidx.compose.runtime.d.i(null, W.f45773c);
                c3507s.g0(K5);
            }
            W.c j10 = j(c4557b2, c3507s, (i11 >> 6) & 14);
            C3474b.a(eVar.a(j10), p0.h.d(274270255, new W.d(interfaceC4837r, (InterfaceC3475b0) K5, c4557b, j10), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(interfaceC4837r, eVar, c4557b, i10);
        }
    }

    public static void i(C3077C c3077c, e.p pVar, Function1 function1) {
        Intrinsics.d(c3077c, "<this>");
        c3077c.a(pVar, new C0988s(function1));
    }

    public static final W.c j(C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        boolean z5 = (((i10 & 14) ^ 6) > 4 && ((C3507s) interfaceC3500o).f(c4557b)) || (i10 & 6) == 4;
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (z5 || K5 == w6) {
            K5 = new W.c(c4557b);
            c3507s.g0(K5);
        }
        W.c cVar = (W.c) K5;
        boolean f6 = c3507s.f(cVar);
        Object K9 = c3507s.K();
        if (f6 || K9 == w6) {
            K9 = new B9.e(28, cVar);
            c3507s.g0(K9);
        }
        C3474b.d(cVar, (Function1) K9, c3507s);
        return cVar;
    }

    public static String k(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static final Fi.B m(Fi.q qVar) {
        int collectionSizeOrDefault;
        Fi.q qVar2 = new Fi.q(1);
        for (String str : ((Map) qVar.f1059a).keySet()) {
            List B22 = qVar.B2(str);
            if (B22 == null) {
                B22 = CollectionsKt.emptyList();
            }
            String d7 = AbstractC0378c.d(0, 0, 15, str);
            List list = B22;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC0378c.d(0, 0, 11, (String) it.next()));
            }
            qVar2.G0(d7, arrayList);
        }
        Map values = (Map) qVar2.f1059a;
        Intrinsics.d(values, "values");
        return new C(values);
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
        throw new UnsupportedOperationException("Method not decompiled: x8.AbstractC5192a.n(java.lang.Object, java.lang.Object):boolean");
    }

    public static int o(Object obj) {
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
                i11 = (i11 * 31) + o(objArr[i10]);
                i10++;
            }
            return i11;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i11 = (i11 * 31) + o(it.next());
            }
            return i11;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                i10 += o(entry.getValue()) ^ (o(entry.getKey()) * 31);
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

    public static boolean p(double d7, double d8) {
        if ((d7 == 0.0d ? 0.0d : d7) == (d8 != 0.0d ? d8 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d7) && Double.isNaN(d8);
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

    public static ai.s r(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj2).longValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        return new ai.s((String) obj, longValue, ((Boolean) obj3).booleanValue());
    }

    public static C1524b s(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        return new C1524b(longValue, ((Boolean) obj2).booleanValue(), (String) list.get(2), (String) list.get(3));
    }

    public static ci.W t(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraPosition");
        return new ci.W((ci.T) obj);
    }

    public static B0 u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPatternItemType");
        return new B0((C0) obj, (Double) list.get(1));
    }

    public static ji.s v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        return new ji.s(((Long) obj).longValue());
    }

    public static C5435f x() {
        return Zj.a.f19331e;
    }

    public static int y(Context context, int i10, int i11) {
        Integer num;
        TypedValue I10 = kc.d.I(context, i10);
        if (I10 != null) {
            int i12 = I10.resourceId;
            num = Integer.valueOf(i12 != 0 ? context.getColor(i12) : I10.data);
        } else {
            num = null;
        }
        return num != null ? num.intValue() : i11;
    }

    public static int z(View view, int i10) {
        Context context = view.getContext();
        TypedValue K5 = kc.d.K(view.getContext(), i10, view.getClass().getCanonicalName());
        int i11 = K5.resourceId;
        return i11 != 0 ? context.getColor(i11) : K5.data;
    }

    public abstract boolean l(R0.g gVar);

    public abstract Object w(R0.g gVar);
}

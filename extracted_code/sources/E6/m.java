package E6;

import C2.M;
import C2.P;
import D4.AbstractC0258f;
import L.C0564g;
import S0.C0889y;
import ac.HandlerC1144e;
import android.content.res.ColorStateList;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.SparseArray;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.recaptcha.internal.C2471k7;
import com.google.android.recaptcha.internal.C2496n5;
import com.google.android.recaptcha.internal.InterfaceC2414e4;
import com.google.android.recaptcha.internal.M6;
import hd.AbstractC3588u;
import hd.K;
import hd.o0;
import i.C3623j;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;
import y.C5263f;

/* loaded from: classes3.dex */
public final class m implements k3.i, InterfaceC2414e4 {

    /* renamed from: a, reason: collision with root package name */
    public int f4070a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4071b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4072c;

    public m(C0889y c0889y) {
        this.f4070a = -1;
        this.f4071b = new byte[8];
        this.f4072c = c0889y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x021b, code lost:
    
        r0 = new Y.i();
        r0.f18534a = new int[]{r6, r5, r12};
        r0.f18535b = new float[]{com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x022f, code lost:
    
        r0 = new Y.i();
        r0.f18534a = new int[]{r6, r12};
        r15 = 2;
        r0.f18535b = new float[]{com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, 1.0f};
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0213, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01da, code lost:
    
        if (r13.size() <= 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01dc, code lost:
    
        r0 = new Y.i();
        r1 = r13.size();
        r0.f18534a = new int[r1];
        r0.f18535b = new float[r1];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ee, code lost:
    
        if (r2 >= r1) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01f0, code lost:
    
        ((int[]) r0.f18534a)[r2] = ((java.lang.Integer) r13.get(r2)).intValue();
        ((float[]) r0.f18535b)[r2] = ((java.lang.Float) r7.get(r2)).floatValue();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0214, code lost:
    
        if (r0 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0216, code lost:
    
        r14 = 1;
        r15 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0243, code lost:
    
        if (r11 == r14) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0245, code lost:
    
        if (r11 == r15) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0247, code lost:
    
        r16 = (int[]) r0.f18534a;
        r17 = (float[]) r0.f18535b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0255, code lost:
    
        if (r10 == r14) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0257, code lost:
    
        if (r10 == r15) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0259, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x026c, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r16, r17, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02b5, code lost:
    
        return new E6.m(r11, (android.content.res.ColorStateList) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0266, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0269, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0270, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, (int[]) r0.f18534a, (float[]) r0.f18535b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0282, code lost:
    
        if (r25 <= com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0284, code lost:
    
        r20 = (int[]) r0.f18534a;
        r21 = (float[]) r0.f18535b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0293, code lost:
    
        if (r10 == 1) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0296, code lost:
    
        if (r10 == 2) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0298, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02a9, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r20, r21, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02a3, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02a6, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02bd, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0219, code lost:
    
        if (r20 == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static E6.m f(android.content.res.Resources r30, int r31, android.content.res.Resources.Theme r32) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E6.m.f(android.content.res.Resources, int, android.content.res.Resources$Theme):E6.m");
    }

    public void a(Object obj) {
        int i10 = this.f4070a;
        if (i10 == 4) {
            Object[] objArr = new Object[5];
            ((Object[]) this.f4072c)[4] = objArr;
            this.f4072c = objArr;
            i10 = 0;
        }
        ((Object[]) this.f4072c)[i10] = obj;
        this.f4070a = i10 + 1;
    }

    public void b(int i10, C5066c c5066c) {
        if (i10 < 0) {
            H.b.a("size should be >=0");
        }
        if (i10 == 0) {
            return;
        }
        C0564g c0564g = new C0564g(this.f4070a, i10, c5066c);
        this.f4070a += i10;
        ((j0.e) this.f4071b).b(c0564g);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2414e4
    public /* bridge */ /* synthetic */ InterfaceC2414e4 c() {
        return new m((C0889y) this.f4072c);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2414e4
    public C2471k7 d(C2471k7 c2471k7, int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > c2471k7.f32480a.length) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr = new byte[i11 - i10];
        int i12 = 0;
        while (i10 < i11) {
            bArr[i12] = g(c2471k7, i10);
            i10++;
            i12++;
        }
        return C2471k7.e(bArr);
    }

    public C3623j e() {
        C3623j c3623j = new C3623j();
        c3623j.f46507a = j.f.f49722a;
        AbstractC0258f.e();
        c3623j.f46509c = j.e.f49721a;
        c3623j.f46507a = (j.i) this.f4071b;
        c3623j.f46508b = this.f4070a;
        j.e eVar = (j.e) this.f4072c;
        Intrinsics.d(eVar, "<set-?>");
        c3623j.f46509c = eVar;
        return c3623j;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2414e4
    public byte g(C2471k7 c2471k7, int i10) {
        byte[] bArr = (byte[]) this.f4071b;
        int i11 = ((((~1959970879) & 1413655861) | 1940175766) + ((1959970879 & 625104105) | 2040877774)) - (-456070292);
        int i12 = 1544048623 % 665228399;
        int i13 = (((((~523465512) & 646269132) | 193241389) + ((523465512 & 1948338368) | 1538307385)) - (-2007873589)) ^ (1424627019 % 1376108019);
        int i14 = ((((~175821956) & 1754890507) | 1438001845) + ((175821956 & 672108874) | 394690288)) - (-1923654329);
        int i15 = 1178341976 % 1045251304;
        int i16 = i10 >>> i13;
        if (i16 != this.f4070a) {
            ((C0889y) this.f4072c).h(i16, bArr);
            this.f4070a = i16;
        }
        int i17 = i14 ^ i15;
        return (byte) (((c2471k7.b(i10) ^ bArr[i10 % (i11 ^ i12)]) << i17) >> i17);
    }

    public C0564g h(int i10) {
        if (i10 < 0 || i10 >= this.f4070a) {
            StringBuilder l10 = j0.f.l(i10, "Index ", ", size ");
            l10.append(this.f4070a);
            H.b.e(l10.toString());
        }
        C0564g c0564g = (C0564g) this.f4072c;
        if (c0564g != null) {
            int i11 = c0564g.f9464a;
            if (i10 < c0564g.f9465b + i11 && i11 <= i10) {
                return c0564g;
            }
        }
        j0.e eVar = (j0.e) this.f4071b;
        C0564g c0564g2 = (C0564g) eVar.f49735a[L.s.e(i10, eVar)];
        this.f4072c = c0564g2;
        return c0564g2;
    }

    public W2.C i(int i10, String str, Map map, Uri uri) {
        W2.n nVar = (W2.n) this.f4072c;
        String str2 = nVar.f17384c;
        int i11 = this.f4070a;
        this.f4070a = i11 + 1;
        W2.o oVar = new W2.o(str2, str, i11);
        if (nVar.n != null) {
            nVar.f17391j.getClass();
            try {
                oVar.n("Authorization", nVar.n.b(nVar.f17391j, uri, i10));
            } catch (z2.F e10) {
                W2.n.a(nVar, new W2.v(e10));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            oVar.n((String) entry.getKey(), (String) entry.getValue());
        }
        return new W2.C(uri, i10, new W2.p(oVar), "");
    }

    public void j(int i10, int i11, int i12, int i13, int i14, int i15, boolean z5, boolean z6) {
        long[] jArr = (long[]) this.f4071b;
        int i16 = this.f4070a;
        int i17 = i16 + 3;
        this.f4070a = i17;
        int length = jArr.length;
        if (length <= i17) {
            int max = Math.max(length * 2, i17);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f4071b = copyOf;
            long[] copyOf2 = Arrays.copyOf((long[]) this.f4072c, max);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f4072c = copyOf2;
        }
        long[] jArr2 = (long[]) this.f4071b;
        jArr2[i16] = (i11 << 32) | (i12 & 4294967295L);
        jArr2[i16 + 1] = (i13 << 32) | (i14 & 4294967295L);
        int i18 = i15 & 67108863;
        jArr2[i16 + 2] = ((z6 ? 1L : 0L) << 63) | ((z5 ? 1L : 0L) << 62) | (1 << 61) | (0 << 52) | (i18 << 26) | (i10 & 67108863);
        if (i15 < 0) {
            return;
        }
        for (int i19 = i16 - 3; i19 >= 0; i19 -= 3) {
            int i20 = i19 + 2;
            long j10 = jArr2[i20];
            if ((((int) j10) & 67108863) == i18) {
                jArr2[i20] = (j10 & (-2301339409586323457L)) | (((i16 - i19) & 511) << 52);
                return;
            }
        }
    }

    public boolean k() {
        ColorStateList colorStateList;
        return ((Shader) this.f4071b) == null && (colorStateList = (ColorStateList) this.f4072c) != null && colorStateList.isStateful();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l() {
        ((W2.C) this.f4071b).getClass();
        K k10 = ((W2.C) this.f4071b).f17264c.f17408a;
        HashMap hashMap = new HashMap();
        cc.i it = ((o0) k10.f46229d.keySet()).iterator();
        while (true) {
            hd.F f6 = (hd.F) it;
            if (!f6.hasNext()) {
                W2.C c2 = (W2.C) this.f4071b;
                m(i(c2.f17263b, ((W2.n) this.f4072c).f17392k, hashMap, c2.f17262a));
                return;
            }
            String str = (String) f6.next();
            if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                hashMap.put(str, (String) AbstractC3588u.i(k10.g(str)));
            }
        }
    }

    public void m(W2.C c2) {
        String b7 = c2.f17264c.b("CSeq");
        b7.getClass();
        int parseInt = Integer.parseInt(b7);
        W2.n nVar = (W2.n) this.f4072c;
        SparseArray sparseArray = nVar.f17387f;
        P4.y.x(sparseArray.get(parseInt) == null);
        sparseArray.append(parseInt, c2);
        nVar.f17390i.b(W2.B.f(c2));
        this.f4071b = c2;
    }

    public void n(j.i iVar) {
        this.f4071b = iVar;
    }

    public void o(int i10, Kj.o oVar) {
        int i11 = i10 & 67108863;
        long[] jArr = (long[]) this.f4071b;
        int i12 = this.f4070a;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 67108863) == i11) {
                long j10 = jArr[i13];
                long j11 = jArr[i13 + 1];
                oVar.invoke(Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
                return;
            }
        }
    }

    public void p(Object obj, Object obj2) {
        int i10 = this.f4070a + 1;
        Object[] objArr = (Object[]) this.f4071b;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f4071b = Arrays.copyOf(objArr, C2496n5.b(length, i11));
        }
        M6.f(obj, obj2);
        Object[] objArr2 = (Object[]) this.f4071b;
        int i12 = this.f4070a;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f4070a = i12 + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01a8  */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.recaptcha.internal.C2594y5 q() {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E6.m.q():com.google.android.recaptcha.internal.y5");
    }

    public void r(String str, LifecycleCallback lifecycleCallback) {
        Map map = (Map) this.f4071b;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException(Rh.C.u(new StringBuilder(String.valueOf(str).length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
        }
        map.put(str, lifecycleCallback);
        if (this.f4070a > 0) {
            new HandlerC1144e(Looper.getMainLooper(), 2).post(new Ac.d(this, lifecycleCallback, str, 6));
        }
    }

    public void s(Bundle bundle) {
        this.f4070a = 1;
        this.f4072c = bundle;
        for (Map.Entry entry : ((Map) this.f4071b).entrySet()) {
            ((LifecycleCallback) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public void t(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.f4071b).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // k3.i
    public k3.h y(k3.o oVar, long j10) {
        long position = oVar.getPosition();
        int min = (int) Math.min(112800, oVar.getLength() - position);
        C2.y yVar = (C2.y) this.f4072c;
        yVar.J(min);
        oVar.b(0, min, yVar.f2399a);
        int i10 = yVar.f2401c;
        long j11 = -1;
        long j12 = -1;
        long j13 = -9223372036854775807L;
        while (yVar.a() >= 188) {
            int y6 = Mj.a.y(yVar.f2400b, i10, yVar.f2399a);
            int i11 = y6 + 188;
            if (i11 > i10) {
                break;
            }
            long M8 = Mj.a.M(yVar, y6, this.f4070a);
            if (M8 != -9223372036854775807L) {
                long b7 = ((M) this.f4071b).b(M8);
                if (b7 > j10) {
                    return j13 == -9223372036854775807L ? new k3.h(-1, b7, position) : new k3.h(0, -9223372036854775807L, position + j12);
                }
                if (100000 + b7 > j10) {
                    return new k3.h(0, -9223372036854775807L, position + y6);
                }
                j12 = y6;
                j13 = b7;
            }
            yVar.M(i11);
            j11 = i11;
        }
        return j13 != -9223372036854775807L ? new k3.h(-2, j13, position + j11) : k3.h.f50459d;
    }

    @Override // k3.i
    public void z() {
        C2.y yVar = (C2.y) this.f4072c;
        byte[] bArr = P.f2294b;
        yVar.getClass();
        yVar.K(bArr.length, bArr);
    }

    public m(int i10) {
        this.f4071b = new Object[i10 + i10];
        this.f4070a = 0;
    }

    public m(int[] iArr, float[] fArr, int i10) {
        this.f4071b = iArr;
        this.f4072c = fArr;
        this.f4070a = i10;
        if (iArr.length == fArr.length) {
            if (iArr.length != 0) {
                int length = fArr.length;
                for (int i11 = 1; i11 < length; i11++) {
                    float[] fArr2 = (float[]) this.f4072c;
                    if (fArr2[i11] <= fArr2[i11 - 1]) {
                        throw new IllegalArgumentException("startPoints should be in increasing order");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("No colors have been defined");
        }
        throw new IllegalArgumentException("colors and startPoints should be same length");
    }

    public m(Shader shader, ColorStateList colorStateList, int i10) {
        this.f4071b = shader;
        this.f4072c = colorStateList;
        this.f4070a = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(int i10, boolean z5) {
        this(4);
        switch (i10) {
            case 11:
                this.f4071b = Collections.synchronizedMap(new C5263f(0));
                this.f4070a = 0;
                break;
            case 12:
            default:
                this.f4071b = new j0.e(new C0564g[16]);
                break;
            case 13:
                break;
            case 14:
                Object[] objArr = new Object[5];
                this.f4071b = objArr;
                this.f4072c = objArr;
                break;
            case 15:
                this.f4071b = j.f.f49722a;
                this.f4070a = AbstractC0258f.e();
                this.f4072c = j.e.f49721a;
                break;
        }
    }

    public m(androidx.media3.common.b bVar, int i10, String str) {
        this.f4071b = bVar;
        this.f4070a = i10;
        this.f4072c = str;
    }
}

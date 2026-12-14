package A0;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Base64;
import android.util.SparseIntArray;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.internal.measurement.AbstractC2173f8;
import com.google.android.gms.internal.measurement.AbstractC2332v8;
import com.google.android.gms.internal.measurement.P6;
import com.google.android.gms.internal.measurement.T5;
import com.google.android.recaptcha.internal.A6;
import com.google.android.recaptcha.internal.C2471k7;
import com.google.android.recaptcha.internal.InterfaceC2414e4;
import com.google.android.recaptcha.internal.R7;
import com.google.android.recaptcha.internal.Y7;
import com.google.android.recaptcha.internal.k8;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Future;
import javax.crypto.Mac;
import jd.C3937e;
import md.InterfaceC4249z;
import zd.InterfaceC5418a;

/* renamed from: A0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0065i implements InterfaceC5418a, InterfaceC4249z {

    /* renamed from: e, reason: collision with root package name */
    public static HandlerThread f301e;

    /* renamed from: f, reason: collision with root package name */
    public static Handler f302f;

    /* renamed from: a, reason: collision with root package name */
    public int f303a;

    /* renamed from: b, reason: collision with root package name */
    public Object f304b;

    /* renamed from: c, reason: collision with root package name */
    public Object f305c;

    /* renamed from: d, reason: collision with root package name */
    public Object f306d;

    public C0065i(C2471k7 c2471k7, int i10, InterfaceC2414e4 interfaceC2414e4) {
        this.f304b = c2471k7;
        this.f303a = i10;
        this.f305c = interfaceC2414e4;
    }

    public static void a(SparseIntArray sparseIntArray, long j10) {
        if (sparseIntArray != null) {
            int i10 = (int) ((500000 + j10) / 1000000);
            if (j10 >= 0) {
                sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
            }
        }
    }

    public static final void w(long j10) {
        long[] jArr = {1239547247, 271084552, 603409185, 805905448, 612732982, 1384275531, 148774773, 1155505365, 905894996};
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        if (j10 % (((((((~j11) & j12) | j13) + ((j11 & j14) | j15)) - j16) + jArr[6]) ^ (jArr[7] % 905894996)) != 0) {
            throw new Y7();
        }
    }

    public String b(M2.u uVar, Uri uri, int i10) {
        String str = (String) this.f306d;
        String str2 = (String) this.f304b;
        String str3 = (String) this.f305c;
        int i11 = this.f303a;
        if (i11 == 1) {
            String encodeToString = Base64.encodeToString((uVar.f10138b + ":" + uVar.f10139c).getBytes(W2.A.f17247g), 0);
            String str4 = C2.P.f2293a;
            Locale locale = Locale.US;
            return Rh.C.p("Basic ", encodeToString);
        }
        if (i11 != 2) {
            throw new z2.F(4, null, new UnsupportedOperationException(), false);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String g8 = W2.B.g(i10);
            String str5 = uVar.f10138b + ":" + str2 + ":" + uVar.f10139c;
            Charset charset = W2.A.f17247g;
            byte[] digest = messageDigest.digest(str5.getBytes(charset));
            String str6 = C2.P.f2293a;
            String d7 = C3937e.a().h().d(messageDigest.digest((C3937e.a().h().d(digest) + ":" + str3 + ":" + C3937e.a().h().d(messageDigest.digest((g8 + ":" + uri).getBytes(charset)))).getBytes(charset)));
            if (str.isEmpty()) {
                return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", uVar.f10138b, str2, str3, uri, d7);
            }
            return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", uVar.f10138b, str2, str3, uri, d7, str);
        } catch (NoSuchAlgorithmException e10) {
            throw new z2.F(4, null, e10, false);
        }
    }

    @Override // zd.InterfaceC5418a
    public byte[] c(int i10, byte[] bArr) {
        Bd.p pVar = (Bd.p) this.f304b;
        if (i10 > this.f303a) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) pVar.get()).update(bArr);
        return Arrays.copyOf(((Mac) pVar.get()).doFinal(), i10);
    }

    @Override // md.InterfaceC4249z
    public ListenableFuture call() {
        P6 p62 = (P6) this.f304b;
        com.google.android.gms.internal.measurement.M m = (com.google.android.gms.internal.measurement.M) this.f305c;
        int i10 = this.f303a;
        ArrayList arrayList = (ArrayList) this.f306d;
        ListenableFuture b7 = md.M.b(m);
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) md.M.a((Future) arrayList.get(i11))).booleanValue()) {
                if (((List) p62.f29924b).get(i11) != null) {
                    throw new ClassCastException();
                }
                T5 t52 = new T5(1);
                int i12 = AbstractC2332v8.f30472a;
                b7 = md.M.e(b7, new P6(4, AbstractC2173f8.a(), t52), md.D.f51784a);
            }
        }
        return b7;
    }

    public int d() {
        int i10 = this.f303a;
        if (i10 != 2) {
            return i10 != 3 ? 0 : 512;
        }
        return 2048;
    }

    public int e() {
        Paint.Cap strokeCap = ((Paint) this.f304b).getStrokeCap();
        int i10 = strokeCap == null ? -1 : AbstractC0066j.f307a[strokeCap.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 2;
        }
        return 1;
    }

    public int f() {
        Paint.Join strokeJoin = ((Paint) this.f304b).getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : AbstractC0066j.f308b[strokeJoin.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 2;
    }

    public void g(float f6) {
        ((Paint) this.f304b).setAlpha((int) Math.rint(f6 * 255.0f));
    }

    public void h(int i10) {
        if (this.f303a == i10) {
            return;
        }
        this.f303a = i10;
        Paint paint = (Paint) this.f304b;
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0058b.c(paint, i10);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC0058b.e(i10)));
        }
    }

    public void i(long j10) {
        ((Paint) this.f304b).setColor(M.y(j10));
    }

    public void j(C0070n c0070n) {
        this.f306d = c0070n;
        ((Paint) this.f304b).setColorFilter(c0070n != null ? c0070n.f314a : null);
    }

    public void k(int i10) {
        ((Paint) this.f304b).setFilterBitmap(!(i10 == 0));
    }

    public void l(Shader shader) {
        this.f305c = shader;
        ((Paint) this.f304b).setShader(shader);
    }

    public void m(int i10) {
        ((Paint) this.f304b).setStrokeCap(i10 == 2 ? Paint.Cap.SQUARE : i10 == 1 ? Paint.Cap.ROUND : i10 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    public void n(int i10) {
        ((Paint) this.f304b).setStrokeJoin(i10 == 0 ? Paint.Join.MITER : i10 == 2 ? Paint.Join.BEVEL : i10 == 1 ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public void o(float f6) {
        ((Paint) this.f304b).setStrokeWidth(f6);
    }

    public void p(int i10) {
        ((Paint) this.f304b).setStyle(i10 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public void q(long j10) {
        long[] jArr = {1540846267, 571107382, 1484708369, 709108262, 1568035521, 3652851584L, 192048860, 2037335344, 1874960596};
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        w(j10);
        long j19 = j10 / (((((((~j11) & j12) | j13) + ((j11 & j14) | j15)) - j16) + j17) ^ (j18 % 1874960596));
        if (j19 < 0 || j19 > ((C2471k7) this.f304b).f32480a.length) {
            throw new k8();
        }
        this.f303a = (int) j19;
    }

    public long r() {
        long[] jArr = {1714636915, 1758565436, 174653550, 1653642768, 38095596, 2318926016L, 596516649, 1804289383, 846930886};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        return this.f303a * (((((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - jArr[5]) + jArr[6]) ^ (jArr[7] % 846930886));
    }

    public long s() {
        try {
            InterfaceC2414e4 interfaceC2414e4 = (InterfaceC2414e4) this.f305c;
            C2471k7 c2471k7 = (C2471k7) this.f304b;
            this.f303a = this.f303a + 1;
            return interfaceC2414e4.g(c2471k7, r2);
        } catch (IndexOutOfBoundsException e10) {
            throw new k8(e10);
        }
    }

    public int t() {
        try {
            InterfaceC2414e4 interfaceC2414e4 = (InterfaceC2414e4) this.f305c;
            C2471k7 c2471k7 = (C2471k7) this.f304b;
            int i10 = this.f303a;
            this.f303a = i10 + 1;
            int g8 = interfaceC2414e4.g(c2471k7, i10) & 255;
            InterfaceC2414e4 interfaceC2414e42 = (InterfaceC2414e4) this.f305c;
            C2471k7 c2471k72 = (C2471k7) this.f304b;
            int i11 = this.f303a;
            this.f303a = i11 + 1;
            int g9 = g8 | ((interfaceC2414e42.g(c2471k72, i11) & 255) << 8);
            InterfaceC2414e4 interfaceC2414e43 = (InterfaceC2414e4) this.f305c;
            C2471k7 c2471k73 = (C2471k7) this.f304b;
            int i12 = this.f303a;
            this.f303a = i12 + 1;
            int g10 = g9 | ((interfaceC2414e43.g(c2471k73, i12) & 255) << 16);
            InterfaceC2414e4 interfaceC2414e44 = (InterfaceC2414e4) this.f305c;
            C2471k7 c2471k74 = (C2471k7) this.f304b;
            int i13 = this.f303a;
            this.f303a = i13 + 1;
            return g10 | (interfaceC2414e44.g(c2471k74, i13) << 24);
        } catch (IndexOutOfBoundsException e10) {
            throw new k8(e10);
        }
    }

    public long u() {
        int i10 = 0;
        long j10 = 0;
        while (i10 < 64) {
            try {
                InterfaceC2414e4 interfaceC2414e4 = (InterfaceC2414e4) this.f305c;
                C2471k7 c2471k7 = (C2471k7) this.f304b;
                int i11 = this.f303a;
                this.f303a = i11 + 1;
                byte g8 = interfaceC2414e4.g(c2471k7, i11);
                j10 |= (g8 & Byte.MAX_VALUE) << i10;
                if (i10 == 63) {
                    if (g8 > 1) {
                        throw new R7();
                    }
                    i10 = 63;
                }
                if ((g8 & 128) == 0) {
                    return (-(j10 & 1)) ^ (j10 >>> 1);
                }
                i10 += 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new k8(e10);
            }
        }
        throw new R7();
    }

    public C2471k7 v(long j10) {
        int[] iArr = {2004270296, 933109376, 745751825, 330111618, 543277087, 1377683891, 125737768, 1632381616, 422449966};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        w(r() + j10);
        int i18 = this.f303a;
        long j11 = i18;
        C2471k7 c2471k7 = (C2471k7) this.f304b;
        long j12 = (j10 >> ((i17 % 422449966) ^ u)) + j11;
        if (j12 > c2471k7.f32480a.length || j12 < j11) {
            throw new k8();
        }
        try {
            int i19 = (int) j12;
            C2471k7 d7 = ((InterfaceC2414e4) this.f305c).d(c2471k7, i18, i19);
            this.f303a = i19;
            return d7;
        } catch (IndexOutOfBoundsException e10) {
            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e10);
        }
    }

    public C0065i(Paint paint) {
        this.f304b = paint;
        this.f303a = 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
    
        if (r4.equals("HMACSHA256") == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0065i(java.lang.String r4, javax.crypto.spec.SecretKeySpec r5) {
        /*
            r3 = this;
            r3.<init>()
            Bd.p r0 = new Bd.p
            r0.<init>(r3)
            r3.f304b = r0
            r1 = 2
            boolean r2 = j0.f.b(r1)
            if (r2 == 0) goto L8f
            r3.f305c = r4
            r3.f306d = r5
            byte[] r5 = r5.getEncoded()
            int r5 = r5.length
            r2 = 16
            if (r5 < r2) goto L87
            int r5 = r4.hashCode()
            r2 = -1
            switch(r5) {
                case -1823053428: goto L52;
                case 392315023: goto L47;
                case 392315118: goto L3e;
                case 392316170: goto L33;
                case 392317873: goto L28;
                default: goto L26;
            }
        L26:
            r1 = r2
            goto L5c
        L28:
            java.lang.String r5 = "HMACSHA512"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L31
            goto L26
        L31:
            r1 = 4
            goto L5c
        L33:
            java.lang.String r5 = "HMACSHA384"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L3c
            goto L26
        L3c:
            r1 = 3
            goto L5c
        L3e:
            java.lang.String r5 = "HMACSHA256"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L5c
            goto L26
        L47:
            java.lang.String r5 = "HMACSHA224"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L50
            goto L26
        L50:
            r1 = 1
            goto L5c
        L52:
            java.lang.String r5 = "HMACSHA1"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L5b
            goto L26
        L5b:
            r1 = 0
        L5c:
            switch(r1) {
                case 0: goto L7f;
                case 1: goto L7a;
                case 2: goto L75;
                case 3: goto L70;
                case 4: goto L6b;
                default: goto L5f;
            }
        L5f:
            java.security.NoSuchAlgorithmException r5 = new java.security.NoSuchAlgorithmException
            java.lang.String r0 = "unknown Hmac algorithm: "
            java.lang.String r4 = r0.concat(r4)
            r5.<init>(r4)
            throw r5
        L6b:
            r4 = 64
            r3.f303a = r4
            goto L83
        L70:
            r4 = 48
            r3.f303a = r4
            goto L83
        L75:
            r4 = 32
            r3.f303a = r4
            goto L83
        L7a:
            r4 = 28
            r3.f303a = r4
            goto L83
        L7f:
            r4 = 20
            r3.f303a = r4
        L83:
            r0.get()
            return
        L87:
            java.security.InvalidAlgorithmParameterException r4 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r5 = "key size too small, need at least 16 bytes"
            r4.<init>(r5)
            throw r4
        L8f:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.String r5 = "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.C0065i.<init>(java.lang.String, javax.crypto.spec.SecretKeySpec):void");
    }

    public C0065i(String str, int i10, String str2, String str3) {
        this.f303a = i10;
        this.f304b = str;
        this.f305c = str2;
        this.f306d = str3;
    }

    public C0065i(int i10, String str, int i11, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.f304b = str;
        this.f303a = i11;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f305c = unmodifiableList;
        this.f306d = bArr;
    }
}

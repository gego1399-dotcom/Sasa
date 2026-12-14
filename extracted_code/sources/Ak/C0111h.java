package Ak;

import android.content.Intent;
import android.content.IntentSender;
import android.content.res.TypedArray;
import android.util.SparseArray;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.recaptcha.internal.K0;
import com.google.android.recaptcha.internal.M6;
import e1.C3159h;
import java.io.OutputStream;
import java.lang.Character;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

/* renamed from: Ak.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0111h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f919a;

    /* renamed from: b, reason: collision with root package name */
    public int f920b;

    /* renamed from: c, reason: collision with root package name */
    public int f921c;

    /* renamed from: d, reason: collision with root package name */
    public Object f922d;

    /* renamed from: e, reason: collision with root package name */
    public Object f923e;

    public /* synthetic */ C0111h() {
        this.f919a = 5;
    }

    public static int c(int i10, int i11) {
        return e(i11) + j(i10);
    }

    public static int c0(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int d(int i10, int i11) {
        return e(i11) + j(i10);
    }

    public static int d0(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int e(int i10) {
        if (i10 >= 0) {
            return h(i10);
        }
        return 10;
    }

    public static int f(int i10, AbstractC0105b abstractC0105b) {
        return g(abstractC0105b) + j(i10);
    }

    public static int g(AbstractC0105b abstractC0105b) {
        int a2 = abstractC0105b.a();
        return h(a2) + a2;
    }

    public static int h(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int i(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int j(int i10) {
        return h(i10 << 3);
    }

    public static C0111h t(OutputStream outputStream, int i10) {
        return new C0111h(outputStream, new byte[i10]);
    }

    public void A(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        s(i13, i14, i12, 1);
        int i15 = i11 - 1;
        s(i13, i15, i12, 2);
        int i16 = i10 - 1;
        s(i16, i14, i12, 3);
        s(i16, i15, i12, 4);
        s(i16, i11, i12, 5);
        s(i10, i14, i12, 6);
        s(i10, i15, i12, 7);
        s(i10, i11, i12, 8);
    }

    public void B(int i10, int i11) {
        N(i10, 0);
        D(i11);
    }

    public void C(int i10, int i11) {
        N(i10, 0);
        D(i11);
    }

    public void D(int i10) {
        if (i10 >= 0) {
            L(i10);
        } else {
            M(i10);
        }
    }

    public void E(int i10, AbstractC0105b abstractC0105b) {
        N(i10, 2);
        F(abstractC0105b);
    }

    public void F(AbstractC0105b abstractC0105b) {
        L(abstractC0105b.a());
        abstractC0105b.d(this);
    }

    public void G(int i10) {
        byte b7 = (byte) i10;
        if (this.f921c == this.f920b) {
            w();
        }
        byte[] bArr = (byte[]) this.f922d;
        int i11 = this.f921c;
        this.f921c = i11 + 1;
        bArr[i11] = b7;
    }

    public void H(AbstractC0108e abstractC0108e) {
        int size = abstractC0108e.size();
        byte[] bArr = (byte[]) this.f922d;
        int i10 = this.f920b;
        int i11 = this.f921c;
        int i12 = i10 - i11;
        if (i12 >= size) {
            abstractC0108e.r(bArr, 0, i11, size);
            this.f921c += size;
            return;
        }
        abstractC0108e.r(bArr, 0, i11, i12);
        int i13 = size - i12;
        this.f921c = i10;
        w();
        if (i13 <= i10) {
            abstractC0108e.r(bArr, i12, 0, i13);
            this.f921c = i13;
            return;
        }
        OutputStream outputStream = (OutputStream) this.f923e;
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(30, i12, "Source offset < 0: "));
        }
        if (i13 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(23, i13, "Length < 0: "));
        }
        int i14 = i12 + i13;
        if (i14 > abstractC0108e.size()) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(39, i14, "Source end offset exceeded: "));
        }
        if (i13 > 0) {
            abstractC0108e.F(outputStream, i12, i13);
        }
    }

    public void I(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = (byte[]) this.f922d;
        int i10 = this.f920b;
        int i11 = this.f921c;
        int i12 = i10 - i11;
        if (i12 >= length) {
            System.arraycopy(bArr, 0, bArr2, i11, length);
            this.f921c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i11, i12);
        int i13 = length - i12;
        this.f921c = i10;
        w();
        if (i13 > i10) {
            ((OutputStream) this.f923e).write(bArr, i12, i13);
        } else {
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            this.f921c = i13;
        }
    }

    public void J(int i10) {
        G(i10 & 255);
        G((i10 >> 8) & 255);
        G((i10 >> 16) & 255);
        G((i10 >> 24) & 255);
    }

    public void K(long j10) {
        G(((int) j10) & 255);
        G(((int) (j10 >> 8)) & 255);
        G(((int) (j10 >> 16)) & 255);
        G(((int) (j10 >> 24)) & 255);
        G(((int) (j10 >> 32)) & 255);
        G(((int) (j10 >> 40)) & 255);
        G(((int) (j10 >> 48)) & 255);
        G(((int) (j10 >> 56)) & 255);
    }

    public void L(int i10) {
        while ((i10 & (-128)) != 0) {
            G((i10 & 127) | 128);
            i10 >>>= 7;
        }
        G(i10);
    }

    public void M(long j10) {
        while (((-128) & j10) != 0) {
            G((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        G((int) j10);
    }

    public void N(int i10, int i11) {
        L((i10 << 3) | i11);
    }

    public void O(int i10, int i11) {
        X((i10 << 3) | i11);
    }

    public void P(int i10, int i11) {
        X(i10 << 3);
        W(i11);
    }

    public void Q(int i10, int i11) {
        X(i10 << 3);
        X(i11);
    }

    public void R(int i10, int i11) {
        X((i10 << 3) | 5);
        Y(i11);
    }

    public void S(int i10, long j10) {
        X(i10 << 3);
        Z(j10);
    }

    public void T(int i10, long j10) {
        X((i10 << 3) | 1);
        a0(j10);
    }

    public void U(int i10, String str) {
        X((i10 << 3) | 2);
        byte[] bArr = (byte[]) this.f922d;
        int i11 = this.f921c;
        try {
            int c0 = c0(str.length() * 3);
            int c02 = c0(str.length());
            if (c02 != c0) {
                int i12 = K0.f31801a;
                X(M6.k(str));
                int i13 = this.f921c;
                this.f921c = K0.b(str, bArr, i13, bArr.length - i13);
                return;
            }
            int i14 = i11 + c02;
            this.f921c = i14;
            int b7 = K0.b(str, bArr, i14, bArr.length - i14);
            this.f921c = i11;
            X((b7 - i11) - c02);
            this.f921c = b7;
        } catch (IndexOutOfBoundsException e10) {
            throw new com.google.android.recaptcha.internal.H("CodedOutputStream was writing to a flat byte array and ran out of space.", e10);
        }
    }

    public void V(int i10, com.google.android.recaptcha.internal.E e10) {
        X((i10 << 3) | 2);
        X(e10.s());
        e10.z(this);
    }

    public void W(int i10) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        byte[] bArr;
        int i11;
        int i12;
        int i13;
        if (i10 >= 0) {
            X(i10);
            return;
        }
        int i14 = this.f921c;
        try {
            bArr = (byte[]) this.f922d;
            long j10 = i10;
            i11 = i14 + 1;
            try {
                bArr[i14] = (byte) (((int) j10) | 128);
                int i15 = i14 + 2;
                try {
                    bArr[i11] = (byte) (((int) (j10 >>> 7)) | 128);
                    int i16 = i14 + 3;
                    bArr[i15] = (byte) (((int) (j10 >>> 14)) | 128);
                    i15 = i14 + 4;
                    bArr[i16] = (byte) (((int) (j10 >>> 21)) | 128);
                    i12 = i14 + 5;
                    bArr[i15] = (byte) (((int) (j10 >>> 28)) | 128);
                    i13 = i14 + 6;
                } catch (IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                    i14 = i15;
                }
            } catch (IndexOutOfBoundsException e11) {
                i14 = i11;
                indexOutOfBoundsException = e11;
            }
        } catch (IndexOutOfBoundsException e12) {
            indexOutOfBoundsException = e12;
        }
        try {
            bArr[i12] = -1;
            int i17 = i14 + 7;
            bArr[i13] = -1;
            i13 = i14 + 8;
            bArr[i17] = -1;
            i11 = i14 + 9;
            bArr[i13] = -1;
            i14 += 10;
            bArr[i11] = 1;
            this.f921c = i14;
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
            i14 = i13;
            throw new com.google.android.recaptcha.internal.H(i14, this.f920b, 10, indexOutOfBoundsException);
        }
    }

    public void X(int i10) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        byte[] bArr = (byte[]) this.f922d;
        int i11 = this.f921c;
        int i12 = i10 & (-128);
        try {
            if (i12 == 0) {
                int i13 = i11 + 1;
                bArr[i11] = (byte) i10;
                this.f921c = i13;
                return;
            }
            int i14 = i11 + 1;
            bArr[i11] = (byte) (i10 | 128);
            int i15 = i10 >>> 7;
            try {
                if ((i15 & (-128)) == 0) {
                    int i16 = i11 + 2;
                    bArr[i14] = (byte) i15;
                    this.f921c = i16;
                    return;
                }
                int i17 = i11 + 2;
                try {
                    bArr[i14] = (byte) (i15 | 128);
                    int i18 = i10 >>> 14;
                    if ((i18 & (-128)) == 0) {
                        int i19 = i11 + 3;
                        bArr[i17] = (byte) i18;
                        this.f921c = i19;
                        return;
                    }
                    int i20 = i11 + 3;
                    try {
                        bArr[i17] = (byte) (i18 | 128);
                        int i21 = i10 >>> 21;
                        if ((i21 & (-128)) == 0) {
                            int i22 = i11 + 4;
                            bArr[i20] = (byte) i21;
                            this.f921c = i22;
                        } else {
                            i17 = i11 + 4;
                            bArr[i20] = (byte) (i21 | 128);
                            int i23 = i11 + 5;
                            bArr[i17] = (byte) (i10 >>> 28);
                            this.f921c = i23;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i20;
                        throw new com.google.android.recaptcha.internal.H(i12, this.f920b, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i12 = i17;
                }
            } catch (IndexOutOfBoundsException e12) {
                i12 = i10;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    public void Y(int i10) {
        int i11 = this.f921c;
        try {
            byte[] bArr = (byte[]) this.f922d;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f921c = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new com.google.android.recaptcha.internal.H(i11, this.f920b, 4, e10);
        }
    }

    public void Z(long j10) {
        byte[] bArr = (byte[]) this.f922d;
        long j11 = j10 & (-128);
        int i10 = this.f921c;
        try {
            if (j11 == 0) {
                bArr[i10] = (byte) j10;
                this.f921c = i10 + 1;
                return;
            }
            bArr[i10] = (byte) (((int) j10) | 128);
            int i11 = i10 + 1;
            long j12 = j10 >>> 7;
            long j13 = j12 & (-128);
            int i12 = (int) j12;
            if (j13 == 0) {
                bArr[i11] = (byte) i12;
                this.f921c = i10 + 2;
                return;
            }
            bArr[i11] = (byte) (i12 | 128);
            int i13 = i10 + 2;
            long j14 = j10 >>> 14;
            long j15 = j14 & (-128);
            int i14 = (int) j14;
            if (j15 == 0) {
                bArr[i13] = (byte) i14;
                this.f921c = i10 + 3;
                return;
            }
            bArr[i13] = (byte) (i14 | 128);
            int i15 = i10 + 3;
            long j16 = j10 >>> 21;
            long j17 = j16 & (-128);
            int i16 = (int) j16;
            if (j17 == 0) {
                bArr[i15] = (byte) i16;
                this.f921c = i10 + 4;
                return;
            }
            bArr[i15] = (byte) (i16 | 128);
            int i17 = i10 + 4;
            long j18 = j10 >>> 28;
            long j19 = j18 & (-128);
            int i18 = (int) j18;
            if (j19 == 0) {
                bArr[i17] = (byte) i18;
                this.f921c = i10 + 5;
                return;
            }
            bArr[i17] = (byte) (i18 | 128);
            int i19 = i10 + 5;
            long j20 = j10 >>> 35;
            long j21 = j20 & (-128);
            int i20 = (int) j20;
            if (j21 == 0) {
                bArr[i19] = (byte) i20;
                this.f921c = i10 + 6;
                return;
            }
            bArr[i19] = (byte) (i20 | 128);
            int i21 = i10 + 6;
            long j22 = j10 >>> 42;
            long j23 = j22 & (-128);
            int i22 = (int) j22;
            if (j23 == 0) {
                bArr[i21] = (byte) i22;
                this.f921c = i10 + 7;
                return;
            }
            bArr[i21] = (byte) (i22 | 128);
            int i23 = i10 + 7;
            long j24 = j10 >>> 49;
            long j25 = j24 & (-128);
            int i24 = (int) j24;
            if (j25 == 0) {
                bArr[i23] = (byte) i24;
                this.f921c = i10 + 8;
                return;
            }
            bArr[i23] = (byte) (i24 | 128);
            int i25 = i10 + 8;
            long j26 = j10 >>> 56;
            int i26 = (int) j26;
            if (((-128) & j26) == 0) {
                bArr[i25] = (byte) i26;
                this.f921c = i10 + 9;
            } else {
                bArr[i25] = (byte) (i26 | 128);
                bArr[i10 + 9] = (byte) (j10 >>> 63);
                this.f921c = i10 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new com.google.android.recaptcha.internal.H(i10, this.f920b, 1, e10);
        }
    }

    public IntentSenderRequest a() {
        return new IntentSenderRequest((IntentSender) this.f922d, (Intent) this.f923e, this.f920b, this.f921c);
    }

    public void a0(long j10) {
        int i10 = this.f921c;
        try {
            byte[] bArr = (byte[]) this.f922d;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f921c = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new com.google.android.recaptcha.internal.H(i10, this.f920b, 8, e10);
        }
    }

    public void b(int i10) {
        int i11 = this.f920b;
        int i12 = this.f921c;
        boolean z5 = false;
        if (i10 <= i12 && i11 <= i10) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        StringBuilder k10 = j0.f.k(i10, i11, "Invalid offset: ", ". Valid range is [", " , ");
        k10.append(i12);
        k10.append(']');
        j1.a.a(k10.toString());
    }

    public void b0(int i10, int i11, byte[] bArr) {
        try {
            System.arraycopy(bArr, i10, (byte[]) this.f922d, this.f921c, i11);
            this.f921c += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new com.google.android.recaptcha.internal.H(this.f921c, this.f920b, i11, e10);
        }
    }

    public void k() {
        if (((OutputStream) this.f923e) != null) {
            w();
        }
    }

    public int l() {
        Ac.h hVar = (Ac.h) this.f923e;
        if (hVar == null) {
            return ((String) this.f922d).length();
        }
        return (hVar.f746b - hVar.f()) + (((String) this.f922d).length() - (this.f921c - this.f920b));
    }

    public boolean m(int i10) {
        CharSequence charSequence = (CharSequence) this.f922d;
        int i11 = this.f920b + 1;
        if (i10 > this.f921c || i11 > i10) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i10))) {
            int i12 = i10 - 1;
            if (!Character.isSurrogate(charSequence.charAt(i12))) {
                if (!h2.j.d()) {
                    return false;
                }
                h2.j a2 = h2.j.a();
                if (a2.c() != 1 || a2.b(charSequence, i12) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean n(int i10) {
        int i11 = this.f920b + 1;
        if (i10 > this.f921c || i11 > i10) {
            return false;
        }
        return jc.g.G(Character.codePointBefore((CharSequence) this.f922d, i10));
    }

    public boolean o(int i10) {
        b(i10);
        if (!((BreakIterator) this.f923e).isBoundary(i10)) {
            return false;
        }
        if (q(i10) && q(i10 - 1) && q(i10 + 1)) {
            return false;
        }
        return i10 <= 0 || i10 >= ((CharSequence) this.f922d).length() - 1 || !(p(i10) || p(i10 + 1));
    }

    public boolean p(int i10) {
        CharSequence charSequence = (CharSequence) this.f922d;
        int i11 = i10 - 1;
        Character.UnicodeBlock of2 = Character.UnicodeBlock.of(charSequence.charAt(i11));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (Intrinsics.areEqual(of2, unicodeBlock) && Intrinsics.areEqual(Character.UnicodeBlock.of(charSequence.charAt(i10)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return Intrinsics.areEqual(Character.UnicodeBlock.of(charSequence.charAt(i10)), unicodeBlock) && Intrinsics.areEqual(Character.UnicodeBlock.of(charSequence.charAt(i11)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean q(int i10) {
        CharSequence charSequence = (CharSequence) this.f922d;
        int i11 = this.f920b;
        if (i10 >= this.f921c || i11 > i10) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i10)) && !Character.isSurrogate(charSequence.charAt(i10))) {
            if (!h2.j.d()) {
                return false;
            }
            h2.j a2 = h2.j.a();
            if (a2.c() != 1 || a2.b(charSequence, i10) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean r(int i10) {
        int i11 = this.f920b;
        if (i10 >= this.f921c || i11 > i10) {
            return false;
        }
        return jc.g.G(Character.codePointAt((CharSequence) this.f922d, i10));
    }

    public void s(int i10, int i11, int i12, int i13) {
        int i14 = this.f921c;
        if (i10 < 0) {
            int i15 = this.f920b;
            i10 += i15;
            i11 += 4 - ((i15 + 4) % 8);
        }
        if (i11 < 0) {
            i11 += i14;
            i10 += 4 - ((i14 + 4) % 8);
        }
        ((byte[]) this.f922d)[(i10 * i14) + i11] = (byte) ((((CharSequence) this.f923e).charAt(i12) & (1 << (8 - i13))) == 0 ? 0 : 1);
    }

    public String toString() {
        switch (this.f919a) {
            case 5:
                Ac.h hVar = (Ac.h) this.f923e;
                if (hVar == null) {
                    return (String) this.f922d;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) this.f922d, 0, this.f920b);
                sb2.append((char[]) hVar.f749e, 0, hVar.f747c);
                char[] cArr = (char[]) hVar.f749e;
                int i10 = hVar.f748d;
                sb2.append(cArr, i10, hVar.f746b - i10);
                String str = (String) this.f922d;
                sb2.append((CharSequence) str, this.f921c, str.length());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public int u(int i10) {
        b(i10);
        int following = ((BreakIterator) this.f923e).following(i10);
        return (q(following + (-1)) && q(following) && !p(following)) ? u(following) : following;
    }

    public int v(int i10) {
        b(i10);
        int preceding = ((BreakIterator) this.f923e).preceding(i10);
        return (q(preceding) && m(preceding) && !p(preceding)) ? v(preceding) : preceding;
    }

    public void w() {
        OutputStream outputStream = (OutputStream) this.f923e;
        if (outputStream == null) {
            throw new C0110g();
        }
        outputStream.write((byte[]) this.f922d, 0, this.f921c);
        this.f921c = 0;
    }

    public void x(int i10, int i11, String str) {
        if (i10 > i11) {
            j1.a.a("start index must be less than or equal to end index: " + i10 + " > " + i11);
        }
        if (i10 < 0) {
            j1.a.a("start must be non-negative, but was " + i10);
        }
        Ac.h hVar = (Ac.h) this.f923e;
        if (hVar == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i10, 64);
            int min2 = Math.min(((String) this.f922d).length() - i11, 64);
            String str2 = (String) this.f922d;
            int i12 = i10 - min;
            Intrinsics.b(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i12, i10, cArr, 0);
            String str3 = (String) this.f922d;
            int i13 = max - min2;
            int i14 = min2 + i11;
            Intrinsics.b(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i11, i14, cArr, i13);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            Ac.h hVar2 = new Ac.h(6);
            hVar2.f746b = max;
            hVar2.f749e = cArr;
            hVar2.f747c = length;
            hVar2.f748d = i13;
            this.f923e = hVar2;
            this.f920b = i12;
            this.f921c = i14;
            return;
        }
        int i15 = this.f920b;
        int i16 = i10 - i15;
        int i17 = i11 - i15;
        if (i16 < 0 || i17 > hVar.f746b - hVar.f()) {
            this.f922d = toString();
            this.f923e = null;
            this.f920b = -1;
            this.f921c = -1;
            x(i10, i11, str);
            return;
        }
        int length2 = str.length() - (i17 - i16);
        if (length2 > hVar.f()) {
            int f6 = length2 - hVar.f();
            int i18 = hVar.f746b;
            do {
                i18 *= 2;
            } while (i18 - hVar.f746b < f6);
            char[] cArr2 = new char[i18];
            ArraysKt.w((char[]) hVar.f749e, cArr2, 0, 0, hVar.f747c);
            int i19 = hVar.f746b;
            int i20 = hVar.f748d;
            int i21 = i19 - i20;
            int i22 = i18 - i21;
            ArraysKt.w((char[]) hVar.f749e, cArr2, i22, i20, i21 + i20);
            hVar.f749e = cArr2;
            hVar.f746b = i18;
            hVar.f748d = i22;
        }
        int i23 = hVar.f747c;
        if (i16 < i23 && i17 <= i23) {
            int i24 = i23 - i17;
            char[] cArr3 = (char[]) hVar.f749e;
            ArraysKt.w(cArr3, cArr3, hVar.f748d - i24, i17, i23);
            hVar.f747c = i16;
            hVar.f748d -= i24;
        } else if (i16 >= i23 || i17 < i23) {
            int f10 = hVar.f() + i16;
            int f11 = hVar.f() + i17;
            int i25 = hVar.f748d;
            char[] cArr4 = (char[]) hVar.f749e;
            ArraysKt.w(cArr4, cArr4, hVar.f747c, i25, f10);
            hVar.f747c += f10 - i25;
            hVar.f748d = f11;
        } else {
            hVar.f748d = hVar.f() + i17;
            hVar.f747c = i16;
        }
        str.getChars(0, str.length(), (char[]) hVar.f749e, hVar.f747c);
        hVar.f747c = str.length() + hVar.f747c;
    }

    public void y(Intent intent) {
        this.f923e = intent;
    }

    public void z(int i10, int i11) {
        this.f921c = i10;
        this.f920b = i11;
    }

    public C0111h(int i10, byte[] bArr) {
        this.f919a = 2;
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(j0.f.g(length, "Array range is invalid. Buffer.length=", i10, ", offset=0, length="));
        }
        this.f922d = bArr;
        this.f921c = 0;
        this.f920b = i10;
    }

    public C0111h(CharSequence charSequence, int i10, Locale locale) {
        this.f919a = 3;
        this.f922d = charSequence;
        if (charSequence.length() < 0) {
            j1.a.a("input start index is outside the CharSequence");
        }
        if (i10 < 0 || i10 > charSequence.length()) {
            j1.a.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f923e = wordInstance;
        this.f920b = Math.max(0, -50);
        this.f921c = Math.min(charSequence.length(), i10 + 50);
        wordInstance.setText(new C3159h(charSequence, i10));
    }

    public C0111h(String str, int i10, int i11) {
        this.f919a = 8;
        this.f923e = str;
        this.f921c = i10;
        this.f920b = i11;
        byte[] bArr = new byte[i10 * i11];
        this.f922d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public C0111h(int i10, String str, int i11, String str2) {
        this.f919a = 9;
        this.f920b = i10;
        this.f922d = str;
        this.f921c = i11;
        this.f923e = str2;
    }

    public C0111h(IntentSender intentSender) {
        this.f919a = 4;
        Intrinsics.d(intentSender, "intentSender");
        this.f922d = intentSender;
    }

    public C0111h(OutputStream outputStream, byte[] bArr) {
        this.f919a = 0;
        this.f923e = outputStream;
        this.f922d = bArr;
        this.f921c = 0;
        this.f920b = bArr.length;
    }

    public C0111h(int i10, int i11, float[] fArr, float[] fArr2) {
        this.f919a = 6;
        this.f920b = i10;
        P4.y.k(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.f922d = fArr;
        this.f923e = fArr2;
        this.f921c = i11;
    }

    public C0111h(C0111h c0111h) {
        this.f919a = 7;
        float[] fArr = (float[]) c0111h.f922d;
        this.f920b = fArr.length / 3;
        this.f922d = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        float[] fArr2 = (float[]) c0111h.f923e;
        this.f923e = (FloatBuffer) ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr2).flip();
        int i10 = c0111h.f921c;
        if (i10 == 1) {
            this.f921c = 5;
        } else if (i10 != 2) {
            this.f921c = 4;
        } else {
            this.f921c = 6;
        }
    }

    public C0111h(Wc.m mVar, com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.f919a = 1;
        this.f922d = new SparseArray();
        this.f923e = mVar;
        TypedArray typedArray = (TypedArray) iVar.f28678c;
        this.f920b = typedArray.getResourceId(28, 0);
        this.f921c = typedArray.getResourceId(52, 0);
    }
}

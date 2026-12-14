package com.incognia.internal;

import A.B;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class U8s {

    /* renamed from: b, reason: collision with root package name */
    public final wyZ f36490b;

    public U8s(W6 w6, wyZ wyz) {
        this.f36490b = wyz;
    }

    public final Map b(byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3;
        P3H b7 = this.f36490b.b();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat((String) wGk.cr.getValue(), Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone((String) wGk.f38450O0.getValue()));
        String format = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        String str = b7.sVU;
        String str2 = b7.PqK;
        String valueOf = String.valueOf(b7.f36173V);
        String str3 = b7.f36176f9;
        String str4 = b7.olU;
        String valueOf2 = String.valueOf(70901);
        String str5 = (String) wGk.yz.getValue();
        byte[] bArr4 = {(byte) 63350, (byte) 130558284, (byte) 1607, (byte) 324, (byte) 105683542, (byte) 200907056, (byte) 2923, (byte) 349664586, (byte) 114, (byte) 96885, (byte) 106, (byte) 1780818, (byte) 402316624, (byte) 63, (byte) 5168, (byte) 868, (byte) 227188310, (byte) 867, (byte) 15189, (byte) 294190124, (byte) 16236, (byte) 486491767, (byte) 313291592, (byte) 404583, (byte) 8350582, (byte) 1406574, (byte) 570929, (byte) 75625, (byte) 344, (byte) 133683, (byte) 487009, (byte) 1215312};
        if (bArr.length == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr5 = new byte[32];
            int i10 = 2;
            while (true) {
                bArr5[i10 - 2] = bArr[bArr.length / i10];
                if (i10 == 33) {
                    break;
                }
                i10++;
            }
            bArr2 = bArr5;
        }
        byte[] copyOf = Arrays.copyOf(bArr4, bArr2.length + 32);
        System.arraycopy(bArr2, 0, copyOf, 32, bArr2.length);
        Arrays.fill(bArr4, (byte) 0);
        iAM iam = new iAM(copyOf);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(format);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(valueOf);
        sb2.append(str3);
        String q5 = B.q(sb2, str4, valueOf2);
        t9 t9Var = iam.f37403W;
        t9Var.getClass();
        t9Var.b(bArr.length, bArr);
        iam.f37403W.b(q5.getBytes(Charset.forName(str5)));
        byte[] bytes = q5.getBytes(Charset.forName(str5));
        if (bytes.length == 0) {
            bArr3 = new byte[0];
        } else {
            byte[] bArr6 = new byte[16];
            int i11 = 2;
            while (true) {
                bArr6[i11 - 2] = bytes[bytes.length / i11];
                if (i11 == 17) {
                    break;
                }
                i11++;
            }
            bArr3 = bArr6;
        }
        t9 t9Var2 = iam.f37403W;
        t9Var2.getClass();
        t9Var2.b(bArr3.length, bArr3);
        t9 t9Var3 = new t9();
        byte[] b8 = xFC.b(iAM.sVU, iAM.b(iam.f37404b));
        byte[] b10 = iam.f37403W.b();
        int length = b8.length;
        int i12 = length + 32;
        byte[] bArr7 = new byte[i12];
        System.arraycopy(b8, 0, bArr7, 0, length);
        System.arraycopy(b10, 0, bArr7, length, 32);
        t9Var3.b(i12, bArr7);
        return kotlin.collections.y.q(new Pair((String) wGk.pNs.getValue(), cT.f9(3, t9Var3.b())), new Pair((String) wGk.f38495am.getValue(), "3"), new Pair((String) wGk.TE.getValue(), "4"), new Pair((String) wGk.RcJ.getValue(), format), new Pair((String) wGk.f38466Rh.getValue(), str), new Pair((String) wGk.f38409Ci.getValue(), str2), new Pair((String) wGk.sG.getValue(), valueOf), new Pair((String) wGk.nhe.getValue(), str3), new Pair((String) wGk.l2r.getValue(), str4), new Pair((String) wGk.vs.getValue(), valueOf2));
    }
}

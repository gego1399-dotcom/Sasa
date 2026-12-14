package Ig;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.recaptcha.internal.C2537s2;
import com.google.android.recaptcha.internal.C2598z0;
import com.google.android.recaptcha.internal.Q0;
import de.C2957h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import me.InterfaceC4250a;

/* loaded from: classes4.dex */
public final class J implements InterfaceC4250a {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f7985a;

    /* renamed from: b, reason: collision with root package name */
    public int f7986b;

    public J(C2957h c2957h) {
        this.f7985a = new ArrayList();
        this.f7986b = 0;
        c2957h.getClass();
        ae.j jVar = new ae.j(c2957h);
        while (jVar.hasNext()) {
            this.f7985a.add(((le.c) jVar.next()).f51393a);
        }
        this.f7986b = Math.max(1, this.f7985a.size());
        for (int i10 = 0; i10 < this.f7985a.size(); i10++) {
            this.f7986b = h((CharSequence) this.f7985a.get(i10)) + this.f7986b;
        }
        e();
    }

    public static int h(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            char charAt = charSequence.charAt(i10);
            if (charAt <= 127) {
                i11++;
            } else if (charAt <= 2047) {
                i11 += 2;
            } else if (Character.isHighSurrogate(charAt)) {
                i11 += 4;
                i10++;
            } else {
                i11 += 3;
            }
            i10++;
        }
        return i11;
    }

    @Override // me.InterfaceC4250a
    public boolean a(byte[] bArr) {
        this.f7985a.add(bArr);
        this.f7986b += bArr.length;
        return true;
    }

    @Override // me.InterfaceC4250a
    public D2.a b() {
        ArrayList arrayList = this.f7985a;
        byte[] bArr = new byte[this.f7986b];
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            byte[] bArr2 = (byte[]) arrayList.get(i11);
            System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
            i10 += bArr2.length;
        }
        return new D2.a(12);
    }

    public void c(InterfaceC0531q interfaceC0531q) {
        ArrayList arrayList = this.f7985a;
        int i10 = this.f7986b;
        this.f7986b = i10 + 1;
        arrayList.add(i10, interfaceC0531q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.J.d(java.lang.Object):void");
    }

    public void e() {
        String str;
        ArrayList arrayList = this.f7985a;
        if (this.f7986b > 768) {
            throw new Yd.d(Rh.C.k(this.f7986b, ").", new StringBuilder("Data has a key path longer than 768 bytes (")));
        }
        if (arrayList.size() > 32) {
            StringBuilder sb2 = new StringBuilder("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle ");
            if (arrayList.size() != 0) {
                StringBuilder sb3 = new StringBuilder("in path '");
                StringBuilder sb4 = new StringBuilder();
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (i10 > 0) {
                        sb4.append("/");
                    }
                    sb4.append((String) arrayList.get(i10));
                }
                sb3.append(sb4.toString());
                sb3.append("'");
                str = sb3.toString();
            } else {
                str = "";
            }
            sb2.append(str);
            throw new Yd.d(sb2.toString());
        }
    }

    public void f() {
        ArrayList arrayList = this.f7985a;
        this.f7986b -= h((String) arrayList.remove(arrayList.size() - 1));
        if (arrayList.size() > 0) {
            this.f7986b--;
        }
    }

    public void g(String str) {
        ArrayList arrayList = this.f7985a;
        if (arrayList.size() > 0) {
            this.f7986b++;
        }
        arrayList.add(str);
        this.f7986b = h(str) + this.f7986b;
        e();
    }

    public void i(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            for (String str : map.keySet()) {
                if (!str.startsWith(".")) {
                    g(str);
                    i(map.get(str));
                    f();
                }
            }
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i10 = 0; i10 < list.size(); i10++) {
                g(Integer.toString(i10));
                i(list.get(i10));
                f();
            }
        }
    }

    public int j(long j10) {
        long j11;
        int[] iArr = {783368690, 2033355106, 1011212548, -1019590554, -1840431076, 450100676, 21082158, 1189641421, 1025202362};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = i17 % 1025202362;
        long[] jArr = {572660336, 1946443174, 827031559, -838041696, -1952800191, 225735627, 63423617, 2084420925, 1937477084};
        long j12 = jArr[0];
        long j13 = jArr[1];
        long j14 = jArr[2];
        long j15 = jArr[3];
        long j16 = jArr[4];
        long j17 = jArr[5];
        long j18 = jArr[6];
        long j19 = jArr[7];
        long j20 = (((((~j12) & j13) | j14) + ((j12 & j15) | j16)) - j17) + j18;
        long j21 = j19 % 1937477084;
        if (j10 >= 0) {
            j11 = (this.f7986b + (u ^ i18)) - j10;
        } else {
            j11 = (j20 ^ j21) + (-j10);
        }
        if (j11 < 0 || j11 >= this.f7986b) {
            throw new C2598z0();
        }
        return (int) j11;
    }

    public void k(C2537s2 c2537s2) {
        int[] iArr = {619290071, 707839669, 1439652248, 1857062437, 1153777986, -1073983953, 110861465, 1431419379, 620145550};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = this.f7986b;
        if (i18 >= ((i17 % 620145550) ^ u)) {
            throw new Q0();
        }
        ArrayList arrayList = this.f7985a;
        if (i18 == arrayList.size()) {
            arrayList.add(c2537s2);
        } else {
            arrayList.set(this.f7986b, c2537s2);
        }
        this.f7986b++;
    }

    public C2537s2 l() {
        int[] iArr = {1246322141, 1353851113, 767563284, -47045399, -1353918698, 1098913221, 38700441, 1600766768, 649830540};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = i17 % 649830540;
        int i19 = this.f7986b;
        if (i19 <= 0) {
            throw new C2598z0();
        }
        int i20 = i18 ^ u;
        ArrayList arrayList = this.f7985a;
        C2537s2 c2537s2 = (C2537s2) arrayList.get(i19 + i20);
        arrayList.set(this.f7986b + i20, null);
        this.f7986b += i20;
        return c2537s2;
    }

    public C2537s2 m(long j10) {
        return (C2537s2) this.f7985a.get(j(j10));
    }

    public J(int i10) {
        switch (i10) {
            case 1:
                this.f7985a = new ArrayList();
                this.f7986b = 0;
                break;
            default:
                this.f7985a = new ArrayList();
                this.f7986b = 0;
                break;
        }
    }
}

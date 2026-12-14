package ie;

import Ak.C0111h;
import B.a1;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import d1.C2832c;
import d1.C2836g;
import gf.EnumC3373a;
import i1.C3641D;
import i1.InterfaceC3644G;
import i1.q;
import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.V0;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.EnumMap;
import je.InterfaceC3940a;
import jm.EnumC3996a;
import k3.F;
import k3.InterfaceC4016g;
import k3.m;
import k3.p;
import k3.y;
import kf.C4039b;
import kotlin.jvm.internal.Intrinsics;
import l.InterfaceC4095b;
import le.k;
import nf.C4430a;
import rh.InterfaceC4723b;

/* loaded from: classes.dex */
public final class i implements InterfaceC3940a, io.sentry.cache.tape.d, IClientReportRecorder, io.sentry.hints.i, InterfaceC3644G, InterfaceC4016g, p, InterfaceC4095b, InterfaceC4723b, q, gf.d, Aj.j, nf.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47164a;

    public /* synthetic */ i(int i10) {
        this.f47164a = i10;
    }

    private final void m() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0044, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0081, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0074, code lost:
    
        if (r11 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean n(j2.C3904b r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie.i.n(j2.b, android.text.Editable, int, int, boolean):boolean");
    }

    private final void t(y yVar) {
    }

    @Override // k3.p
    public F B(int i10, int i11) {
        switch (this.f47164a) {
            case 12:
                throw new UnsupportedOperationException();
            default:
                return new m();
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void a(DiscardReason discardReason, DataCategory dataCategory) {
    }

    @Override // k3.InterfaceC4016g
    public long b(long j10) {
        return j10;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void c(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void d(DiscardReason discardReason, DataCategory dataCategory, long j10) {
    }

    @Override // io.sentry.cache.tape.d
    public Object e(byte[] bArr) {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            if (dataInputStream.readShort() == 1) {
                long readLong = dataInputStream.readLong();
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 1000) {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[readInt];
                    for (int i10 = 0; i10 < readInt; i10++) {
                        String readUTF = dataInputStream.readUTF();
                        String readUTF2 = dataInputStream.readUTF();
                        boolean readBoolean = dataInputStream.readBoolean();
                        String readUTF3 = dataInputStream.readUTF();
                        if (readBoolean) {
                            readUTF3 = null;
                        }
                        stackTraceElementArr[i10] = new StackTraceElement(readUTF, readUTF2, readUTF3, dataInputStream.readInt());
                    }
                    return new io.sentry.android.core.anr.f(readLong, stackTraceElementArr);
                }
            }
        } catch (EOFException unused) {
        }
        return null;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public void f(DiscardReason discardReason, V0 v02) {
    }

    @Override // gf.d
    public C4039b g(String str, int i10, EnumMap enumMap) {
        int i11;
        int i12;
        nf.f fVar;
        C4039b c4039b;
        int i13;
        int i14;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i10 != 6) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(AbstractC1704b.x(i10)));
        }
        nf.g gVar = (nf.g) enumMap.get(EnumC3373a.f45336c);
        if (gVar == null) {
            gVar = nf.g.f53034a;
        }
        if (enumMap.get(EnumC3373a.f45337d) != null) {
            throw new ClassCastException();
        }
        if (enumMap.get(EnumC3373a.f45338e) != null) {
            throw new ClassCastException();
        }
        int i15 = 1;
        int i16 = 0;
        nf.c[] cVarArr = {new i(29), new C4430a(i15), new nf.h(i16), new nf.h(i15), new C4430a(2), new C4430a(i16)};
        nf.d dVar = new nf.d(str);
        dVar.f53015b = gVar;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 236);
            dVar.f53020g = 2;
            dVar.f53017d += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 237);
            dVar.f53020g = 2;
            dVar.f53017d += 7;
        }
        int i17 = 0;
        while (dVar.b()) {
            cVarArr[i17].k(dVar);
            int i18 = dVar.f53018e;
            if (i18 >= 0) {
                dVar.f53018e = -1;
                i17 = i18;
            }
        }
        StringBuilder sb2 = dVar.f53016c;
        int length = sb2.length();
        dVar.c(sb2.length());
        int i19 = dVar.f53019f.f53027b;
        if (length < i19 && i17 != 0 && i17 != 5 && i17 != 4) {
            dVar.d((char) 254);
        }
        if (sb2.length() < i19) {
            sb2.append((char) 129);
        }
        while (sb2.length() < i19) {
            int length2 = ((sb2.length() + 1) * 149) % 253;
            int i20 = length2 + 130;
            if (i20 > 254) {
                i20 = length2 - 124;
            }
            sb2.append((char) i20);
        }
        String sb3 = sb2.toString();
        nf.f e10 = nf.f.e(sb3.length(), gVar);
        int i21 = e10.f53030e;
        int i22 = e10.f53029d;
        int[] iArr = nf.e.f53021a;
        int length3 = sb3.length();
        int i23 = e10.f53027b;
        int i24 = e10.f53028c;
        if (length3 != i23) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb4 = new StringBuilder(i23 + i24);
        sb4.append(sb3);
        int c2 = e10.c();
        if (c2 == 1) {
            sb4.append(nf.e.a(i24, sb3));
        } else {
            sb4.setLength(sb4.capacity());
            int[] iArr2 = new int[c2];
            int[] iArr3 = new int[c2];
            int[] iArr4 = new int[c2];
            int i25 = 0;
            while (i25 < c2) {
                int i26 = i25 + 1;
                iArr2[i25] = e10.a(i26);
                iArr3[i25] = e10.f53033h;
                iArr4[i25] = 0;
                if (i25 > 0) {
                    iArr4[i25] = iArr4[i25 - 1] + iArr2[i25];
                }
                i25 = i26;
            }
            for (int i27 = 0; i27 < c2; i27++) {
                StringBuilder sb5 = new StringBuilder(iArr2[i27]);
                for (int i28 = i27; i28 < i23; i28 += c2) {
                    sb5.append(sb3.charAt(i28));
                }
                String a2 = nf.e.a(iArr3[i27], sb5.toString());
                int i29 = i27;
                int i30 = 0;
                while (i29 < iArr3[i27] * c2) {
                    sb4.setCharAt(i23 + i29, a2.charAt(i30));
                    i29 += c2;
                    i30++;
                }
            }
        }
        String sb6 = sb4.toString();
        int b7 = e10.b() * i22;
        int d7 = e10.d() * i21;
        C0111h c0111h = new C0111h(sb6, b7, d7);
        int i31 = c0111h.f921c;
        byte[] bArr = (byte[]) c0111h.f922d;
        int i32 = 0;
        int i33 = 0;
        int i34 = 4;
        while (true) {
            if (i34 == d7 && i32 == 0) {
                int i35 = d7 - 1;
                c0111h.s(i35, i16, i33, i15);
                c0111h.s(i35, i15, i33, 2);
                c0111h.s(i35, 2, i33, 3);
                c0111h.s(i16, b7 - 2, i33, 4);
                int i36 = b7 - 1;
                c0111h.s(i16, i36, i33, 5);
                c0111h.s(1, i36, i33, 6);
                c0111h.s(2, i36, i33, 7);
                c0111h.s(3, i36, i33, 8);
                i33++;
            }
            i11 = d7 - 2;
            if (i34 == i11 && i32 == 0 && b7 % 4 != 0) {
                c0111h.s(d7 - 3, 0, i33, 1);
                c0111h.s(i11, 0, i33, 2);
                c0111h.s(d7 - 1, 0, i33, 3);
                c0111h.s(0, b7 - 4, i33, 4);
                c0111h.s(0, b7 - 3, i33, 5);
                c0111h.s(0, b7 - 2, i33, 6);
                int i37 = b7 - 1;
                c0111h.s(0, i37, i33, 7);
                c0111h.s(1, i37, i33, 8);
                i33++;
            }
            if (i34 == i11 && i32 == 0 && b7 % 8 == 4) {
                c0111h.s(d7 - 3, 0, i33, 1);
                c0111h.s(i11, 0, i33, 2);
                c0111h.s(d7 - 1, 0, i33, 3);
                c0111h.s(0, b7 - 2, i33, 4);
                int i38 = b7 - 1;
                c0111h.s(0, i38, i33, 5);
                c0111h.s(1, i38, i33, 6);
                c0111h.s(2, i38, i33, 7);
                c0111h.s(3, i38, i33, 8);
                i33++;
            }
            if (i34 == d7 + 4 && i32 == 2 && b7 % 8 == 0) {
                int i39 = d7 - 1;
                c0111h.s(i39, 0, i33, 1);
                int i40 = b7 - 1;
                c0111h.s(i39, i40, i33, 2);
                int i41 = b7 - 3;
                i12 = i31;
                c0111h.s(0, i41, i33, 3);
                int i42 = b7 - 2;
                fVar = e10;
                c0111h.s(0, i42, i33, 4);
                c0111h.s(0, i40, i33, 5);
                c0111h.s(1, i41, i33, 6);
                c0111h.s(1, i42, i33, 7);
                c0111h.s(1, i40, i33, 8);
                i33++;
            } else {
                i12 = i31;
                fVar = e10;
            }
            while (true) {
                if (i34 < d7 && i32 >= 0 && bArr[(i34 * i12) + i32] < 0) {
                    c0111h.A(i34, i32, i33);
                    i33++;
                }
                int i43 = i34 - 2;
                int i44 = i32 + 2;
                if (i43 < 0 || i44 >= b7) {
                    break;
                }
                i34 = i43;
                i32 = i44;
            }
            int i45 = i34 - 1;
            int i46 = i32 + 5;
            while (true) {
                if (i45 >= 0 && i46 < b7 && bArr[(i45 * i12) + i46] < 0) {
                    c0111h.A(i45, i46, i33);
                    i33++;
                }
                int i47 = i45 + 2;
                int i48 = i46 - 2;
                if (i47 >= d7 || i48 < 0) {
                    break;
                }
                i45 = i47;
                i46 = i48;
            }
            i34 = i45 + 5;
            i32 = i46 - 1;
            if (i34 >= d7 && i32 >= b7) {
                break;
            }
            i15 = 1;
            i31 = i12;
            i16 = 0;
            e10 = fVar;
        }
        int i49 = b7 - 1;
        int i50 = d7 - 1;
        if (bArr[(i50 * i12) + i49] < 0) {
            int i51 = (i50 * i12) + i49;
            byte b8 = (byte) 1;
            bArr[i51] = b8;
            bArr[(i11 * i12) + (b7 - 2)] = b8;
        }
        int b10 = fVar.b() * i22;
        int d8 = fVar.d() * i21;
        boolean z5 = true;
        a1 a1Var = new a1((fVar.b() * i22) + (fVar.b() << 1), (fVar.d() * i21) + (fVar.d() << 1));
        int i52 = 0;
        int i53 = 0;
        while (i53 < d8) {
            int i54 = i53 % i21;
            if (i54 == 0) {
                int i55 = 0;
                int i56 = 0;
                while (i55 < (fVar.b() * i22) + (fVar.b() << 1)) {
                    a1Var.v(i56, i52, i55 % 2 == 0 ? z5 : false);
                    i56++;
                    i55++;
                    z5 = true;
                }
                i52++;
            }
            int i57 = 0;
            for (int i58 = 0; i58 < b10; i58++) {
                int i59 = i58 % i22;
                if (i59 == 0) {
                    a1Var.v(i57, i52, true);
                    i57++;
                }
                a1Var.v(i57, i52, bArr[(i53 * i12) + i58] == 1);
                int i60 = i57 + 1;
                if (i59 == i22 - 1) {
                    a1Var.v(i60, i52, i53 % 2 == 0);
                    i57 += 2;
                } else {
                    i57 = i60;
                }
            }
            int i61 = i52 + 1;
            if (i54 == i21 - 1) {
                int i62 = 0;
                for (int i63 = 0; i63 < (fVar.b() * i22) + (fVar.b() << 1); i63++) {
                    a1Var.v(i62, i61, true);
                    i62++;
                }
                i52 += 2;
            } else {
                i52 = i61;
            }
            i53++;
            z5 = true;
        }
        int i64 = a1Var.f1119c;
        int i65 = a1Var.f1118b;
        int max = Math.max(200, i65);
        int max2 = Math.max(200, i64);
        int min = Math.min(max / i65, max2 / i64);
        int i66 = (max - (i65 * min)) / 2;
        int i67 = (max2 - (i64 * min)) / 2;
        if (200 < i64 || 200 < i65) {
            c4039b = new C4039b(i65, i64);
            i13 = 0;
            i14 = 0;
        } else {
            c4039b = new C4039b(200, 200);
            i13 = i66;
            i14 = i67;
        }
        int[] iArr5 = c4039b.f50658d;
        int length4 = iArr5.length;
        for (int i68 = 0; i68 < length4; i68++) {
            iArr5[i68] = 0;
        }
        int i69 = i14;
        int i70 = 0;
        while (i70 < i64) {
            int i71 = i13;
            int i72 = 0;
            while (i72 < i65) {
                if (a1Var.t(i72, i70) == 1) {
                    c4039b.c(i71, i69, min, min);
                }
                i72++;
                i71 += min;
            }
            i70++;
            i69 += min;
        }
        return c4039b;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        return new V9.f(new V9.c());
    }

    @Override // je.InterfaceC3940a
    public le.p h(k kVar, le.p pVar, boolean z5) {
        return null;
    }

    @Override // io.sentry.cache.tape.d
    public void i(Comparable comparable, OutputStream outputStream) {
        io.sentry.android.core.anr.f fVar = (io.sentry.android.core.anr.f) comparable;
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        try {
            fVar.a(dataOutputStream);
            dataOutputStream.flush();
            outputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th2) {
            try {
                dataOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public SentryEnvelope j(SentryEnvelope sentryEnvelope) {
        return sentryEnvelope;
    }

    @Override // nf.c
    public void k(nf.d dVar) {
        int i10;
        String str = dVar.f53014a;
        int i11 = dVar.f53017d;
        int length = str.length();
        if (i11 < length) {
            char charAt = str.charAt(i11);
            i10 = 0;
            while (kotlin.jvm.internal.j.S(charAt) && i11 < length) {
                i10++;
                i11++;
                if (i11 < length) {
                    charAt = str.charAt(i11);
                }
            }
        } else {
            i10 = 0;
        }
        if (i10 >= 2) {
            char charAt2 = str.charAt(dVar.f53017d);
            char charAt3 = str.charAt(dVar.f53017d + 1);
            if (kotlin.jvm.internal.j.S(charAt2) && kotlin.jvm.internal.j.S(charAt3)) {
                dVar.d((char) ((charAt3 - '0') + ((charAt2 - '0') * 10) + 130));
                dVar.f53017d += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + charAt2 + charAt3);
            }
        }
        char a2 = dVar.a();
        int X10 = kotlin.jvm.internal.j.X(str, dVar.f53017d, 0);
        if (X10 == 0) {
            if (!kotlin.jvm.internal.j.U(a2)) {
                dVar.d((char) (a2 + 1));
                dVar.f53017d++;
                return;
            } else {
                dVar.d((char) 235);
                dVar.d((char) (a2 - 127));
                dVar.f53017d++;
                return;
            }
        }
        if (X10 == 1) {
            dVar.d((char) 230);
            dVar.f53018e = 1;
            return;
        }
        if (X10 == 2) {
            dVar.d((char) 239);
            dVar.f53018e = 2;
            return;
        }
        if (X10 == 3) {
            dVar.d((char) 238);
            dVar.f53018e = 3;
        } else if (X10 == 4) {
            dVar.d((char) 240);
            dVar.f53018e = 4;
        } else {
            if (X10 != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(X10)));
            }
            dVar.d((char) 231);
            dVar.f53018e = 5;
        }
    }

    public void l(String msg) {
        Intrinsics.d(msg, "msg");
        p(EnumC3996a.f50273a, msg);
    }

    @Override // i1.q
    public int o(int i10) {
        return i10 <= 5 ? i10 : i10 - 1;
    }

    public void p(EnumC3996a enumC3996a, String msg) {
        Intrinsics.d(msg, "msg");
        EnumC3996a.f50277e.compareTo(enumC3996a);
    }

    @Override // k3.p
    public void q(y yVar) {
        switch (this.f47164a) {
            case 12:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // i1.q
    public int r(int i10) {
        return i10 <= 5 ? i10 : i10 + 1;
    }

    @Override // i1.InterfaceC3644G
    public C3641D s(C2836g text) {
        Intrinsics.d(text, "text");
        String str = text.f41673b;
        StringBuilder sb2 = new StringBuilder(true & true ? 16 : 0);
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            int i12 = i11 + 1;
            sb2.append(str.charAt(i10));
            if (i11 == 4 && str.length() > 5) {
                sb2.append('-');
            }
            i10++;
            i11 = i12;
        }
        String sb3 = sb2.toString();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            arrayList2.add(((C2832c) arrayList.get(i13)).a(sb2.length()));
        }
        return new C3641D(new C2836g(sb3, arrayList2), new i(18));
    }

    @Override // k3.p
    public void y() {
        switch (this.f47164a) {
            case 12:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }
}

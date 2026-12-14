package I3;

import A.B;
import C2.AbstractC0209b;
import C2.AbstractC0211d;
import C2.x;
import C2.y;
import android.text.SpannableStringBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class h extends j {

    /* renamed from: h, reason: collision with root package name */
    public final y f7455h = new y();

    /* renamed from: i, reason: collision with root package name */
    public final x f7456i = new x();

    /* renamed from: j, reason: collision with root package name */
    public int f7457j = -1;

    /* renamed from: k, reason: collision with root package name */
    public final int f7458k;

    /* renamed from: l, reason: collision with root package name */
    public final f[] f7459l;
    public f m;
    public List n;

    /* renamed from: o, reason: collision with root package name */
    public List f7460o;

    /* renamed from: p, reason: collision with root package name */
    public g f7461p;

    /* renamed from: q, reason: collision with root package name */
    public int f7462q;

    public h(int i10, List list) {
        this.f7458k = i10 == -1 ? 1 : i10;
        if (list != null) {
            byte[] bArr = AbstractC0211d.f2328a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b7 = ((byte[]) list.get(0))[0];
            }
        }
        this.f7459l = new f[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f7459l[i11] = new f();
        }
        this.m = this.f7459l[0];
    }

    @Override // I3.j
    public final k f() {
        List list = this.n;
        this.f7460o = list;
        list.getClass();
        return new k(list);
    }

    @Override // I3.j, H2.c
    public final void flush() {
        super.flush();
        this.n = null;
        this.f7460o = null;
        this.f7462q = 0;
        this.m = this.f7459l[0];
        l();
        this.f7461p = null;
    }

    @Override // I3.j
    public final void g(i iVar) {
        ByteBuffer byteBuffer = iVar.f6104d;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        y yVar = this.f7455h;
        yVar.K(limit, array);
        while (yVar.a() >= 3) {
            int z5 = yVar.z();
            int i10 = z5 & 3;
            boolean z6 = (z5 & 4) == 4;
            byte z10 = (byte) yVar.z();
            byte z11 = (byte) yVar.z();
            if (i10 == 2 || i10 == 3) {
                if (z6) {
                    if (i10 == 3) {
                        j();
                        int i11 = (z10 & 192) >> 6;
                        int i12 = this.f7457j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            l();
                            AbstractC0209b.g("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f7457j + " current=" + i11);
                        }
                        this.f7457j = i11;
                        int i13 = z10 & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        g gVar = new g(i11, i13);
                        this.f7461p = gVar;
                        gVar.f7454d = 1;
                        gVar.f7451a[0] = z11;
                    } else {
                        P4.y.k(i10 == 2);
                        g gVar2 = this.f7461p;
                        if (gVar2 == null) {
                            AbstractC0209b.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = gVar2.f7451a;
                            int i14 = gVar2.f7454d;
                            int i15 = i14 + 1;
                            gVar2.f7454d = i15;
                            bArr[i14] = z10;
                            gVar2.f7454d = i14 + 2;
                            bArr[i15] = z11;
                        }
                    }
                    g gVar3 = this.f7461p;
                    if (gVar3.f7454d == (gVar3.f7453c * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // I3.j
    public final boolean i() {
        return this.n != this.f7460o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void j() {
        char c2;
        int i10;
        boolean z5;
        g gVar = this.f7461p;
        if (gVar == null) {
            return;
        }
        int i11 = 2;
        if (gVar.f7454d != (gVar.f7453c * 2) - 1) {
            AbstractC0209b.b("DtvCcPacket ended prematurely; size is " + ((this.f7461p.f7453c * 2) - 1) + ", but current index is " + this.f7461p.f7454d + " (sequence number " + this.f7461p.f7452b + ");");
        }
        g gVar2 = this.f7461p;
        byte[] bArr = gVar2.f7451a;
        int i12 = gVar2.f7454d;
        x xVar = this.f7456i;
        xVar.o(i12, bArr);
        boolean z6 = false;
        while (true) {
            if (xVar.b() > 0) {
                int i13 = 3;
                int i14 = xVar.i(3);
                int i15 = xVar.i(5);
                if (i14 == 7) {
                    xVar.t(i11);
                    i14 = xVar.i(6);
                    if (i14 < 7) {
                        B.s(i14, "Invalid extended service number: ", "Cea708Decoder");
                    }
                }
                if (i15 == 0) {
                    if (i14 != 0) {
                        AbstractC0209b.g("Cea708Decoder", "serviceNumber is non-zero (" + i14 + ") when blockSize is 0");
                    }
                } else if (i14 != this.f7458k) {
                    xVar.u(i15);
                } else {
                    int g8 = (i15 * 8) + xVar.g();
                    while (xVar.g() < g8) {
                        int i16 = xVar.i(8);
                        if (i16 != 16) {
                            if (i16 <= 31) {
                                if (i16 != 0) {
                                    if (i16 == i13) {
                                        this.n = k();
                                    } else if (i16 != 8) {
                                        switch (i16) {
                                            case 12:
                                                l();
                                                break;
                                            case 13:
                                                this.m.a('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (i16 < 17 || i16 > 23) {
                                                    if (i16 < 24 || i16 > 31) {
                                                        B.s(i16, "Invalid C0 command: ", "Cea708Decoder");
                                                        break;
                                                    } else {
                                                        AbstractC0209b.g("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i16);
                                                        xVar.t(16);
                                                        break;
                                                    }
                                                } else {
                                                    AbstractC0209b.g("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i16);
                                                    xVar.t(8);
                                                    break;
                                                }
                                        }
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder = this.m.f7434b;
                                        int length = spannableStringBuilder.length();
                                        if (length > 0) {
                                            spannableStringBuilder.delete(length - 1, length);
                                        }
                                    }
                                }
                                i10 = i11;
                            } else if (i16 <= 127) {
                                if (i16 == 127) {
                                    this.m.a((char) 9835);
                                } else {
                                    this.m.a((char) (i16 & 255));
                                }
                                i10 = i11;
                                z6 = true;
                            } else {
                                if (i16 <= 159) {
                                    f[] fVarArr = this.f7459l;
                                    switch (i16) {
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                            z5 = true;
                                            int i17 = i16 - 128;
                                            if (this.f7462q != i17) {
                                                this.f7462q = i17;
                                                this.m = fVarArr[i17];
                                                break;
                                            }
                                            break;
                                        case 136:
                                            z5 = true;
                                            for (int i18 = 1; i18 <= 8; i18++) {
                                                if (xVar.h()) {
                                                    f fVar = fVarArr[8 - i18];
                                                    fVar.f7433a.clear();
                                                    fVar.f7434b.clear();
                                                    fVar.f7445o = -1;
                                                    fVar.f7446p = -1;
                                                    fVar.f7447q = -1;
                                                    fVar.f7449s = -1;
                                                    fVar.u = 0;
                                                }
                                            }
                                            break;
                                        case 137:
                                            for (int i19 = 1; i19 <= 8; i19++) {
                                                if (xVar.h()) {
                                                    fVarArr[8 - i19].f7436d = true;
                                                }
                                            }
                                            z5 = true;
                                            break;
                                        case 138:
                                            for (int i20 = 1; i20 <= 8; i20++) {
                                                if (xVar.h()) {
                                                    fVarArr[8 - i20].f7436d = false;
                                                }
                                            }
                                            z5 = true;
                                            break;
                                        case 139:
                                            for (int i21 = 1; i21 <= 8; i21++) {
                                                if (xVar.h()) {
                                                    fVarArr[8 - i21].f7436d = !r1.f7436d;
                                                }
                                            }
                                            z5 = true;
                                            break;
                                        case 140:
                                            for (int i22 = 1; i22 <= 8; i22++) {
                                                if (xVar.h()) {
                                                    fVarArr[8 - i22].d();
                                                }
                                            }
                                            z5 = true;
                                            break;
                                        case 141:
                                            xVar.t(8);
                                            z5 = true;
                                            break;
                                        case 142:
                                            z5 = true;
                                            break;
                                        case 143:
                                            l();
                                            z5 = true;
                                            break;
                                        case 144:
                                            int i23 = i11;
                                            if (!this.m.f7435c) {
                                                xVar.t(16);
                                                z5 = true;
                                                i13 = 3;
                                                break;
                                            } else {
                                                xVar.i(4);
                                                xVar.i(i23);
                                                xVar.i(i23);
                                                boolean h6 = xVar.h();
                                                boolean h10 = xVar.h();
                                                i13 = 3;
                                                xVar.i(3);
                                                xVar.i(3);
                                                this.m.e(h6, h10);
                                                z5 = true;
                                            }
                                        case 145:
                                            if (this.m.f7435c) {
                                                int c4 = f.c(xVar.i(2), xVar.i(2), xVar.i(2), xVar.i(2));
                                                int c10 = f.c(xVar.i(2), xVar.i(2), xVar.i(2), xVar.i(2));
                                                xVar.t(2);
                                                f.c(xVar.i(2), xVar.i(2), xVar.i(2), 0);
                                                this.m.f(c4, c10);
                                            } else {
                                                xVar.t(24);
                                            }
                                            z5 = true;
                                            i13 = 3;
                                            break;
                                        case 146:
                                            if (this.m.f7435c) {
                                                xVar.t(4);
                                                int i24 = xVar.i(4);
                                                xVar.t(2);
                                                xVar.i(6);
                                                f fVar2 = this.m;
                                                if (fVar2.u != i24) {
                                                    fVar2.a('\n');
                                                }
                                                fVar2.u = i24;
                                            } else {
                                                xVar.t(16);
                                            }
                                            z5 = true;
                                            i13 = 3;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        default:
                                            B.s(i16, "Invalid C1 command: ", "Cea708Decoder");
                                            z5 = true;
                                            break;
                                        case 151:
                                            if (this.m.f7435c) {
                                                int c11 = f.c(xVar.i(2), xVar.i(2), xVar.i(2), xVar.i(2));
                                                xVar.i(2);
                                                f.c(xVar.i(2), xVar.i(2), xVar.i(2), 0);
                                                xVar.h();
                                                xVar.h();
                                                xVar.i(2);
                                                xVar.i(2);
                                                int i25 = xVar.i(2);
                                                xVar.t(8);
                                                f fVar3 = this.m;
                                                fVar3.n = c11;
                                                fVar3.f7443k = i25;
                                            } else {
                                                xVar.t(32);
                                            }
                                            z5 = true;
                                            i13 = 3;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i26 = i16 - 152;
                                            f fVar4 = fVarArr[i26];
                                            xVar.t(i11);
                                            boolean h11 = xVar.h();
                                            xVar.t(i11);
                                            int i27 = xVar.i(i13);
                                            boolean h12 = xVar.h();
                                            int i28 = xVar.i(7);
                                            int i29 = xVar.i(8);
                                            int i30 = xVar.i(4);
                                            int i31 = xVar.i(4);
                                            xVar.t(i11);
                                            xVar.t(6);
                                            xVar.t(i11);
                                            int i32 = xVar.i(3);
                                            int i33 = xVar.i(3);
                                            ArrayList arrayList = fVar4.f7433a;
                                            fVar4.f7435c = true;
                                            fVar4.f7436d = h11;
                                            fVar4.f7437e = i27;
                                            fVar4.f7438f = h12;
                                            fVar4.f7439g = i28;
                                            fVar4.f7440h = i29;
                                            fVar4.f7441i = i30;
                                            int i34 = i31 + 1;
                                            if (fVar4.f7442j != i34) {
                                                fVar4.f7442j = i34;
                                                while (true) {
                                                    if (arrayList.size() >= fVar4.f7442j || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (i32 != 0 && fVar4.f7444l != i32) {
                                                fVar4.f7444l = i32;
                                                int i35 = i32 - 1;
                                                int i36 = f.f7424B[i35];
                                                boolean z10 = f.f7423A[i35];
                                                int i37 = f.f7431y[i35];
                                                int i38 = f.f7432z[i35];
                                                int i39 = f.f7430x[i35];
                                                fVar4.n = i36;
                                                fVar4.f7443k = i39;
                                            }
                                            if (i33 != 0 && fVar4.m != i33) {
                                                fVar4.m = i33;
                                                int i40 = i33 - 1;
                                                int i41 = f.f7426D[i40];
                                                int i42 = f.f7425C[i40];
                                                fVar4.e(false, false);
                                                fVar4.f(f.f7428v, f.f7427E[i40]);
                                            }
                                            if (this.f7462q != i26) {
                                                this.f7462q = i26;
                                                this.m = fVarArr[i26];
                                            }
                                            z5 = true;
                                            i13 = 3;
                                            break;
                                    }
                                } else {
                                    z5 = true;
                                    if (i16 <= 255) {
                                        this.m.a((char) (i16 & 255));
                                    } else {
                                        B.s(i16, "Invalid base command: ", "Cea708Decoder");
                                        i10 = 2;
                                        c2 = 7;
                                    }
                                }
                                z6 = z5;
                                i10 = 2;
                                c2 = 7;
                            }
                            c2 = 7;
                        } else {
                            int i43 = xVar.i(8);
                            if (i43 <= 31) {
                                c2 = 7;
                                if (i43 > 7) {
                                    if (i43 <= 15) {
                                        xVar.t(8);
                                    } else if (i43 <= 23) {
                                        xVar.t(16);
                                    } else if (i43 <= 31) {
                                        xVar.t(24);
                                    }
                                }
                            } else {
                                c2 = 7;
                                if (i43 <= 127) {
                                    if (i43 == 32) {
                                        this.m.a(' ');
                                    } else if (i43 == 33) {
                                        this.m.a((char) 160);
                                    } else if (i43 == 37) {
                                        this.m.a((char) 8230);
                                    } else if (i43 == 42) {
                                        this.m.a((char) 352);
                                    } else if (i43 == 44) {
                                        this.m.a((char) 338);
                                    } else if (i43 == 63) {
                                        this.m.a((char) 376);
                                    } else if (i43 == 57) {
                                        this.m.a((char) 8482);
                                    } else if (i43 == 58) {
                                        this.m.a((char) 353);
                                    } else if (i43 == 60) {
                                        this.m.a((char) 339);
                                    } else if (i43 != 61) {
                                        switch (i43) {
                                            case 48:
                                                this.m.a((char) 9608);
                                                break;
                                            case 49:
                                                this.m.a((char) 8216);
                                                break;
                                            case 50:
                                                this.m.a((char) 8217);
                                                break;
                                            case 51:
                                                this.m.a((char) 8220);
                                                break;
                                            case 52:
                                                this.m.a((char) 8221);
                                                break;
                                            case 53:
                                                this.m.a((char) 8226);
                                                break;
                                            default:
                                                switch (i43) {
                                                    case 118:
                                                        this.m.a((char) 8539);
                                                        break;
                                                    case 119:
                                                        this.m.a((char) 8540);
                                                        break;
                                                    case 120:
                                                        this.m.a((char) 8541);
                                                        break;
                                                    case 121:
                                                        this.m.a((char) 8542);
                                                        break;
                                                    case 122:
                                                        this.m.a((char) 9474);
                                                        break;
                                                    case 123:
                                                        this.m.a((char) 9488);
                                                        break;
                                                    case 124:
                                                        this.m.a((char) 9492);
                                                        break;
                                                    case 125:
                                                        this.m.a((char) 9472);
                                                        break;
                                                    case 126:
                                                        this.m.a((char) 9496);
                                                        break;
                                                    case 127:
                                                        this.m.a((char) 9484);
                                                        break;
                                                    default:
                                                        B.s(i43, "Invalid G2 character: ", "Cea708Decoder");
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.m.a((char) 8480);
                                    }
                                    i10 = 2;
                                    z6 = true;
                                } else if (i43 > 159) {
                                    i10 = 2;
                                    if (i43 <= 255) {
                                        if (i43 == 160) {
                                            this.m.a((char) 13252);
                                        } else {
                                            B.s(i43, "Invalid G3 character: ", "Cea708Decoder");
                                            this.m.a('_');
                                        }
                                        z6 = true;
                                    } else {
                                        B.s(i43, "Invalid extended command: ", "Cea708Decoder");
                                    }
                                } else if (i43 <= 135) {
                                    xVar.t(32);
                                } else if (i43 <= 143) {
                                    xVar.t(40);
                                } else if (i43 <= 159) {
                                    i10 = 2;
                                    xVar.t(2);
                                    xVar.t(xVar.i(6) * 8);
                                }
                            }
                            i10 = 2;
                        }
                        i11 = i10;
                    }
                }
            }
        }
        if (z6) {
            this.n = k();
        }
        this.f7461p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List k() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I3.h.k():java.util.List");
    }

    public final void l() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f7459l[i10].d();
        }
    }
}

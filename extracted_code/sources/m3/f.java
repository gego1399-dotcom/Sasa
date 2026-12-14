package m3;

import A.B;
import C2.AbstractC0209b;
import C2.P;
import C2.y;
import hd.F;
import hd.J;
import hd.l0;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class f implements InterfaceC4208a {

    /* renamed from: a, reason: collision with root package name */
    public final J f51633a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51634b;

    public f(int i10, l0 l0Var) {
        this.f51634b = i10;
        this.f51633a = l0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static f b(int i10, y yVar) {
        InterfaceC4208a gVar;
        String str;
        int i11 = 4;
        Vb.c.i(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i12 = yVar.f2401c;
        int i13 = -2;
        int i14 = 0;
        while (yVar.a() > 8) {
            int o3 = yVar.o();
            int o10 = yVar.f2400b + yVar.o();
            yVar.L(o10);
            if (o3 != 1414744396) {
                d dVar = null;
                switch (o3) {
                    case 1718776947:
                        if (i13 == 2) {
                            yVar.N(i11);
                            int o11 = yVar.o();
                            int o12 = yVar.o();
                            yVar.N(i11);
                            int o13 = yVar.o();
                            switch (o13) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                C5387m c5387m = new C5387m();
                                c5387m.f58932t = o11;
                                c5387m.u = o12;
                                c5387m.m = E.p(str);
                                gVar = new g(new androidx.media3.common.b(c5387m));
                                break;
                            } else {
                                B.s(o13, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                gVar = dVar;
                                break;
                            }
                        } else {
                            if (i13 == 1) {
                                int s6 = yVar.s();
                                String str2 = s6 != 1 ? s6 != 85 ? s6 != 255 ? s6 != 8192 ? s6 != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int s10 = yVar.s();
                                    int o14 = yVar.o();
                                    yVar.N(6);
                                    int s11 = yVar.s();
                                    String str3 = P.f2293a;
                                    int E10 = P.E(s11, ByteOrder.LITTLE_ENDIAN);
                                    int s12 = yVar.a() > 0 ? yVar.s() : 0;
                                    C5387m c5387m2 = new C5387m();
                                    c5387m2.m = E.p(str2);
                                    c5387m2.f58905E = s10;
                                    c5387m2.f58906F = o14;
                                    if (str2.equals("audio/raw") && E10 != 0) {
                                        c5387m2.f58907G = E10;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && s12 > 0) {
                                        byte[] bArr = new byte[s12];
                                        yVar.k(0, s12, bArr);
                                        c5387m2.f58928p = J.H(bArr);
                                    }
                                    gVar = new g(new androidx.media3.common.b(c5387m2));
                                    break;
                                } else {
                                    B.s(s6, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                AbstractC0209b.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + P.H(i13));
                            }
                            gVar = dVar;
                        }
                    case 1751742049:
                        int o15 = yVar.o();
                        yVar.N(8);
                        int o16 = yVar.o();
                        int o17 = yVar.o();
                        yVar.N(i11);
                        yVar.o();
                        yVar.N(12);
                        gVar = new c(o15, o16, o17);
                        break;
                    case 1752331379:
                        int o18 = yVar.o();
                        yVar.N(12);
                        yVar.o();
                        int o19 = yVar.o();
                        int o20 = yVar.o();
                        yVar.N(i11);
                        int o21 = yVar.o();
                        int o22 = yVar.o();
                        yVar.N(i11);
                        dVar = new d(o18, o19, o20, o21, o22, yVar.o());
                        gVar = dVar;
                        break;
                    case 1852994675:
                        gVar = new h(yVar.x(yVar.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        gVar = dVar;
                        break;
                }
            } else {
                gVar = b(yVar.o(), yVar);
            }
            if (gVar != null) {
                if (gVar.getType() == 1752331379) {
                    i13 = ((d) gVar).b();
                }
                int i15 = i14 + 1;
                int f6 = hd.B.f(objArr.length, i15);
                if (f6 > objArr.length) {
                    objArr = Arrays.copyOf(objArr, f6);
                }
                objArr[i14] = gVar;
                i14 = i15;
            }
            yVar.M(o10);
            yVar.L(i12);
            i11 = 4;
        }
        return new f(i10, J.y(i14, objArr));
    }

    public final InterfaceC4208a a(Class cls) {
        F listIterator = this.f51633a.listIterator(0);
        while (listIterator.hasNext()) {
            InterfaceC4208a interfaceC4208a = (InterfaceC4208a) listIterator.next();
            if (interfaceC4208a.getClass() == cls) {
                return interfaceC4208a;
            }
        }
        return null;
    }

    @Override // m3.InterfaceC4208a
    public final int getType() {
        return this.f51634b;
    }
}

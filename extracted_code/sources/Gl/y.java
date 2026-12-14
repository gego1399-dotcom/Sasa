package Gl;

import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1020k;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y extends G {

    /* renamed from: e, reason: collision with root package name */
    public static final w f5998e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f5999f;

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f6000g;

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f6001h;

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f6002i;

    /* renamed from: a, reason: collision with root package name */
    public final C1022m f6003a;

    /* renamed from: b, reason: collision with root package name */
    public final List f6004b;

    /* renamed from: c, reason: collision with root package name */
    public final w f6005c;

    /* renamed from: d, reason: collision with root package name */
    public long f6006d;

    static {
        Pattern pattern = w.f5991d;
        f5998e = androidx.room.I.f1("multipart/mixed");
        androidx.room.I.f1("multipart/alternative");
        androidx.room.I.f1("multipart/digest");
        androidx.room.I.f1("multipart/parallel");
        f5999f = androidx.room.I.f1("multipart/form-data");
        f6000g = new byte[]{58, 32};
        f6001h = new byte[]{13, 10};
        f6002i = new byte[]{45, 45};
    }

    public y(C1022m boundaryByteString, w type, List list) {
        Intrinsics.d(boundaryByteString, "boundaryByteString");
        Intrinsics.d(type, "type");
        this.f6003a = boundaryByteString;
        this.f6004b = list;
        Pattern pattern = w.f5991d;
        this.f6005c = androidx.room.I.f1(type + "; boundary=" + boundaryByteString.s());
        this.f6006d = -1L;
    }

    @Override // Gl.G
    public final long a() {
        long j10 = this.f6006d;
        if (j10 != -1) {
            return j10;
        }
        long d7 = d(null, true);
        this.f6006d = d7;
        return d7;
    }

    @Override // Gl.G
    public final w b() {
        return this.f6005c;
    }

    @Override // Gl.G
    public final void c(InterfaceC1020k interfaceC1020k) {
        d(interfaceC1020k, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(InterfaceC1020k interfaceC1020k, boolean z5) {
        C1019j c1019j;
        InterfaceC1020k interfaceC1020k2;
        if (z5) {
            interfaceC1020k2 = new C1019j();
            c1019j = interfaceC1020k2;
        } else {
            c1019j = 0;
            interfaceC1020k2 = interfaceC1020k;
        }
        List list = this.f6004b;
        int size = list.size();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            C1022m c1022m = this.f6003a;
            byte[] bArr = f6002i;
            byte[] bArr2 = f6001h;
            if (i10 >= size) {
                Intrinsics.checkNotNull(interfaceC1020k2);
                interfaceC1020k2.write(bArr);
                interfaceC1020k2.Z1(c1022m);
                interfaceC1020k2.write(bArr);
                interfaceC1020k2.write(bArr2);
                if (!z5) {
                    return j10;
                }
                Intrinsics.checkNotNull(c1019j);
                long j11 = j10 + c1019j.f17162b;
                c1019j.a();
                return j11;
            }
            x xVar = (x) list.get(i10);
            r rVar = xVar.f5996a;
            G g8 = xVar.f5997b;
            Intrinsics.checkNotNull(interfaceC1020k2);
            interfaceC1020k2.write(bArr);
            interfaceC1020k2.Z1(c1022m);
            interfaceC1020k2.write(bArr2);
            int size2 = rVar.size();
            for (int i11 = 0; i11 < size2; i11++) {
                interfaceC1020k2.m0(rVar.n(i11)).write(f6000g).m0(rVar.t(i11)).write(bArr2);
            }
            w b7 = g8.b();
            if (b7 != null) {
                interfaceC1020k2.m0("Content-Type: ").m0(b7.f5993a).write(bArr2);
            }
            long a2 = g8.a();
            if (a2 != -1) {
                interfaceC1020k2.m0("Content-Length: ").Q0(a2).write(bArr2);
            } else if (z5) {
                Intrinsics.checkNotNull(c1019j);
                c1019j.a();
                return -1L;
            }
            interfaceC1020k2.write(bArr2);
            if (z5) {
                j10 += a2;
            } else {
                g8.c(interfaceC1020k2);
            }
            interfaceC1020k2.write(bArr2);
            i10++;
        }
    }
}

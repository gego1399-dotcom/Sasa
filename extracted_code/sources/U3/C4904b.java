package u3;

import C2.x;
import C2.y;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import r2.AbstractC4687a;
import t3.C4849a;
import v3.C5018a;
import z2.D;

/* renamed from: u3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4904b extends AbstractC4687a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f55382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4904b(int i10) {
        super(1);
        this.f55382b = i10;
    }

    public static C5018a h(y yVar) {
        String u = yVar.u();
        u.getClass();
        String u6 = yVar.u();
        u6.getClass();
        return new C5018a(u, u6, yVar.t(), yVar.t(), Arrays.copyOfRange(yVar.f2399a, yVar.f2400b, yVar.f2401c));
    }

    @Override // r2.AbstractC4687a
    public final D d(C4849a c4849a, ByteBuffer byteBuffer) {
        switch (this.f55382b) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                x xVar = new x(byteBuffer.limit(), byteBuffer.array());
                int i10 = 12;
                xVar.t(12);
                int f6 = (xVar.f() + xVar.i(12)) - 4;
                xVar.t(44);
                xVar.u(xVar.i(12));
                xVar.t(16);
                ArrayList arrayList = new ArrayList();
                while (xVar.f() < f6) {
                    xVar.t(48);
                    int i11 = xVar.i(8);
                    xVar.t(4);
                    int f10 = xVar.f() + xVar.i(i10);
                    String str = null;
                    String str2 = null;
                    while (xVar.f() < f10) {
                        int i12 = xVar.i(8);
                        int i13 = xVar.i(8);
                        int f11 = xVar.f() + i13;
                        if (i12 == 2) {
                            int i14 = xVar.i(16);
                            xVar.t(8);
                            if (i14 == 3) {
                                while (xVar.f() < f11) {
                                    int i15 = xVar.i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[i15];
                                    xVar.l(i15, bArr);
                                    String str3 = new String(bArr, charset);
                                    int i16 = xVar.i(8);
                                    for (int i17 = 0; i17 < i16; i17++) {
                                        xVar.u(xVar.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i12 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[i13];
                            xVar.l(i13, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        xVar.q(f11 * 8);
                    }
                    xVar.q(f10 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new C4903a(i11, str.concat(str2)));
                    }
                    i10 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new D(arrayList);
            default:
                return new D(h(new y(byteBuffer.limit(), byteBuffer.array())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4904b(boolean z5) {
        super(1);
        this.f55382b = 1;
    }
}

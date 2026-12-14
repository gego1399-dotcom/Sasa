package P2;

import androidx.media3.common.DrmInitData;
import c3.d0;
import java.util.Map;
import y3.C5304n;
import z2.C5387m;
import z2.D;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class p extends d0 {

    /* renamed from: H, reason: collision with root package name */
    public final Map f12136H;

    /* renamed from: I, reason: collision with root package name */
    public DrmInitData f12137I;

    public p(g3.b bVar, O2.i iVar, O2.e eVar, Map map) {
        super(bVar, iVar, eVar);
        this.f12136H = map;
    }

    @Override // c3.d0
    public final androidx.media3.common.b p(androidx.media3.common.b bVar) {
        DrmInitData drmInitData;
        DrmInitData drmInitData2 = this.f12137I;
        if (drmInitData2 == null) {
            drmInitData2 = bVar.f21812r;
        }
        if (drmInitData2 != null && (drmInitData = (DrmInitData) this.f12136H.get(drmInitData2.f21771c)) != null) {
            drmInitData2 = drmInitData;
        }
        D d7 = bVar.f21808l;
        D d8 = null;
        if (d7 != null) {
            InterfaceC5374C[] interfaceC5374CArr = d7.f58760a;
            int length = interfaceC5374CArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                }
                InterfaceC5374C interfaceC5374C = interfaceC5374CArr[i11];
                if ((interfaceC5374C instanceof C5304n) && "com.apple.streaming.transportStreamTimestamp".equals(((C5304n) interfaceC5374C).f58234b)) {
                    break;
                }
                i11++;
            }
            if (i11 != -1) {
                if (length != 1) {
                    InterfaceC5374C[] interfaceC5374CArr2 = new InterfaceC5374C[length - 1];
                    while (i10 < length) {
                        if (i10 != i11) {
                            interfaceC5374CArr2[i10 < i11 ? i10 : i10 - 1] = interfaceC5374CArr[i10];
                        }
                        i10++;
                    }
                    d8 = new D(interfaceC5374CArr2);
                }
            }
            if (drmInitData2 == bVar.f21812r || d7 != bVar.f21808l) {
                C5387m a2 = bVar.a();
                a2.f58929q = drmInitData2;
                a2.f58925k = d7;
                bVar = new androidx.media3.common.b(a2);
            }
            return super.p(bVar);
        }
        d7 = d8;
        if (drmInitData2 == bVar.f21812r) {
        }
        C5387m a22 = bVar.a();
        a22.f58929q = drmInitData2;
        a22.f58925k = d7;
        bVar = new androidx.media3.common.b(a22);
        return super.p(bVar);
    }
}

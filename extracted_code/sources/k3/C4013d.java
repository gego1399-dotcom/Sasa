package k3;

import C2.AbstractC0211d;
import java.util.ArrayList;

/* renamed from: k3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4013d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f50433a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50434b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50435c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50436d;

    /* renamed from: e, reason: collision with root package name */
    public final int f50437e;

    /* renamed from: f, reason: collision with root package name */
    public final int f50438f;

    /* renamed from: g, reason: collision with root package name */
    public final int f50439g;

    /* renamed from: h, reason: collision with root package name */
    public final int f50440h;

    /* renamed from: i, reason: collision with root package name */
    public final int f50441i;

    /* renamed from: j, reason: collision with root package name */
    public final int f50442j;

    /* renamed from: k, reason: collision with root package name */
    public final float f50443k;

    /* renamed from: l, reason: collision with root package name */
    public final String f50444l;

    public C4013d(ArrayList arrayList, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f6, String str) {
        this.f50433a = arrayList;
        this.f50434b = i10;
        this.f50435c = i11;
        this.f50436d = i12;
        this.f50437e = i13;
        this.f50438f = i14;
        this.f50439g = i15;
        this.f50440h = i16;
        this.f50441i = i17;
        this.f50442j = i18;
        this.f50443k = f6;
        this.f50444l = str;
    }

    public static C4013d a(C2.y yVar) {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f6;
        int i16;
        int i17;
        try {
            yVar.N(4);
            int z5 = (yVar.z() & 3) + 1;
            if (z5 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int z6 = yVar.z() & 31;
            for (int i18 = 0; i18 < z6; i18++) {
                int G5 = yVar.G();
                int i19 = yVar.f2400b;
                yVar.N(G5);
                byte[] bArr = yVar.f2399a;
                byte[] bArr2 = new byte[G5 + 4];
                System.arraycopy(AbstractC0211d.f2328a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i19, bArr2, 4, G5);
                arrayList.add(bArr2);
            }
            int z10 = yVar.z();
            for (int i20 = 0; i20 < z10; i20++) {
                int G10 = yVar.G();
                int i21 = yVar.f2400b;
                yVar.N(G10);
                byte[] bArr3 = yVar.f2399a;
                byte[] bArr4 = new byte[G10 + 4];
                System.arraycopy(AbstractC0211d.f2328a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i21, bArr4, 4, G10);
                arrayList.add(bArr4);
            }
            if (z6 > 0) {
                D2.q k10 = D2.r.k(4, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i22 = k10.f3213e;
                int i23 = k10.f3214f;
                int i24 = k10.f3216h + 8;
                int i25 = k10.f3217i + 8;
                int i26 = k10.f3222p;
                int i27 = k10.f3223q;
                int i28 = k10.f3224r;
                int i29 = k10.f3225s;
                float f10 = k10.f3215g;
                str = AbstractC0211d.a(k10.f3209a, k10.f3210b, k10.f3211c);
                i13 = i27;
                i14 = i28;
                i15 = i29;
                f6 = f10;
                i11 = i23;
                i12 = i24;
                i16 = i25;
                i17 = i26;
                i10 = i22;
            } else {
                str = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f6 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C4013d(arrayList, z5, i10, i11, i12, i16, i17, i13, i14, i15, f6, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw z2.F.a(e10, "Error parsing AVC config");
        }
    }
}

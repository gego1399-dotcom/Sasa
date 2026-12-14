package x1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f57352a;

    /* renamed from: e, reason: collision with root package name */
    public float f57356e;

    /* renamed from: l, reason: collision with root package name */
    public int f57363l;

    /* renamed from: b, reason: collision with root package name */
    public int f57353b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f57354c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f57355d = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f57357f = false;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f57358g = new float[9];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f57359h = new float[9];

    /* renamed from: i, reason: collision with root package name */
    public c[] f57360i = new c[16];

    /* renamed from: j, reason: collision with root package name */
    public int f57361j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f57362k = 0;

    public h(int i10) {
        this.f57363l = i10;
    }

    public final void a(c cVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f57361j;
            if (i10 >= i11) {
                c[] cVarArr = this.f57360i;
                if (i11 >= cVarArr.length) {
                    this.f57360i = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.f57360i;
                int i12 = this.f57361j;
                cVarArr2[i12] = cVar;
                this.f57361j = i12 + 1;
                return;
            }
            if (this.f57360i[i10] == cVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void b(c cVar) {
        int i10 = this.f57361j;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f57360i[i11] == cVar) {
                while (i11 < i10 - 1) {
                    c[] cVarArr = this.f57360i;
                    int i12 = i11 + 1;
                    cVarArr[i11] = cVarArr[i12];
                    i11 = i12;
                }
                this.f57361j--;
                return;
            }
            i11++;
        }
    }

    public final void c() {
        this.f57363l = 5;
        this.f57355d = 0;
        this.f57353b = -1;
        this.f57354c = -1;
        this.f57356e = BitmapDescriptorFactory.HUE_RED;
        this.f57357f = false;
        int i10 = this.f57361j;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f57360i[i11] = null;
        }
        this.f57361j = 0;
        this.f57362k = 0;
        this.f57352a = false;
        Arrays.fill(this.f57359h, BitmapDescriptorFactory.HUE_RED);
    }

    public final void d(c cVar) {
        int i10 = this.f57361j;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f57360i[i11].h(cVar, false);
        }
        this.f57361j = 0;
    }

    public final String toString() {
        return "" + this.f57353b;
    }
}

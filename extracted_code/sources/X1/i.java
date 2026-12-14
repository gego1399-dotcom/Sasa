package x1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2959j;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class i implements b {

    /* renamed from: a, reason: collision with root package name */
    public int f57364a = 16;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f57365b = new int[16];

    /* renamed from: c, reason: collision with root package name */
    public int[] f57366c = new int[16];

    /* renamed from: d, reason: collision with root package name */
    public int[] f57367d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    public float[] f57368e = new float[16];

    /* renamed from: f, reason: collision with root package name */
    public int[] f57369f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    public int[] f57370g = new int[16];

    /* renamed from: h, reason: collision with root package name */
    public int f57371h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f57372i = -1;

    /* renamed from: j, reason: collision with root package name */
    public final d f57373j;

    /* renamed from: k, reason: collision with root package name */
    public final C2959j f57374k;

    public i(d dVar, C2959j c2959j) {
        this.f57373j = dVar;
        this.f57374k = c2959j;
        clear();
    }

    @Override // x1.b
    public final boolean a(h hVar) {
        return n(hVar) != -1;
    }

    @Override // x1.b
    public final h b(int i10) {
        int i11 = this.f57371h;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f57372i;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return ((h[]) this.f57374k.f42405d)[this.f57367d[i12]];
            }
            i12 = this.f57370g[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // x1.b
    public final void c() {
        int i10 = this.f57371h;
        int i11 = this.f57372i;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f57368e;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f57370g[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // x1.b
    public final void clear() {
        int i10 = this.f57371h;
        for (int i11 = 0; i11 < i10; i11++) {
            h b7 = b(i11);
            if (b7 != null) {
                b7.b(this.f57373j);
            }
        }
        for (int i12 = 0; i12 < this.f57364a; i12++) {
            this.f57367d[i12] = -1;
            this.f57366c[i12] = -1;
        }
        for (int i13 = 0; i13 < 16; i13++) {
            this.f57365b[i13] = -1;
        }
        this.f57371h = 0;
        this.f57372i = -1;
    }

    @Override // x1.b
    public final float d(h hVar) {
        int n = n(hVar);
        return n != -1 ? this.f57368e[n] : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // x1.b
    public final int e() {
        return this.f57371h;
    }

    @Override // x1.b
    public final float f(c cVar, boolean z5) {
        float d7 = d(cVar.f57327a);
        j(cVar.f57327a, z5);
        i iVar = (i) cVar.f57330d;
        int i10 = iVar.f57371h;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = iVar.f57367d[i12];
            if (i13 != -1) {
                h(((h[]) this.f57374k.f42405d)[i13], iVar.f57368e[i12] * d7, z5);
                i11++;
            }
            i12++;
        }
        return d7;
    }

    @Override // x1.b
    public final float g(int i10) {
        int i11 = this.f57371h;
        int i12 = this.f57372i;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f57368e[i12];
            }
            i12 = this.f57370g[i12];
            if (i12 == -1) {
                return BitmapDescriptorFactory.HUE_RED;
            }
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // x1.b
    public final void h(h hVar, float f6, boolean z5) {
        if (f6 <= -0.001f || f6 >= 0.001f) {
            int n = n(hVar);
            if (n == -1) {
                i(hVar, f6);
                return;
            }
            float[] fArr = this.f57368e;
            float f10 = fArr[n] + f6;
            fArr[n] = f10;
            if (f10 <= -0.001f || f10 >= 0.001f) {
                return;
            }
            fArr[n] = 0.0f;
            j(hVar, z5);
        }
    }

    @Override // x1.b
    public final void i(h hVar, float f6) {
        if (f6 > -0.001f && f6 < 0.001f) {
            j(hVar, true);
            return;
        }
        int i10 = 0;
        if (this.f57371h == 0) {
            m(0, hVar, f6);
            l(hVar, 0);
            this.f57372i = 0;
            return;
        }
        int n = n(hVar);
        if (n != -1) {
            this.f57368e[n] = f6;
            return;
        }
        int i11 = this.f57371h + 1;
        int i12 = this.f57364a;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            this.f57367d = Arrays.copyOf(this.f57367d, i13);
            this.f57368e = Arrays.copyOf(this.f57368e, i13);
            this.f57369f = Arrays.copyOf(this.f57369f, i13);
            this.f57370g = Arrays.copyOf(this.f57370g, i13);
            this.f57366c = Arrays.copyOf(this.f57366c, i13);
            for (int i14 = this.f57364a; i14 < i13; i14++) {
                this.f57367d[i14] = -1;
                this.f57366c[i14] = -1;
            }
            this.f57364a = i13;
        }
        int i15 = this.f57371h;
        int i16 = this.f57372i;
        int i17 = -1;
        for (int i18 = 0; i18 < i15; i18++) {
            int i19 = this.f57367d[i16];
            int i20 = hVar.f57353b;
            if (i19 == i20) {
                this.f57368e[i16] = f6;
                return;
            }
            if (i19 < i20) {
                i17 = i16;
            }
            i16 = this.f57370g[i16];
            if (i16 == -1) {
                break;
            }
        }
        while (true) {
            if (i10 >= this.f57364a) {
                i10 = -1;
                break;
            } else if (this.f57367d[i10] == -1) {
                break;
            } else {
                i10++;
            }
        }
        m(i10, hVar, f6);
        if (i17 != -1) {
            this.f57369f[i10] = i17;
            int[] iArr = this.f57370g;
            iArr[i10] = iArr[i17];
            iArr[i17] = i10;
        } else {
            this.f57369f[i10] = -1;
            if (this.f57371h > 0) {
                this.f57370g[i10] = this.f57372i;
                this.f57372i = i10;
            } else {
                this.f57370g[i10] = -1;
            }
        }
        int i21 = this.f57370g[i10];
        if (i21 != -1) {
            this.f57369f[i21] = i10;
        }
        l(hVar, i10);
    }

    @Override // x1.b
    public final float j(h hVar, boolean z5) {
        int[] iArr;
        int i10;
        int n = n(hVar);
        if (n == -1) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        int i11 = hVar.f57353b;
        int i12 = i11 % 16;
        int[] iArr2 = this.f57365b;
        int i13 = iArr2[i12];
        if (i13 != -1) {
            if (this.f57367d[i13] == i11) {
                int[] iArr3 = this.f57366c;
                iArr2[i12] = iArr3[i13];
                iArr3[i13] = -1;
            } else {
                while (true) {
                    iArr = this.f57366c;
                    i10 = iArr[i13];
                    if (i10 == -1 || this.f57367d[i10] == i11) {
                        break;
                    }
                    i13 = i10;
                }
                if (i10 != -1 && this.f57367d[i10] == i11) {
                    iArr[i13] = iArr[i10];
                    iArr[i10] = -1;
                }
            }
        }
        float f6 = this.f57368e[n];
        if (this.f57372i == n) {
            this.f57372i = this.f57370g[n];
        }
        this.f57367d[n] = -1;
        int[] iArr4 = this.f57369f;
        int i14 = iArr4[n];
        if (i14 != -1) {
            int[] iArr5 = this.f57370g;
            iArr5[i14] = iArr5[n];
        }
        int i15 = this.f57370g[n];
        if (i15 != -1) {
            iArr4[i15] = iArr4[n];
        }
        this.f57371h--;
        hVar.f57362k--;
        if (z5) {
            hVar.b(this.f57373j);
        }
        return f6;
    }

    @Override // x1.b
    public final void k(float f6) {
        int i10 = this.f57371h;
        int i11 = this.f57372i;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f57368e;
            fArr[i11] = fArr[i11] / f6;
            i11 = this.f57370g[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public final void l(h hVar, int i10) {
        int[] iArr;
        int i11 = hVar.f57353b % 16;
        int[] iArr2 = this.f57365b;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f57366c;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f57366c[i10] = -1;
    }

    public final void m(int i10, h hVar, float f6) {
        this.f57367d[i10] = hVar.f57353b;
        this.f57368e[i10] = f6;
        this.f57369f[i10] = -1;
        this.f57370g[i10] = -1;
        hVar.a(this.f57373j);
        hVar.f57362k++;
        this.f57371h++;
    }

    public final int n(h hVar) {
        if (this.f57371h == 0) {
            return -1;
        }
        int i10 = hVar.f57353b;
        int i11 = this.f57365b[i10 % 16];
        if (i11 == -1) {
            return -1;
        }
        if (this.f57367d[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f57366c[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f57367d[i11] != i10);
        if (i11 != -1 && this.f57367d[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public final String toString() {
        String h6;
        String h10;
        String str = hashCode() + " { ";
        int i10 = this.f57371h;
        for (int i11 = 0; i11 < i10; i11++) {
            h b7 = b(i11);
            if (b7 != null) {
                String str2 = str + b7 + " = " + g(i11) + " ";
                int n = n(b7);
                String h11 = j0.f.h(str2, "[p: ");
                int i12 = this.f57369f[n];
                C2959j c2959j = this.f57374k;
                if (i12 != -1) {
                    StringBuilder m = j0.f.m(h11);
                    m.append(((h[]) c2959j.f42405d)[this.f57367d[this.f57369f[n]]]);
                    h6 = m.toString();
                } else {
                    h6 = j0.f.h(h11, "none");
                }
                String h12 = j0.f.h(h6, ", n: ");
                if (this.f57370g[n] != -1) {
                    StringBuilder m6 = j0.f.m(h12);
                    m6.append(((h[]) c2959j.f42405d)[this.f57367d[this.f57370g[n]]]);
                    h10 = m6.toString();
                } else {
                    h10 = j0.f.h(h12, "none");
                }
                str = j0.f.h(h10, "]");
            }
        }
        return j0.f.h(str, " }");
    }
}

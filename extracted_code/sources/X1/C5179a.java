package x1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2959j;
import java.util.Arrays;

/* renamed from: x1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5179a implements b {

    /* renamed from: b, reason: collision with root package name */
    public final c f57318b;

    /* renamed from: c, reason: collision with root package name */
    public final C2959j f57319c;

    /* renamed from: a, reason: collision with root package name */
    public int f57317a = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f57320d = 8;

    /* renamed from: e, reason: collision with root package name */
    public int[] f57321e = new int[8];

    /* renamed from: f, reason: collision with root package name */
    public int[] f57322f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    public float[] f57323g = new float[8];

    /* renamed from: h, reason: collision with root package name */
    public int f57324h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f57325i = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f57326j = false;

    public C5179a(c cVar, C2959j c2959j) {
        this.f57318b = cVar;
        this.f57319c = c2959j;
    }

    @Override // x1.b
    public final boolean a(h hVar) {
        int i10 = this.f57324h;
        if (i10 != -1) {
            for (int i11 = 0; i10 != -1 && i11 < this.f57317a; i11++) {
                if (this.f57321e[i10] == hVar.f57353b) {
                    return true;
                }
                i10 = this.f57322f[i10];
            }
        }
        return false;
    }

    @Override // x1.b
    public final h b(int i10) {
        int i11 = this.f57324h;
        for (int i12 = 0; i11 != -1 && i12 < this.f57317a; i12++) {
            if (i12 == i10) {
                return ((h[]) this.f57319c.f42405d)[this.f57321e[i11]];
            }
            i11 = this.f57322f[i11];
        }
        return null;
    }

    @Override // x1.b
    public final void c() {
        int i10 = this.f57324h;
        for (int i11 = 0; i10 != -1 && i11 < this.f57317a; i11++) {
            float[] fArr = this.f57323g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f57322f[i10];
        }
    }

    @Override // x1.b
    public final void clear() {
        int i10 = this.f57324h;
        for (int i11 = 0; i10 != -1 && i11 < this.f57317a; i11++) {
            h hVar = ((h[]) this.f57319c.f42405d)[this.f57321e[i10]];
            if (hVar != null) {
                hVar.b(this.f57318b);
            }
            i10 = this.f57322f[i10];
        }
        this.f57324h = -1;
        this.f57325i = -1;
        this.f57326j = false;
        this.f57317a = 0;
    }

    @Override // x1.b
    public final float d(h hVar) {
        int i10 = this.f57324h;
        for (int i11 = 0; i10 != -1 && i11 < this.f57317a; i11++) {
            if (this.f57321e[i10] == hVar.f57353b) {
                return this.f57323g[i10];
            }
            i10 = this.f57322f[i10];
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // x1.b
    public final int e() {
        return this.f57317a;
    }

    @Override // x1.b
    public final float f(c cVar, boolean z5) {
        float d7 = d(cVar.f57327a);
        j(cVar.f57327a, z5);
        b bVar = cVar.f57330d;
        int e10 = bVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            h b7 = bVar.b(i10);
            h(b7, bVar.d(b7) * d7, z5);
        }
        return d7;
    }

    @Override // x1.b
    public final float g(int i10) {
        int i11 = this.f57324h;
        for (int i12 = 0; i11 != -1 && i12 < this.f57317a; i12++) {
            if (i12 == i10) {
                return this.f57323g[i11];
            }
            i11 = this.f57322f[i11];
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // x1.b
    public final void h(h hVar, float f6, boolean z5) {
        if (f6 <= -0.001f || f6 >= 0.001f) {
            int i10 = this.f57324h;
            c cVar = this.f57318b;
            if (i10 == -1) {
                this.f57324h = 0;
                this.f57323g[0] = f6;
                this.f57321e[0] = hVar.f57353b;
                this.f57322f[0] = -1;
                hVar.f57362k++;
                hVar.a(cVar);
                this.f57317a++;
                if (this.f57326j) {
                    return;
                }
                int i11 = this.f57325i + 1;
                this.f57325i = i11;
                int[] iArr = this.f57321e;
                if (i11 >= iArr.length) {
                    this.f57326j = true;
                    this.f57325i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f57317a; i13++) {
                int i14 = this.f57321e[i10];
                int i15 = hVar.f57353b;
                if (i14 == i15) {
                    float[] fArr = this.f57323g;
                    float f10 = fArr[i10] + f6;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i10] = f10;
                    if (f10 == BitmapDescriptorFactory.HUE_RED) {
                        if (i10 == this.f57324h) {
                            this.f57324h = this.f57322f[i10];
                        } else {
                            int[] iArr2 = this.f57322f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z5) {
                            hVar.b(cVar);
                        }
                        if (this.f57326j) {
                            this.f57325i = i10;
                        }
                        hVar.f57362k--;
                        this.f57317a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f57322f[i10];
            }
            int i16 = this.f57325i;
            int i17 = i16 + 1;
            if (this.f57326j) {
                int[] iArr3 = this.f57321e;
                if (iArr3[i16] != -1) {
                    i16 = iArr3.length;
                }
            } else {
                i16 = i17;
            }
            int[] iArr4 = this.f57321e;
            if (i16 >= iArr4.length && this.f57317a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f57321e;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        i16 = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.f57321e;
            if (i16 >= iArr6.length) {
                i16 = iArr6.length;
                int i19 = this.f57320d * 2;
                this.f57320d = i19;
                this.f57326j = false;
                this.f57325i = i16 - 1;
                this.f57323g = Arrays.copyOf(this.f57323g, i19);
                this.f57321e = Arrays.copyOf(this.f57321e, this.f57320d);
                this.f57322f = Arrays.copyOf(this.f57322f, this.f57320d);
            }
            this.f57321e[i16] = hVar.f57353b;
            this.f57323g[i16] = f6;
            if (i12 != -1) {
                int[] iArr7 = this.f57322f;
                iArr7[i16] = iArr7[i12];
                iArr7[i12] = i16;
            } else {
                this.f57322f[i16] = this.f57324h;
                this.f57324h = i16;
            }
            hVar.f57362k++;
            hVar.a(cVar);
            this.f57317a++;
            if (!this.f57326j) {
                this.f57325i++;
            }
            int i20 = this.f57325i;
            int[] iArr8 = this.f57321e;
            if (i20 >= iArr8.length) {
                this.f57326j = true;
                this.f57325i = iArr8.length - 1;
            }
        }
    }

    @Override // x1.b
    public final void i(h hVar, float f6) {
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            j(hVar, true);
            return;
        }
        int i10 = this.f57324h;
        c cVar = this.f57318b;
        if (i10 == -1) {
            this.f57324h = 0;
            this.f57323g[0] = f6;
            this.f57321e[0] = hVar.f57353b;
            this.f57322f[0] = -1;
            hVar.f57362k++;
            hVar.a(cVar);
            this.f57317a++;
            if (this.f57326j) {
                return;
            }
            int i11 = this.f57325i + 1;
            this.f57325i = i11;
            int[] iArr = this.f57321e;
            if (i11 >= iArr.length) {
                this.f57326j = true;
                this.f57325i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f57317a; i13++) {
            int i14 = this.f57321e[i10];
            int i15 = hVar.f57353b;
            if (i14 == i15) {
                this.f57323g[i10] = f6;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f57322f[i10];
        }
        int i16 = this.f57325i;
        int i17 = i16 + 1;
        if (this.f57326j) {
            int[] iArr2 = this.f57321e;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f57321e;
        if (i16 >= iArr3.length && this.f57317a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f57321e;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.f57321e;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f57320d * 2;
            this.f57320d = i19;
            this.f57326j = false;
            this.f57325i = i16 - 1;
            this.f57323g = Arrays.copyOf(this.f57323g, i19);
            this.f57321e = Arrays.copyOf(this.f57321e, this.f57320d);
            this.f57322f = Arrays.copyOf(this.f57322f, this.f57320d);
        }
        this.f57321e[i16] = hVar.f57353b;
        this.f57323g[i16] = f6;
        if (i12 != -1) {
            int[] iArr6 = this.f57322f;
            iArr6[i16] = iArr6[i12];
            iArr6[i12] = i16;
        } else {
            this.f57322f[i16] = this.f57324h;
            this.f57324h = i16;
        }
        hVar.f57362k++;
        hVar.a(cVar);
        int i20 = this.f57317a + 1;
        this.f57317a = i20;
        if (!this.f57326j) {
            this.f57325i++;
        }
        int[] iArr7 = this.f57321e;
        if (i20 >= iArr7.length) {
            this.f57326j = true;
        }
        if (this.f57325i >= iArr7.length) {
            this.f57326j = true;
            this.f57325i = iArr7.length - 1;
        }
    }

    @Override // x1.b
    public final float j(h hVar, boolean z5) {
        int i10 = this.f57324h;
        if (i10 == -1) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f57317a) {
            if (this.f57321e[i10] == hVar.f57353b) {
                if (i10 == this.f57324h) {
                    this.f57324h = this.f57322f[i10];
                } else {
                    int[] iArr = this.f57322f;
                    iArr[i12] = iArr[i10];
                }
                if (z5) {
                    hVar.b(this.f57318b);
                }
                hVar.f57362k--;
                this.f57317a--;
                this.f57321e[i10] = -1;
                if (this.f57326j) {
                    this.f57325i = i10;
                }
                return this.f57323g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f57322f[i10];
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // x1.b
    public final void k(float f6) {
        int i10 = this.f57324h;
        for (int i11 = 0; i10 != -1 && i11 < this.f57317a; i11++) {
            float[] fArr = this.f57323g;
            fArr[i10] = fArr[i10] / f6;
            i10 = this.f57322f[i10];
        }
    }

    public final String toString() {
        int i10 = this.f57324h;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f57317a; i11++) {
            StringBuilder m = j0.f.m(j0.f.h(str, " -> "));
            m.append(this.f57323g[i10]);
            m.append(" : ");
            StringBuilder m6 = j0.f.m(m.toString());
            m6.append(((h[]) this.f57319c.f42405d)[this.f57321e[i10]]);
            str = m6.toString();
            i10 = this.f57322f[i10];
        }
        return str;
    }
}

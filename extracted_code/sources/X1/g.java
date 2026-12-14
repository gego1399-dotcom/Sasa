package x1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class g extends c {

    /* renamed from: f, reason: collision with root package name */
    public h[] f57348f;

    /* renamed from: g, reason: collision with root package name */
    public h[] f57349g;

    /* renamed from: h, reason: collision with root package name */
    public int f57350h;

    /* renamed from: i, reason: collision with root package name */
    public f f57351i;

    @Override // x1.c
    public final h d(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f57350h; i11++) {
            h[] hVarArr = this.f57348f;
            h hVar = hVarArr[i11];
            if (!zArr[hVar.f57353b]) {
                f fVar = this.f57351i;
                fVar.f57346a = hVar;
                int i12 = 8;
                if (i10 == -1) {
                    while (i12 >= 0) {
                        float f6 = fVar.f57346a.f57359h[i12];
                        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
                            if (f6 < BitmapDescriptorFactory.HUE_RED) {
                                i10 = i11;
                                break;
                            }
                            i12--;
                        }
                    }
                } else {
                    h hVar2 = hVarArr[i10];
                    while (true) {
                        if (i12 >= 0) {
                            float f10 = hVar2.f57359h[i12];
                            float f11 = fVar.f57346a.f57359h[i12];
                            if (f11 == f10) {
                                i12--;
                            } else if (f11 >= f10) {
                            }
                        }
                    }
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f57348f[i10];
    }

    @Override // x1.c
    public final void h(c cVar, boolean z5) {
        h hVar = cVar.f57327a;
        if (hVar == null) {
            return;
        }
        float[] fArr = hVar.f57359h;
        b bVar = cVar.f57330d;
        int e10 = bVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            h b7 = bVar.b(i10);
            float g8 = bVar.g(i10);
            f fVar = this.f57351i;
            fVar.f57346a = b7;
            if (b7.f57352a) {
                boolean z6 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = fVar.f57346a.f57359h;
                    float f6 = (fArr[i11] * g8) + fArr2[i11];
                    fArr2[i11] = f6;
                    if (Math.abs(f6) < 1.0E-4f) {
                        fVar.f57346a.f57359h[i11] = 0.0f;
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    fVar.f57347b.j(fVar.f57346a);
                }
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f10 = fArr[i12];
                    if (f10 != BitmapDescriptorFactory.HUE_RED) {
                        float f11 = f10 * g8;
                        if (Math.abs(f11) < 1.0E-4f) {
                            f11 = 0.0f;
                        }
                        fVar.f57346a.f57359h[i12] = f11;
                    } else {
                        fVar.f57346a.f57359h[i12] = 0.0f;
                    }
                }
                i(b7);
            }
            this.f57328b = (cVar.f57328b * g8) + this.f57328b;
        }
        j(hVar);
    }

    public final void i(h hVar) {
        int i10;
        int i11 = this.f57350h + 1;
        h[] hVarArr = this.f57348f;
        if (i11 > hVarArr.length) {
            h[] hVarArr2 = (h[]) Arrays.copyOf(hVarArr, hVarArr.length * 2);
            this.f57348f = hVarArr2;
            this.f57349g = (h[]) Arrays.copyOf(hVarArr2, hVarArr2.length * 2);
        }
        h[] hVarArr3 = this.f57348f;
        int i12 = this.f57350h;
        hVarArr3[i12] = hVar;
        int i13 = i12 + 1;
        this.f57350h = i13;
        if (i13 > 1 && hVarArr3[i12].f57353b > hVar.f57353b) {
            int i14 = 0;
            while (true) {
                i10 = this.f57350h;
                if (i14 >= i10) {
                    break;
                }
                this.f57349g[i14] = this.f57348f[i14];
                i14++;
            }
            Arrays.sort(this.f57349g, 0, i10, new C1.g(24));
            for (int i15 = 0; i15 < this.f57350h; i15++) {
                this.f57348f[i15] = this.f57349g[i15];
            }
        }
        hVar.f57352a = true;
        hVar.a(this);
    }

    public final void j(h hVar) {
        int i10 = 0;
        while (i10 < this.f57350h) {
            if (this.f57348f[i10] == hVar) {
                while (true) {
                    int i11 = this.f57350h;
                    if (i10 >= i11 - 1) {
                        this.f57350h = i11 - 1;
                        hVar.f57352a = false;
                        return;
                    } else {
                        h[] hVarArr = this.f57348f;
                        int i12 = i10 + 1;
                        hVarArr[i10] = hVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // x1.c
    public final String toString() {
        f fVar = this.f57351i;
        String str = " goal -> (" + this.f57328b + ") : ";
        for (int i10 = 0; i10 < this.f57350h; i10++) {
            fVar.f57346a = this.f57348f[i10];
            str = str + fVar + " ";
        }
        return str;
    }
}

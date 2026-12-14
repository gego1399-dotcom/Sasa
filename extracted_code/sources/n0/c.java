package N0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2957h;
import fe.C3304a;
import ge.k;
import java.util.ArrayList;
import java.util.Stack;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int f10471a;

    /* renamed from: b, reason: collision with root package name */
    public int f10472b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10473c;

    /* renamed from: d, reason: collision with root package name */
    public Object f10474d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f10475e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f10476f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f10477g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f10478h;

    public c(C3304a c3304a) {
        this.f10474d = null;
        this.f10475e = new Stack();
        this.f10471a = -1;
        this.f10473c = true;
        this.f10476f = new ArrayList();
        this.f10477g = new ArrayList();
        this.f10478h = c3304a;
    }

    public void a(float f6, long j10) {
        int i10 = (this.f10472b + 1) % 20;
        this.f10472b = i10;
        a[] aVarArr = (a[]) this.f10475e;
        a aVar = aVarArr[i10];
        if (aVar != null) {
            aVar.f10466a = j10;
            aVar.f10467b = f6;
        } else {
            a aVar2 = new a();
            aVar2.f10466a = j10;
            aVar2.f10467b = f6;
            aVarArr[i10] = aVar2;
        }
    }

    public float b(float f6) {
        float f10;
        boolean z5;
        int i10;
        float f11;
        float f12 = f6;
        float f13 = BitmapDescriptorFactory.HUE_RED;
        if (f12 <= BitmapDescriptorFactory.HUE_RED) {
            P0.a.b("maximumVelocity should be a positive value. You specified=" + f12);
        }
        boolean z6 = this.f10473c;
        b bVar = (b) this.f10474d;
        float[] fArr = (float[]) this.f10476f;
        float[] fArr2 = (float[]) this.f10477g;
        int i11 = this.f10472b;
        a[] aVarArr = (a[]) this.f10475e;
        a aVar = aVarArr[i11];
        if (aVar == null) {
            f10 = 0.0f;
        } else {
            int i12 = 0;
            a aVar2 = aVar;
            while (true) {
                a aVar3 = aVarArr[i11];
                if (aVar3 != null) {
                    long j10 = aVar.f10466a;
                    f10 = f13;
                    z5 = z6;
                    long j11 = aVar3.f10466a;
                    float f14 = j10 - j11;
                    i10 = 1;
                    float abs = Math.abs(j11 - aVar2.f10466a);
                    aVar2 = (bVar == b.f10468a || z5) ? aVar3 : aVar;
                    if (f14 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    fArr[i12] = aVar3.f10467b;
                    fArr2[i12] = -f14;
                    if (i11 == 0) {
                        i11 = 20;
                    }
                    i11--;
                    i12++;
                    if (i12 >= 20) {
                        break;
                    }
                    f13 = f10;
                    z6 = z5;
                } else {
                    f10 = f13;
                    z5 = z6;
                    i10 = 1;
                    break;
                }
            }
            if (i12 >= this.f10471a) {
                int ordinal = bVar.ordinal();
                if (ordinal == 0) {
                    try {
                        float[] fArr3 = (float[]) this.f10478h;
                        j.c0(fArr2, fArr, i12, fArr3);
                        f11 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f11 = f10;
                    }
                } else {
                    if (ordinal != i10) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i13 = i12 - i10;
                    float f15 = fArr2[i13];
                    int i14 = i13;
                    float f16 = f10;
                    while (i14 > 0) {
                        int i15 = i14 - 1;
                        float f17 = fArr2[i15];
                        if (f15 != f17) {
                            float f18 = (z5 ? -fArr[i15] : fArr[i14] - fArr[i15]) / (f15 - f17);
                            f16 += Math.abs(f18) * (f18 - (Math.signum(f16) * ((float) Math.sqrt(Math.abs(f16) * 2))));
                            if (i14 == i13) {
                                f16 *= 0.5f;
                            }
                        }
                        i14--;
                        f15 = f17;
                    }
                    f11 = Math.signum(f16) * ((float) Math.sqrt(Math.abs(f16) * 2));
                }
                f13 = f11 * 1000;
            } else {
                f13 = f10;
            }
        }
        if (f13 == f10 || Float.isNaN(f13)) {
            return f10;
        }
        if (f13 <= f10) {
            f12 = -f12;
            if (f13 >= f12) {
                return f13;
            }
        } else if (f13 <= f12) {
            f12 = f13;
        }
        return f12;
    }

    public C2957h c(int i10) {
        le.c[] cVarArr = new le.c[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            cVarArr[i11] = (le.c) ((Stack) this.f10475e).get(i11);
        }
        return new C2957h(cVarArr);
    }

    public void d() {
        k.b("Can't end range without starting a range!", ((StringBuilder) this.f10474d) != null);
        for (int i10 = 0; i10 < this.f10472b; i10++) {
            ((StringBuilder) this.f10474d).append(")");
        }
        ((StringBuilder) this.f10474d).append(")");
        C2957h c2 = c(this.f10471a);
        ((ArrayList) this.f10477g).add(k.e(((StringBuilder) this.f10474d).toString()));
        ((ArrayList) this.f10476f).add(c2);
        this.f10474d = null;
    }

    public void e() {
        if (((StringBuilder) this.f10474d) != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f10474d = sb2;
        sb2.append("(");
        ae.j jVar = new ae.j(c(this.f10472b));
        while (jVar.hasNext()) {
            ((StringBuilder) this.f10474d).append(k.f(((le.c) jVar.next()).f51393a));
            ((StringBuilder) this.f10474d).append(":(");
        }
        this.f10473c = false;
    }

    public /* synthetic */ c() {
        this(false, b.f10468a);
    }

    public c(boolean z5, b bVar) {
        int i10;
        this.f10473c = z5;
        this.f10474d = bVar;
        if (z5 && bVar.equals(b.f10468a)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int ordinal = bVar.ordinal();
        if (ordinal == 0) {
            i10 = 3;
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = 2;
        }
        this.f10471a = i10;
        this.f10475e = new a[20];
        this.f10476f = new float[20];
        this.f10477g = new float[20];
        this.f10478h = new float[3];
    }

    public c(int i10) {
        this(true, b.f10469b);
    }
}

package y4;

import I.C0463f;
import android.view.animation.AnimationUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g2.C3350c;
import g2.C3351d;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class r extends v {

    /* renamed from: a, reason: collision with root package name */
    public long f58307a = -1;

    /* renamed from: b, reason: collision with root package name */
    public boolean f58308b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f58309c;

    /* renamed from: d, reason: collision with root package name */
    public C3350c f58310d;

    /* renamed from: e, reason: collision with root package name */
    public final E6.m f58311e;

    /* renamed from: f, reason: collision with root package name */
    public T2.p f58312f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C5306A f58313g;

    public r(C5306A c5306a) {
        this.f58313g = c5306a;
        E6.m mVar = new E6.m();
        long[] jArr = new long[20];
        mVar.f4071b = jArr;
        mVar.f4072c = new float[20];
        mVar.f4070a = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f58311e = mVar;
    }

    @Override // y4.v, y4.s
    public final void a(u uVar) {
        this.f58309c = true;
    }

    public final void g() {
        char c2;
        float f6;
        if (this.f58310d != null) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f10 = this.f58307a;
        E6.m mVar = this.f58311e;
        int i10 = mVar.f4070a;
        float[] fArr = (float[]) mVar.f4072c;
        long[] jArr = (long[]) mVar.f4071b;
        char c4 = 20;
        int i11 = (i10 + 1) % 20;
        mVar.f4070a = i11;
        jArr[i11] = currentAnimationTimeMillis;
        fArr[i11] = f10;
        C0463f c0463f = new C0463f(4);
        float f11 = BitmapDescriptorFactory.HUE_RED;
        c0463f.f6809b = BitmapDescriptorFactory.HUE_RED;
        this.f58310d = new C3350c(c0463f);
        C3351d c3351d = new C3351d();
        c3351d.f45125b = 1.0f;
        int i12 = 0;
        c3351d.f45126c = false;
        c3351d.f45124a = Math.sqrt(200.0f);
        c3351d.f45126c = false;
        C3350c c3350c = this.f58310d;
        c3350c.f45123l = c3351d;
        c3350c.f45113b = this.f58307a;
        c3350c.f45114c = true;
        ArrayList arrayList = c3350c.f45122k;
        if (c3350c.f45116e) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        C3350c c3350c2 = this.f58310d;
        int i13 = mVar.f4070a;
        long j10 = Long.MIN_VALUE;
        if (i13 != 0 || jArr[i13] != Long.MIN_VALUE) {
            long j11 = jArr[i13];
            long j12 = j11;
            while (true) {
                long j13 = jArr[i13];
                if (j13 != j10) {
                    float f12 = j11 - j13;
                    float abs = Math.abs(j13 - j12);
                    if (f12 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    if (i13 == 0) {
                        i13 = 20;
                    }
                    i13--;
                    i12++;
                    if (i12 >= 20) {
                        break;
                    }
                    j12 = j13;
                    j10 = Long.MIN_VALUE;
                } else {
                    break;
                }
            }
            if (i12 >= 2) {
                float f13 = 1000.0f;
                if (i12 == 2) {
                    int i14 = mVar.f4070a;
                    int i15 = i14 == 0 ? 19 : i14 - 1;
                    float f14 = jArr[i14] - jArr[i15];
                    if (f14 != BitmapDescriptorFactory.HUE_RED) {
                        f11 = ((fArr[i14] - fArr[i15]) / f14) * 1000.0f;
                    }
                } else {
                    int i16 = mVar.f4070a;
                    int i17 = ((i16 - i12) + 21) % 20;
                    int i18 = (i16 + 21) % 20;
                    long j14 = jArr[i17];
                    float f15 = fArr[i17];
                    int i19 = i17 + 1;
                    int i20 = i19 % 20;
                    float f16 = 0.0f;
                    while (i20 != i18) {
                        long j15 = jArr[i20];
                        float f17 = f11;
                        int i21 = i18;
                        float f18 = j15 - j14;
                        if (f18 == f17) {
                            c2 = c4;
                            f6 = f13;
                        } else {
                            float f19 = fArr[i20];
                            c2 = c4;
                            f6 = f13;
                            float f20 = (f19 - f15) / f18;
                            float abs2 = (Math.abs(f20) * (f20 - ((float) (Math.sqrt(2.0f * Math.abs(f16)) * Math.signum(f16))))) + f16;
                            if (i20 == i19) {
                                abs2 *= 0.5f;
                            }
                            f16 = abs2;
                            f15 = f19;
                            j14 = j15;
                        }
                        i20 = (i20 + 1) % 20;
                        f11 = f17;
                        i18 = i21;
                        c4 = c2;
                        f13 = f6;
                    }
                    f11 = ((float) (Math.sqrt(Math.abs(f16) * 2.0f) * Math.signum(f16))) * f13;
                }
            }
        }
        c3350c2.f45112a = f11;
        C3350c c3350c3 = this.f58310d;
        c3350c3.f45117f = this.f58313g.f58343x + 1;
        c3350c3.f45118g = -1.0f;
        c3350c3.f45120i = 4.0f;
        q qVar = new q(this);
        ArrayList arrayList2 = c3350c3.f45121j;
        if (arrayList2.contains(qVar)) {
            return;
        }
        arrayList2.add(qVar);
    }
}

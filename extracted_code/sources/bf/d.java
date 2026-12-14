package bf;

import A.AbstractC0032a;
import E6.m;
import af.C1151a;
import android.graphics.Color;
import cf.C1602a;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lc.k;

/* loaded from: classes3.dex */
public final class d implements k {

    /* renamed from: l, reason: collision with root package name */
    public static final m f23104l = new m(new int[]{Color.rgb(102, 225, 0), Color.rgb(255, 0, 0)}, new float[]{0.2f, 1.0f}, 1000);

    /* renamed from: b, reason: collision with root package name */
    public Collection f23105b;

    /* renamed from: c, reason: collision with root package name */
    public int f23106c;

    /* renamed from: d, reason: collision with root package name */
    public m f23107d;

    /* renamed from: e, reason: collision with root package name */
    public double f23108e;

    /* renamed from: f, reason: collision with root package name */
    public double f23109f;

    /* renamed from: g, reason: collision with root package name */
    public df.b f23110g;

    /* renamed from: h, reason: collision with root package name */
    public C1151a f23111h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f23112i;

    /* renamed from: j, reason: collision with root package name */
    public double[] f23113j;

    /* renamed from: k, reason: collision with root package name */
    public double[] f23114k;

    public final double[] a(int i10) {
        double[] dArr;
        Double valueOf;
        int i11 = 22;
        double[] dArr2 = new double[22];
        double d7 = 0.0d;
        if (this.f23109f == 0.0d) {
            int i12 = 5;
            while (true) {
                if (i12 < 11) {
                    Collection<e> points = this.f23105b;
                    C1151a c1151a = this.f23111h;
                    if (c1151a == null) {
                        Intrinsics.k(Param.BOUNDS);
                        throw null;
                    }
                    double d8 = d7;
                    int pow = (int) (Math.pow(2.0d, i12 - 3) * 1280);
                    Intrinsics.d(points, "points");
                    double d10 = c1151a.f19934a;
                    double d11 = c1151a.f19935b;
                    double d12 = c1151a.f19936c;
                    double d13 = d11 - d10;
                    double d14 = c1151a.f19937d - d12;
                    if (d13 < d14) {
                        d13 = d14;
                    }
                    double d15 = ((int) ((pow / (i10 * 2)) + 0.5d)) / d13;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (e eVar : points) {
                        C1602a c1602a = eVar.f23117b;
                        double[] dArr3 = dArr2;
                        c cVar = new c((int) ((c1602a.f23730a - d10) * d15), (int) ((c1602a.f23731b - d12) * d15));
                        Object obj = linkedHashMap.get(cVar);
                        if (obj == null) {
                            obj = Double.valueOf(d8);
                            linkedHashMap.put(cVar, obj);
                        }
                        linkedHashMap.put(cVar, Double.valueOf(((Number) obj).doubleValue() + eVar.f23118c));
                        dArr2 = dArr3;
                        d8 = 0.0d;
                    }
                    double[] dArr4 = dArr2;
                    Collection values = linkedHashMap.values();
                    Intrinsics.d(values, "<this>");
                    Iterator it = values.iterator();
                    if (it.hasNext()) {
                        double doubleValue = ((Number) it.next()).doubleValue();
                        while (it.hasNext()) {
                            doubleValue = Math.max(doubleValue, ((Number) it.next()).doubleValue());
                        }
                        valueOf = Double.valueOf(doubleValue);
                    } else {
                        valueOf = null;
                    }
                    dArr4[i12] = valueOf != null ? valueOf.doubleValue() : 0.0d;
                    if (i12 == 5) {
                        for (int i13 = 0; i13 < i12; i13++) {
                            dArr4[i13] = dArr4[i12];
                        }
                    }
                    i12++;
                    dArr2 = dArr4;
                    i11 = 22;
                    d7 = 0.0d;
                } else {
                    dArr = dArr2;
                    int i14 = i11;
                    for (int i15 = 11; i15 < i14; i15++) {
                        dArr[i15] = dArr[10];
                    }
                }
            }
        } else {
            dArr = dArr2;
            for (int i16 = 0; i16 < 22; i16++) {
                dArr[i16] = this.f23109f;
            }
        }
        return dArr;
    }

    public final void b(m gradient) {
        Intrinsics.d(gradient, "gradient");
        this.f23107d = gradient;
        double d7 = this.f23108e;
        int i10 = gradient.f4070a;
        int[] iArr = (int[]) gradient.f4071b;
        HashMap hashMap = new HashMap();
        float[] fArr = (float[]) gradient.f4072c;
        int i11 = 0;
        if (fArr[0] != BitmapDescriptorFactory.HUE_RED) {
            hashMap.put(0, new a(i10 * fArr[0], Color.argb(0, Color.red(iArr[0]), Color.green(iArr[0]), Color.blue(iArr[0])), iArr[0]));
        }
        int length = iArr.length;
        int i12 = 1;
        while (i12 < length) {
            float f6 = i10;
            int i13 = i12 - 1;
            float f10 = fArr[i13];
            hashMap.put(Integer.valueOf((int) (f6 * f10)), new a(f6 * (fArr[i12] - f10), iArr[i13], iArr[i12]));
            i12++;
            i11 = i11;
        }
        int i14 = i11;
        if (fArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (fArr[fArr.length - 1] != 1.0f) {
            int length2 = fArr.length - 1;
            float f11 = i10;
            Integer valueOf = Integer.valueOf((int) (fArr[length2] * f11));
            int i15 = iArr[length2];
            hashMap.put(valueOf, new a((1 - fArr[length2]) * f11, i15, i15));
        }
        int[] iArr2 = new int[i10];
        a aVar = (a) hashMap.get(0);
        int i16 = i14;
        int i17 = i16;
        while (i16 < i10) {
            if (hashMap.containsKey(Integer.valueOf(i16))) {
                aVar = (a) hashMap.get(Integer.valueOf(i16));
                i17 = i16;
            }
            Intrinsics.checkNotNull(aVar);
            float f12 = (i16 - i17) / aVar.f23096c;
            int i18 = aVar.f23094a;
            int i19 = aVar.f23095b;
            int alpha = (int) (((Color.alpha(i19) - Color.alpha(i18)) * f12) + Color.alpha(i18));
            float[] fArr2 = new float[3];
            Color.RGBToHSV(Color.red(i18), Color.green(i18), Color.blue(i18), fArr2);
            float[] fArr3 = new float[3];
            Color.RGBToHSV(Color.red(i19), Color.green(i19), Color.blue(i19), fArr3);
            float f13 = fArr2[i14];
            float f14 = fArr3[i14];
            if (f13 - f14 > 180.0f) {
                fArr3[i14] = f14 + 360.0f;
            } else if (f14 - f13 > 180.0f) {
                fArr2[i14] = f13 + 360.0f;
            }
            float[] fArr4 = new float[3];
            int i20 = i14;
            for (int i21 = 3; i20 < i21; i21 = 3) {
                float f15 = fArr3[i20];
                double d8 = d7;
                float f16 = fArr2[i20];
                fArr4[i20] = AbstractC0032a.a(f15, f16, f12, f16);
                i20++;
                d7 = d8;
            }
            iArr2[i16] = Color.HSVToColor(alpha, fArr4);
            i16++;
            d7 = d7;
        }
        double d10 = d7;
        if (d10 != 1.0d) {
            for (int i22 = i14; i22 < i10; i22++) {
                int i23 = iArr2[i22];
                iArr2[i22] = Color.argb((int) (Color.alpha(i23) * d10), Color.red(i23), Color.green(i23), Color.blue(i23));
            }
        }
        this.f23112i = iArr2;
    }

    public final void c(Collection data) {
        Intrinsics.d(data, "data");
        this.f23105b = data;
        if (data.isEmpty()) {
            throw new IllegalArgumentException("No input points.");
        }
        Collection points = this.f23105b;
        Intrinsics.d(points, "points");
        Collection collection = points;
        C1602a c1602a = ((e) CollectionsKt.I(collection)).f23117b;
        double d7 = c1602a.f23730a;
        double d8 = c1602a.f23731b;
        Iterator it = CollectionsKt.E(collection, 1).iterator();
        double d10 = d7;
        double d11 = d10;
        double d12 = d8;
        double d13 = d12;
        while (it.hasNext()) {
            C1602a c1602a2 = ((e) it.next()).f23117b;
            double d14 = c1602a2.f23730a;
            double d15 = c1602a2.f23731b;
            if (d14 < d10) {
                d10 = d14;
            }
            if (d14 > d11) {
                d11 = d14;
            }
            if (d15 < d12) {
                d12 = d15;
            }
            if (d15 > d13) {
                d13 = d15;
            }
        }
        C1151a c1151a = new C1151a(d10, d11, d12, d13);
        this.f23111h = c1151a;
        this.f23110g = new df.b(c1151a);
        for (e item : this.f23105b) {
            df.b bVar = this.f23110g;
            if (bVar == null) {
                Intrinsics.k("tree");
                throw null;
            }
            Intrinsics.d(item, "item");
            C1602a a2 = item.a();
            if (bVar.f42470a.a(a2.f23730a, a2.f23731b)) {
                bVar.a(a2.f23730a, a2.f23731b, item);
            }
        }
        this.f23114k = a(this.f23106c);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009d  */
    @Override // lc.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.maps.model.Tile getTile(int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.d.getTile(int, int, int):com.google.android.gms.maps.model.Tile");
    }
}

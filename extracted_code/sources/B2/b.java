package B2;

import C2.P;
import P4.y;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: A, reason: collision with root package name */
    public static final String f1425A;

    /* renamed from: B, reason: collision with root package name */
    public static final String f1426B;

    /* renamed from: C, reason: collision with root package name */
    public static final String f1427C;

    /* renamed from: D, reason: collision with root package name */
    public static final String f1428D;

    /* renamed from: E, reason: collision with root package name */
    public static final String f1429E;

    /* renamed from: F, reason: collision with root package name */
    public static final String f1430F;

    /* renamed from: G, reason: collision with root package name */
    public static final String f1431G;

    /* renamed from: H, reason: collision with root package name */
    public static final String f1432H;

    /* renamed from: I, reason: collision with root package name */
    public static final String f1433I;

    /* renamed from: J, reason: collision with root package name */
    public static final String f1434J;

    /* renamed from: K, reason: collision with root package name */
    public static final String f1435K;

    /* renamed from: L, reason: collision with root package name */
    public static final String f1436L;

    /* renamed from: s, reason: collision with root package name */
    public static final String f1437s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f1438t;
    public static final String u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f1439v;

    /* renamed from: w, reason: collision with root package name */
    public static final String f1440w;

    /* renamed from: x, reason: collision with root package name */
    public static final String f1441x;

    /* renamed from: y, reason: collision with root package name */
    public static final String f1442y;

    /* renamed from: z, reason: collision with root package name */
    public static final String f1443z;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f1444a;

    /* renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f1445b;

    /* renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f1446c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f1447d;

    /* renamed from: e, reason: collision with root package name */
    public final float f1448e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1449f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1450g;

    /* renamed from: h, reason: collision with root package name */
    public final float f1451h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1452i;

    /* renamed from: j, reason: collision with root package name */
    public final float f1453j;

    /* renamed from: k, reason: collision with root package name */
    public final float f1454k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f1455l;
    public final int m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final float f1456o;

    /* renamed from: p, reason: collision with root package name */
    public final int f1457p;

    /* renamed from: q, reason: collision with root package name */
    public final float f1458q;

    /* renamed from: r, reason: collision with root package name */
    public final int f1459r;

    static {
        new b("", null, null, null, -3.4028235E38f, LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, LinearLayoutManager.INVALID_OFFSET, BitmapDescriptorFactory.HUE_RED, 0);
        String str = P.f2293a;
        f1437s = Integer.toString(0, 36);
        f1438t = Integer.toString(17, 36);
        u = Integer.toString(1, 36);
        f1439v = Integer.toString(2, 36);
        f1440w = Integer.toString(3, 36);
        f1441x = Integer.toString(18, 36);
        f1442y = Integer.toString(4, 36);
        f1443z = Integer.toString(5, 36);
        f1425A = Integer.toString(6, 36);
        f1426B = Integer.toString(7, 36);
        f1427C = Integer.toString(8, 36);
        f1428D = Integer.toString(9, 36);
        f1429E = Integer.toString(10, 36);
        f1430F = Integer.toString(11, 36);
        f1431G = Integer.toString(12, 36);
        f1432H = Integer.toString(13, 36);
        f1433I = Integer.toString(14, 36);
        f1434J = Integer.toString(15, 36);
        f1435K = Integer.toString(16, 36);
        f1436L = Integer.toString(19, 36);
    }

    public b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f6, int i10, int i11, float f10, int i12, int i13, float f11, float f12, float f13, boolean z5, int i14, int i15, float f14, int i16) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            y.k(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f1444a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f1444a = charSequence.toString();
        } else {
            this.f1444a = null;
        }
        this.f1445b = alignment;
        this.f1446c = alignment2;
        this.f1447d = bitmap;
        this.f1448e = f6;
        this.f1449f = i10;
        this.f1450g = i11;
        this.f1451h = f10;
        this.f1452i = i12;
        this.f1453j = f12;
        this.f1454k = f13;
        this.f1455l = z5;
        this.m = i14;
        this.n = i13;
        this.f1456o = f11;
        this.f1457p = i15;
        this.f1458q = f14;
        this.f1459r = i16;
    }

    public final a a() {
        a aVar = new a();
        aVar.f1409a = this.f1444a;
        aVar.f1410b = this.f1447d;
        aVar.f1411c = this.f1445b;
        aVar.f1412d = this.f1446c;
        aVar.f1413e = this.f1448e;
        aVar.f1414f = this.f1449f;
        aVar.f1415g = this.f1450g;
        aVar.f1416h = this.f1451h;
        aVar.f1417i = this.f1452i;
        aVar.f1418j = this.n;
        aVar.f1419k = this.f1456o;
        aVar.f1420l = this.f1453j;
        aVar.m = this.f1454k;
        aVar.n = this.f1455l;
        aVar.f1421o = this.m;
        aVar.f1422p = this.f1457p;
        aVar.f1423q = this.f1458q;
        aVar.f1424r = this.f1459r;
        return aVar;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            Bitmap bitmap2 = bVar.f1447d;
            if (TextUtils.equals(this.f1444a, bVar.f1444a) && this.f1445b == bVar.f1445b && this.f1446c == bVar.f1446c && ((bitmap = this.f1447d) != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) && this.f1448e == bVar.f1448e && this.f1449f == bVar.f1449f && this.f1450g == bVar.f1450g && this.f1451h == bVar.f1451h && this.f1452i == bVar.f1452i && this.f1453j == bVar.f1453j && this.f1454k == bVar.f1454k && this.f1455l == bVar.f1455l && this.m == bVar.m && this.n == bVar.n && this.f1456o == bVar.f1456o && this.f1457p == bVar.f1457p && this.f1458q == bVar.f1458q && this.f1459r == bVar.f1459r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1444a, this.f1445b, this.f1446c, this.f1447d, Float.valueOf(this.f1448e), Integer.valueOf(this.f1449f), Integer.valueOf(this.f1450g), Float.valueOf(this.f1451h), Integer.valueOf(this.f1452i), Float.valueOf(this.f1453j), Float.valueOf(this.f1454k), Boolean.valueOf(this.f1455l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.f1456o), Integer.valueOf(this.f1457p), Float.valueOf(this.f1458q), Integer.valueOf(this.f1459r));
    }
}

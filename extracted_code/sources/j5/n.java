package j5;

import A.B;
import android.content.Context;
import android.graphics.Bitmap;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Context f49902a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f49903b;

    /* renamed from: c, reason: collision with root package name */
    public final k5.f f49904c;

    /* renamed from: d, reason: collision with root package name */
    public final int f49905d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f49906e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f49907f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f49908g;

    /* renamed from: h, reason: collision with root package name */
    public final Gl.r f49909h;

    /* renamed from: i, reason: collision with root package name */
    public final r f49910i;

    /* renamed from: j, reason: collision with root package name */
    public final o f49911j;

    /* renamed from: k, reason: collision with root package name */
    public final int f49912k;

    /* renamed from: l, reason: collision with root package name */
    public final int f49913l;
    public final int m;

    public n(Context context, Bitmap.Config config, k5.f fVar, int i10, boolean z5, boolean z6, boolean z10, Gl.r rVar, r rVar2, o oVar, int i11, int i12, int i13) {
        this.f49902a = context;
        this.f49903b = config;
        this.f49904c = fVar;
        this.f49905d = i10;
        this.f49906e = z5;
        this.f49907f = z6;
        this.f49908g = z10;
        this.f49909h = rVar;
        this.f49910i = rVar2;
        this.f49911j = oVar;
        this.f49912k = i11;
        this.f49913l = i12;
        this.m = i13;
    }

    public static n a(n nVar) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Context context = nVar.f49902a;
        nVar.getClass();
        k5.f fVar = nVar.f49904c;
        int i10 = nVar.f49905d;
        boolean z5 = nVar.f49906e;
        boolean z6 = nVar.f49907f;
        boolean z10 = nVar.f49908g;
        nVar.getClass();
        Gl.r rVar = nVar.f49909h;
        r rVar2 = nVar.f49910i;
        o oVar = nVar.f49911j;
        int i11 = nVar.f49912k;
        int i12 = nVar.f49913l;
        int i13 = nVar.m;
        nVar.getClass();
        return new n(context, config, fVar, i10, z5, z6, z10, rVar, rVar2, oVar, i11, i12, i13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f49902a, nVar.f49902a) && this.f49903b == nVar.f49903b && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f49904c, nVar.f49904c) && this.f49905d == nVar.f49905d && this.f49906e == nVar.f49906e && this.f49907f == nVar.f49907f && this.f49908g == nVar.f49908g && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f49909h, nVar.f49909h) && Intrinsics.areEqual(this.f49910i, nVar.f49910i) && Intrinsics.areEqual(this.f49911j, nVar.f49911j) && this.f49912k == nVar.f49912k && this.f49913l == nVar.f49913l && this.m == nVar.m;
    }

    public final int hashCode() {
        return AbstractC3328c.d(this.m) + ((AbstractC3328c.d(this.f49913l) + ((AbstractC3328c.d(this.f49912k) + AbstractC3533l.j(AbstractC3533l.j((B.h(B.h(B.h((AbstractC3328c.d(this.f49905d) + ((this.f49904c.hashCode() + ((this.f49903b.hashCode() + (this.f49902a.hashCode() * 31)) * 961)) * 31)) * 31, 31, this.f49906e), 31, this.f49907f), 961, this.f49908g) + Arrays.hashCode(this.f49909h.f5971a)) * 31, 31, this.f49910i.f49924a), 31, this.f49911j.f49915a)) * 31)) * 31);
    }
}

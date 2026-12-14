package z0;

import A.AbstractC0032a;
import A.B;
import Rh.C;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.AbstractC4629a;
import q1.AbstractC4635g;
import q1.q;

/* renamed from: z0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5366d {

    /* renamed from: a, reason: collision with root package name */
    public final float f58664a;

    /* renamed from: b, reason: collision with root package name */
    public final float f58665b;

    /* renamed from: c, reason: collision with root package name */
    public final float f58666c;

    /* renamed from: d, reason: collision with root package name */
    public final float f58667d;

    /* renamed from: e, reason: collision with root package name */
    public final long f58668e;

    /* renamed from: f, reason: collision with root package name */
    public final long f58669f;

    /* renamed from: g, reason: collision with root package name */
    public final long f58670g;

    /* renamed from: h, reason: collision with root package name */
    public final long f58671h;

    static {
        q.c(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0L);
    }

    public C5366d(float f6, float f10, float f11, float f12, long j10, long j11, long j12, long j13) {
        this.f58664a = f6;
        this.f58665b = f10;
        this.f58666c = f11;
        this.f58667d = f12;
        this.f58668e = j10;
        this.f58669f = j11;
        this.f58670g = j12;
        this.f58671h = j13;
    }

    public final float a() {
        return this.f58667d - this.f58665b;
    }

    public final float b() {
        return this.f58666c - this.f58664a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5366d)) {
            return false;
        }
        C5366d c5366d = (C5366d) obj;
        return Float.compare(this.f58664a, c5366d.f58664a) == 0 && Float.compare(this.f58665b, c5366d.f58665b) == 0 && Float.compare(this.f58666c, c5366d.f58666c) == 0 && Float.compare(this.f58667d, c5366d.f58667d) == 0 && AbstractC4629a.d(this.f58668e, c5366d.f58668e) && AbstractC4629a.d(this.f58669f, c5366d.f58669f) && AbstractC4629a.d(this.f58670g, c5366d.f58670g) && AbstractC4629a.d(this.f58671h, c5366d.f58671h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f58671h) + B.f(B.f(B.f(AbstractC0032a.c(this.f58667d, AbstractC0032a.c(this.f58666c, AbstractC0032a.c(this.f58665b, Float.hashCode(this.f58664a) * 31, 31), 31), 31), 31, this.f58668e), 31, this.f58669f), 31, this.f58670g);
    }

    public final String toString() {
        String str = AbstractC4635g.e(this.f58664a) + ", " + AbstractC4635g.e(this.f58665b) + ", " + AbstractC4635g.e(this.f58666c) + ", " + AbstractC4635g.e(this.f58667d);
        long j10 = this.f58668e;
        long j11 = this.f58669f;
        boolean d7 = AbstractC4629a.d(j10, j11);
        long j12 = this.f58670g;
        long j13 = this.f58671h;
        if (!d7 || !AbstractC4629a.d(j11, j12) || !AbstractC4629a.d(j12, j13)) {
            StringBuilder v10 = C.v("RoundRect(rect=", str, ", topLeft=");
            v10.append((Object) AbstractC4629a.h(j10));
            v10.append(", topRight=");
            v10.append((Object) AbstractC4629a.h(j11));
            v10.append(", bottomRight=");
            v10.append((Object) AbstractC4629a.h(j12));
            v10.append(", bottomLeft=");
            v10.append((Object) AbstractC4629a.h(j13));
            v10.append(')');
            return v10.toString();
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            StringBuilder v11 = C.v("RoundRect(rect=", str, ", radius=");
            v11.append(AbstractC4635g.e(Float.intBitsToFloat(i10)));
            v11.append(')');
            return v11.toString();
        }
        StringBuilder v12 = C.v("RoundRect(rect=", str, ", x=");
        v12.append(AbstractC4635g.e(Float.intBitsToFloat(i10)));
        v12.append(", y=");
        v12.append(AbstractC4635g.e(Float.intBitsToFloat(i11)));
        v12.append(')');
        return v12.toString();
    }
}

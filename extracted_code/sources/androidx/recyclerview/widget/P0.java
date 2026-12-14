package androidx.recyclerview.widget;

/* loaded from: classes3.dex */
public final class P0 {

    /* renamed from: a, reason: collision with root package name */
    public int f22065a;

    /* renamed from: b, reason: collision with root package name */
    public int f22066b;

    /* renamed from: c, reason: collision with root package name */
    public int f22067c;

    /* renamed from: d, reason: collision with root package name */
    public int f22068d;

    /* renamed from: e, reason: collision with root package name */
    public int f22069e;

    public final boolean a() {
        int i10 = this.f22065a;
        int i11 = 2;
        if ((i10 & 7) != 0) {
            int i12 = this.f22068d;
            int i13 = this.f22066b;
            if (((i12 > i13 ? 1 : i12 == i13 ? 2 : 4) & i10) == 0) {
                return false;
            }
        }
        if ((i10 & 112) != 0) {
            int i14 = this.f22068d;
            int i15 = this.f22067c;
            if ((((i14 > i15 ? 1 : i14 == i15 ? 2 : 4) << 4) & i10) == 0) {
                return false;
            }
        }
        if ((i10 & 1792) != 0) {
            int i16 = this.f22069e;
            int i17 = this.f22066b;
            if ((((i16 > i17 ? 1 : i16 == i17 ? 2 : 4) << 8) & i10) == 0) {
                return false;
            }
        }
        if ((i10 & 28672) != 0) {
            int i18 = this.f22069e;
            int i19 = this.f22067c;
            if (i18 > i19) {
                i11 = 1;
            } else if (i18 != i19) {
                i11 = 4;
            }
            if ((i10 & (i11 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}

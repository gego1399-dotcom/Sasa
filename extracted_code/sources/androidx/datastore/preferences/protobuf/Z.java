package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1267a f21249a;

    /* renamed from: b, reason: collision with root package name */
    public final String f21250b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f21251c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21252d;

    public Z(AbstractC1290y abstractC1290y, String str, Object[] objArr) {
        this.f21249a = abstractC1290y;
        this.f21250b = str;
        this.f21251c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f21252d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char charAt2 = str.charAt(i12);
            if (charAt2 < 55296) {
                this.f21252d = i10 | (charAt2 << i11);
                return;
            } else {
                i10 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    public final int a() {
        int i10 = this.f21252d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}

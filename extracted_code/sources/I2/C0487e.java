package I2;

import android.text.TextUtils;

/* renamed from: I2.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0487e {

    /* renamed from: a, reason: collision with root package name */
    public final String f7186a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.b f7187b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.b f7188c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7189d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7190e;

    public C0487e(String str, androidx.media3.common.b bVar, androidx.media3.common.b bVar2, int i10, int i11) {
        P4.y.k(i10 == 0 || i11 == 0);
        P4.y.k(true ^ TextUtils.isEmpty(str));
        this.f7186a = str;
        bVar.getClass();
        this.f7187b = bVar;
        bVar2.getClass();
        this.f7188c = bVar2;
        this.f7189d = i10;
        this.f7190e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0487e.class == obj.getClass()) {
            C0487e c0487e = (C0487e) obj;
            if (this.f7189d == c0487e.f7189d && this.f7190e == c0487e.f7190e && this.f7186a.equals(c0487e.f7186a) && this.f7187b.equals(c0487e.f7187b) && this.f7188c.equals(c0487e.f7188c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7188c.hashCode() + ((this.f7187b.hashCode() + Rh.C.e((((527 + this.f7189d) * 31) + this.f7190e) * 31, 31, this.f7186a)) * 31);
    }
}

package R3;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final String f13468a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13469b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13470c;

    /* renamed from: d, reason: collision with root package name */
    public int f13471d;

    /* renamed from: e, reason: collision with root package name */
    public String f13472e;

    public F(int i10, int i11) {
        this(LinearLayoutManager.INVALID_OFFSET, i10, i11);
    }

    public final void a() {
        int i10 = this.f13471d;
        this.f13471d = i10 == Integer.MIN_VALUE ? this.f13469b : i10 + this.f13470c;
        this.f13472e = this.f13468a + this.f13471d;
    }

    public final String b() {
        d();
        return this.f13472e;
    }

    public final int c() {
        d();
        return this.f13471d;
    }

    public final void d() {
        if (this.f13471d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public F(int i10, int i11, int i12) {
        String str;
        if (i10 != Integer.MIN_VALUE) {
            str = i10 + "/";
        } else {
            str = "";
        }
        this.f13468a = str;
        this.f13469b = i11;
        this.f13470c = i12;
        this.f13471d = LinearLayoutManager.INVALID_OFFSET;
        this.f13472e = "";
    }
}

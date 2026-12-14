package androidx.recyclerview.widget;

import A.AbstractC0032a;
import android.view.View;

/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public Y f22050a;

    /* renamed from: b, reason: collision with root package name */
    public int f22051b;

    /* renamed from: c, reason: collision with root package name */
    public int f22052c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f22053d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f22054e;

    public O() {
        d();
    }

    public final void a() {
        this.f22052c = this.f22053d ? this.f22050a.g() : this.f22050a.k();
    }

    public final void b(View view, int i10) {
        if (this.f22053d) {
            int b7 = this.f22050a.b(view);
            Y y6 = this.f22050a;
            this.f22052c = (Integer.MIN_VALUE == y6.f22203b ? 0 : y6.l() - y6.f22203b) + b7;
        } else {
            this.f22052c = this.f22050a.e(view);
        }
        this.f22051b = i10;
    }

    public final void c(View view, int i10) {
        Y y6 = this.f22050a;
        int l10 = Integer.MIN_VALUE == y6.f22203b ? 0 : y6.l() - y6.f22203b;
        if (l10 >= 0) {
            b(view, i10);
            return;
        }
        this.f22051b = i10;
        if (!this.f22053d) {
            int e10 = this.f22050a.e(view);
            int k10 = e10 - this.f22050a.k();
            this.f22052c = e10;
            if (k10 > 0) {
                int g8 = (this.f22050a.g() - Math.min(0, (this.f22050a.g() - l10) - this.f22050a.b(view))) - (this.f22050a.c(view) + e10);
                if (g8 < 0) {
                    this.f22052c -= Math.min(k10, -g8);
                    return;
                }
                return;
            }
            return;
        }
        int g9 = (this.f22050a.g() - l10) - this.f22050a.b(view);
        this.f22052c = this.f22050a.g() - g9;
        if (g9 > 0) {
            int c2 = this.f22052c - this.f22050a.c(view);
            int k11 = this.f22050a.k();
            int min = c2 - (Math.min(this.f22050a.e(view) - k11, 0) + k11);
            if (min < 0) {
                this.f22052c = Math.min(g9, -min) + this.f22052c;
            }
        }
    }

    public final void d() {
        this.f22051b = -1;
        this.f22052c = LinearLayoutManager.INVALID_OFFSET;
        this.f22053d = false;
        this.f22054e = false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
        sb2.append(this.f22051b);
        sb2.append(", mCoordinate=");
        sb2.append(this.f22052c);
        sb2.append(", mLayoutFromEnd=");
        sb2.append(this.f22053d);
        sb2.append(", mValid=");
        return AbstractC0032a.h(sb2, this.f22054e, '}');
    }
}

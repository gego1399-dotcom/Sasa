package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes3.dex */
public final class R0 {

    /* renamed from: a, reason: collision with root package name */
    public final Q0 f22082a;

    /* renamed from: b, reason: collision with root package name */
    public final P0 f22083b;

    public R0(Q0 q02) {
        this.f22082a = q02;
        P0 p02 = new P0();
        p02.f22065a = 0;
        this.f22083b = p02;
    }

    public final View a(int i10, int i11, int i12, int i13) {
        Q0 q02 = this.f22082a;
        int b7 = q02.b();
        int c2 = q02.c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View d7 = q02.d(i10);
            int a2 = q02.a(d7);
            int e10 = q02.e(d7);
            P0 p02 = this.f22083b;
            p02.f22066b = b7;
            p02.f22067c = c2;
            p02.f22068d = a2;
            p02.f22069e = e10;
            if (i12 != 0) {
                p02.f22065a = i12;
                if (p02.a()) {
                    return d7;
                }
            }
            if (i13 != 0) {
                p02.f22065a = i13;
                if (p02.a()) {
                    view = d7;
                }
            }
            i10 += i14;
        }
        return view;
    }

    public final boolean b(View view) {
        Q0 q02 = this.f22082a;
        int b7 = q02.b();
        int c2 = q02.c();
        int a2 = q02.a(view);
        int e10 = q02.e(view);
        P0 p02 = this.f22083b;
        p02.f22066b = b7;
        p02.f22067c = c2;
        p02.f22068d = a2;
        p02.f22069e = e10;
        p02.f22065a = 24579;
        return p02.a();
    }
}

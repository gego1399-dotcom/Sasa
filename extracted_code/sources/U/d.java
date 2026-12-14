package U;

import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f15910a;

    /* renamed from: b, reason: collision with root package name */
    public final b f15911b;

    /* renamed from: c, reason: collision with root package name */
    public final b f15912c;

    /* renamed from: d, reason: collision with root package name */
    public final View f15913d;

    public d(e eVar, b bVar, b bVar2, View view) {
        this.f15910a = eVar;
        this.f15911b = bVar;
        this.f15912c = bVar2;
        this.f15913d = view;
    }

    public final boolean a(Menu menu) {
        int i10;
        S.c cVar = (S.c) this.f15911b.invoke();
        if (Intrinsics.areEqual(cVar, null)) {
            return false;
        }
        menu.clear();
        List list = cVar.f14619a;
        int size = list.size();
        int i11 = 1;
        int i12 = 1;
        for (int i13 = 0; i13 < size; i13++) {
            S.b bVar = (S.b) list.get(i13);
            if (bVar instanceof S.d) {
                i10 = i11 + 1;
                S.d dVar = (S.d) bVar;
                MenuItem add = menu.add(i12, i11, i11, dVar.f14620b);
                add.setShowAsAction(2);
                add.setOnMenuItemClickListener(new c(0, dVar, this));
            } else {
                if (bVar instanceof S.h) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        i10 = i11 + 1;
                        S.h hVar = (S.h) bVar;
                        D0.o.a(menu, i11, this.f15913d.getContext(), hVar.f14629b, hVar.f14630c);
                    }
                } else if (bVar instanceof S.f) {
                    i12++;
                }
            }
            i11 = i10;
        }
        return true;
    }
}

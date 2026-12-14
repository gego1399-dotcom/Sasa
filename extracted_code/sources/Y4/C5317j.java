package y4;

import android.view.View;
import java.util.ArrayList;

/* renamed from: y4.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5317j implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f58292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f58293b;

    public C5317j(View view, ArrayList arrayList) {
        this.f58292a = view;
        this.f58293b = arrayList;
    }

    @Override // y4.s
    public final void a(u uVar) {
    }

    @Override // y4.s
    public final void b() {
    }

    @Override // y4.s
    public final void c() {
    }

    @Override // y4.s
    public final void d(u uVar) {
        uVar.B(this);
        this.f58292a.setVisibility(8);
        ArrayList arrayList = this.f58293b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((View) arrayList.get(i10)).setVisibility(0);
        }
    }

    @Override // y4.s
    public final void e(u uVar) {
        uVar.B(this);
        uVar.a(this);
    }
}

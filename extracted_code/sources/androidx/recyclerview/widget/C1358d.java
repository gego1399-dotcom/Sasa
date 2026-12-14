package androidx.recyclerview.widget;

import java.util.List;

/* renamed from: androidx.recyclerview.widget.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1358d extends r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.B0 f22221a;

    public C1358d(androidx.fragment.app.B0 b0) {
        this.f22221a = b0;
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean areContentsTheSame(int i10, int i11) {
        androidx.fragment.app.B0 b0 = this.f22221a;
        Object obj = ((List) b0.f21353c).get(i10);
        Object obj2 = ((List) b0.f21354d).get(i11);
        if (obj != null && obj2 != null) {
            return ((AbstractC1356c) ((C1364g) b0.f21356f).f22227b.f22040b).areContentsTheSame(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean areItemsTheSame(int i10, int i11) {
        androidx.fragment.app.B0 b0 = this.f22221a;
        Object obj = ((List) b0.f21353c).get(i10);
        Object obj2 = ((List) b0.f21354d).get(i11);
        return (obj == null || obj2 == null) ? obj == null && obj2 == null : ((AbstractC1356c) ((C1364g) b0.f21356f).f22227b.f22040b).areItemsTheSame(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.r
    public final Object getChangePayload(int i10, int i11) {
        androidx.fragment.app.B0 b0 = this.f22221a;
        Object obj = ((List) b0.f21353c).get(i10);
        Object obj2 = ((List) b0.f21354d).get(i11);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        return ((AbstractC1356c) ((C1364g) b0.f21356f).f22227b.f22040b).getChangePayload(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.r
    public final int getNewListSize() {
        return ((List) this.f22221a.f21354d).size();
    }

    @Override // androidx.recyclerview.widget.r
    public final int getOldListSize() {
        return ((List) this.f22221a.f21353c).size();
    }
}

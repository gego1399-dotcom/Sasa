package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* loaded from: classes3.dex */
public final class G0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0 f20361a;

    public G0(J0 j02) {
        this.f20361a = j02;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        J0 j02 = this.f20361a;
        if (j02.f20397z.isShowing()) {
            j02.b();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f20361a.dismiss();
    }
}

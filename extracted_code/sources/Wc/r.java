package Wc;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.J0;

/* loaded from: classes3.dex */
public final class r implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f17947a;

    public r(t tVar) {
        this.f17947a = tVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        t tVar = this.f17947a;
        J0 j02 = tVar.f17951e;
        t.a(tVar, i10 < 0 ? !j02.f20397z.isShowing() ? null : j02.f20377c.getSelectedItem() : tVar.getAdapter().getItem(i10));
        AdapterView.OnItemClickListener onItemClickListener = tVar.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i10 < 0) {
                view = !j02.f20397z.isShowing() ? null : j02.f20377c.getSelectedView();
                i10 = !j02.f20397z.isShowing() ? -1 : j02.f20377c.getSelectedItemPosition();
                j10 = !j02.f20397z.isShowing() ? Long.MIN_VALUE : j02.f20377c.getSelectedItemId();
            }
            onItemClickListener.onItemClick(j02.f20377c, view, i10, j10);
        }
        j02.dismiss();
    }
}

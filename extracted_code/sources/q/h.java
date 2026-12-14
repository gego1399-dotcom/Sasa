package q;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final k f54135a;

    /* renamed from: b, reason: collision with root package name */
    public int f54136b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f54137c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f54138d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f54139e;

    /* renamed from: f, reason: collision with root package name */
    public final int f54140f;

    public h(k kVar, LayoutInflater layoutInflater, boolean z5, int i10) {
        this.f54138d = z5;
        this.f54139e = layoutInflater;
        this.f54135a = kVar;
        this.f54140f = i10;
        a();
    }

    public final void a() {
        k kVar = this.f54135a;
        m mVar = kVar.f54161w;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.f54151j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((m) arrayList.get(i10)) == mVar) {
                    this.f54136b = i10;
                    return;
                }
            }
        }
        this.f54136b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i10) {
        ArrayList l10;
        boolean z5 = this.f54138d;
        k kVar = this.f54135a;
        if (z5) {
            kVar.i();
            l10 = kVar.f54151j;
        } else {
            l10 = kVar.l();
        }
        int i11 = this.f54136b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (m) l10.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l10;
        boolean z5 = this.f54138d;
        k kVar = this.f54135a;
        if (z5) {
            kVar.i();
            l10 = kVar.f54151j;
        } else {
            l10 = kVar.l();
        }
        return this.f54136b < 0 ? l10.size() : l10.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        boolean z5 = false;
        if (view == null) {
            view = this.f54139e.inflate(this.f54140f, viewGroup, false);
        }
        int i11 = getItem(i10).f54171b;
        int i12 = i10 - 1;
        int i13 = i12 >= 0 ? getItem(i12).f54171b : i11;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f54135a.m() && i11 != i13) {
            z5 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z5);
        x xVar = (x) view;
        if (this.f54137c) {
            listMenuItemView.setForceShowIcon(true);
        }
        xVar.d(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}

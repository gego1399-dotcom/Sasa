package q;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.talabat.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public int f54127a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f54128b;

    public f(g gVar) {
        this.f54128b = gVar;
        a();
    }

    public final void a() {
        k kVar = this.f54128b.f54131c;
        m mVar = kVar.f54161w;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.f54151j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((m) arrayList.get(i10)) == mVar) {
                    this.f54127a = i10;
                    return;
                }
            }
        }
        this.f54127a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i10) {
        g gVar = this.f54128b;
        k kVar = gVar.f54131c;
        kVar.i();
        ArrayList arrayList = kVar.f54151j;
        gVar.getClass();
        int i11 = this.f54127a;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (m) arrayList.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        g gVar = this.f54128b;
        k kVar = gVar.f54131c;
        kVar.i();
        int size = kVar.f54151j.size();
        gVar.getClass();
        return this.f54127a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f54128b.f54130b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((x) view).d(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}

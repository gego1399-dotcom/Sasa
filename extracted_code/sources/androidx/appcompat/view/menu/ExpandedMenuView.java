package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.google.android.gms.auth.api.signin.internal.i;
import q.j;
import q.k;
import q.m;
import q.y;

/* loaded from: classes3.dex */
public final class ExpandedMenuView extends ListView implements j, y, AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f20225b = {R.attr.background, R.attr.divider};

    /* renamed from: a, reason: collision with root package name */
    public k f20226a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        i J10 = i.J(context, attributeSet, f20225b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) J10.f28678c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(J10.z(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(J10.z(1));
        }
        J10.K();
    }

    @Override // q.j
    public final boolean a(m mVar) {
        return this.f20226a.q(mVar, null, 0);
    }

    @Override // q.y
    public final void b(k kVar) {
        this.f20226a = kVar;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        a((m) getAdapter().getItem(i10));
    }
}

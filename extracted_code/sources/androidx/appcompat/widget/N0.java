package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes3.dex */
public final class N0 extends C1262x0 {
    public final int m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public K0 f20419o;

    /* renamed from: p, reason: collision with root package name */
    public q.m f20420p;

    public N0(Context context, boolean z5) {
        super(context, z5);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.m = 21;
            this.n = 22;
        } else {
            this.m = 22;
            this.n = 21;
        }
    }

    @Override // androidx.appcompat.widget.C1262x0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        q.h hVar;
        int i10;
        int pointToPosition;
        int i11;
        if (this.f20419o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i10 = headerViewListAdapter.getHeadersCount();
                hVar = (q.h) headerViewListAdapter.getWrappedAdapter();
            } else {
                hVar = (q.h) adapter;
                i10 = 0;
            }
            q.m item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i11 = pointToPosition - i10) < 0 || i11 >= hVar.getCount()) ? null : hVar.getItem(i11);
            q.m mVar = this.f20420p;
            if (mVar != item) {
                q.k kVar = hVar.f54135a;
                if (mVar != null) {
                    this.f20419o.m(kVar, mVar);
                }
                this.f20420p = item;
                if (item != null) {
                    this.f20419o.p(kVar, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i10 == this.m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i10 != this.n) {
            return super.onKeyDown(i10, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (q.h) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (q.h) adapter).f54135a.c(false);
        return true;
    }

    public void setHoverListener(K0 k02) {
        this.f20419o = k02;
    }

    @Override // androidx.appcompat.widget.C1262x0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}

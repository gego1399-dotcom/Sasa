package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.e0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1361e0 {
    private final C1363f0 mObservable = new C1363f0();
    private boolean mHasStableIds = false;
    private EnumC1359d0 mStateRestorationPolicy = EnumC1359d0.f22222a;

    public final void bindViewHolder(G0 g02, int i10) {
        boolean z5 = g02.mBindingAdapter == null;
        if (z5) {
            g02.mPosition = i10;
            if (hasStableIds()) {
                g02.mItemId = getItemId(i10);
            }
            g02.setFlags(1, 519);
            int i11 = N1.g.f10492a;
            Trace.beginSection("RV OnBindView");
        }
        g02.mBindingAdapter = this;
        onBindViewHolder(g02, i10, g02.getUnmodifiedPayloads());
        if (z5) {
            g02.clearPayload();
            ViewGroup.LayoutParams layoutParams = g02.itemView.getLayoutParams();
            if (layoutParams instanceof C1383p0) {
                ((C1383p0) layoutParams).f22296c = true;
            }
            int i12 = N1.g.f10492a;
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int ordinal = this.mStateRestorationPolicy.ordinal();
        return ordinal != 1 ? ordinal != 2 : getItemCount() > 0;
    }

    public final G0 createViewHolder(ViewGroup viewGroup, int i10) {
        try {
            int i11 = N1.g.f10492a;
            Trace.beginSection("RV CreateView");
            G0 onCreateViewHolder = onCreateViewHolder(viewGroup, i10);
            if (onCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            onCreateViewHolder.mItemViewType = i10;
            Trace.endSection();
            return onCreateViewHolder;
        } catch (Throwable th2) {
            int i12 = N1.g.f10492a;
            Trace.endSection();
            throw th2;
        }
    }

    public int findRelativeAdapterPositionIn(AbstractC1361e0 abstractC1361e0, G0 g02, int i10) {
        if (abstractC1361e0 == this) {
            return i10;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i10) {
        return -1L;
    }

    public int getItemViewType(int i10) {
        return 0;
    }

    public final EnumC1359d0 getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i10) {
        this.mObservable.d(i10, 1, null);
    }

    public final void notifyItemInserted(int i10) {
        this.mObservable.e(i10, 1);
    }

    public final void notifyItemMoved(int i10, int i11) {
        this.mObservable.c(i10, i11);
    }

    public final void notifyItemRangeChanged(int i10, int i11) {
        this.mObservable.d(i10, i11, null);
    }

    public final void notifyItemRangeInserted(int i10, int i11) {
        this.mObservable.e(i10, i11);
    }

    public final void notifyItemRangeRemoved(int i10, int i11) {
        this.mObservable.f(i10, i11);
    }

    public final void notifyItemRemoved(int i10) {
        this.mObservable.f(i10, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(G0 g02, int i10);

    public void onBindViewHolder(G0 g02, int i10, List<Object> list) {
        onBindViewHolder(g02, i10);
    }

    public abstract G0 onCreateViewHolder(ViewGroup viewGroup, int i10);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(G0 g02) {
        return false;
    }

    public void onViewAttachedToWindow(G0 g02) {
    }

    public void onViewDetachedFromWindow(G0 g02) {
    }

    public void onViewRecycled(G0 g02) {
    }

    public void registerAdapterDataObserver(AbstractC1365g0 abstractC1365g0) {
        this.mObservable.registerObserver(abstractC1365g0);
    }

    public void setHasStableIds(boolean z5) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z5;
    }

    public void setStateRestorationPolicy(EnumC1359d0 enumC1359d0) {
        this.mStateRestorationPolicy = enumC1359d0;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(AbstractC1365g0 abstractC1365g0) {
        this.mObservable.unregisterObserver(abstractC1365g0);
    }

    public final void notifyItemChanged(int i10, Object obj) {
        this.mObservable.d(i10, 1, obj);
    }

    public final void notifyItemRangeChanged(int i10, int i11, Object obj) {
        this.mObservable.d(i10, i11, obj);
    }
}

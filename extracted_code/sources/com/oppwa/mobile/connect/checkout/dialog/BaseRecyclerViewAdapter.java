package com.oppwa.mobile.connect.checkout.dialog;

import B4.a;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.G0;

/* loaded from: classes4.dex */
public abstract class BaseRecyclerViewAdapter<T, S extends B4.a> extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    protected final T[] f38816a;

    /* renamed from: b, reason: collision with root package name */
    private final OnItemSelectedListener<T> f38817b;

    @FunctionalInterface
    public interface OnItemSelectedListener<T> {
        void onItemSelected(T t9);
    }

    public static class ViewHolder<T extends B4.a> extends G0 {

        /* renamed from: a, reason: collision with root package name */
        private final T f38818a;

        @FunctionalInterface
        public interface a {
            void a(int i10);
        }

        public ViewHolder(T t9, a aVar) {
            super(t9.getRoot());
            this.f38818a = t9;
            t9.getRoot().setOnClickListener(new I(0, this, aVar));
        }

        public T getBinding() {
            return this.f38818a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(a aVar, View view) {
            int absoluteAdapterPosition = getAbsoluteAdapterPosition();
            if (absoluteAdapterPosition != -1) {
                aVar.a(absoluteAdapterPosition);
            }
        }
    }

    public BaseRecyclerViewAdapter(T[] tArr, OnItemSelectedListener<T> onItemSelectedListener) {
        this.f38816a = tArr;
        this.f38817b = onItemSelectedListener;
    }

    public abstract S a(ViewGroup viewGroup);

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f38816a.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        if (i10 < 0 || i10 >= getItemCount()) {
            return;
        }
        this.f38817b.onItemSelected(this.f38816a[i10]);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public ViewHolder<S> onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new ViewHolder<>(a(viewGroup), new H(this));
    }
}

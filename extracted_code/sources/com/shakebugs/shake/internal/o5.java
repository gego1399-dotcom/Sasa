package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1361e0;
import com.shakebugs.shake.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class o5 extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private List f40899a = new ArrayList();

    public final void a(List value) {
        Intrinsics.d(value, "value");
        this.f40899a = value;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f40899a.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public r5 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_item_panel_button, parent, false);
        Intrinsics.c(view, "view");
        return new r5(view);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(r5 holder, int i10) {
        Intrinsics.d(holder, "holder");
        holder.a((q5) this.f40899a.get(i10));
    }
}

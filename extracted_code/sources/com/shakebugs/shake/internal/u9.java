package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1361e0;
import com.shakebugs.shake.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u9 extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private Function2 f41252a;

    /* renamed from: b, reason: collision with root package name */
    private List f41253b = new ArrayList();

    public final void a(Function2 function2) {
        this.f41252a = function2;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f41253b.size();
    }

    public final void a(List value) {
        Intrinsics.d(value, "value");
        this.f41253b = value;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public w9 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_bottom_sheet_dialog_toggle_item, parent, false);
        Intrinsics.c(view, "view");
        return new w9(view);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(w9 holder, int i10) {
        Intrinsics.d(holder, "holder");
        holder.a((v9) this.f41253b.get(i10), this.f41252a);
    }
}

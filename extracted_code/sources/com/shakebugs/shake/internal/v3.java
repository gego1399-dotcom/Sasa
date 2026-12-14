package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1361e0;
import com.shakebugs.shake.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v3 extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private Function1 f41266a;

    /* renamed from: b, reason: collision with root package name */
    private List f41267b = new ArrayList();

    public final void a(Function1 function1) {
        this.f41266a = function1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f41267b.size();
    }

    public final void a(List value) {
        Intrinsics.d(value, "value");
        this.f41267b = value;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public x3 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_bottom_sheet_dialog_list_item, parent, false);
        Intrinsics.c(view, "view");
        return new x3(view);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(x3 holder, int i10) {
        Intrinsics.d(holder, "holder");
        holder.a((w3) this.f41267b.get(i10), this.f41266a);
    }
}

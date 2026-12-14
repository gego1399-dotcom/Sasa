package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2736f extends AbstractC2784r0 {
    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC2781q0 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (i10 == 1) {
            View view = from.inflate(R.layout.shake_sdk_component_input, parent, false);
            Intrinsics.c(view, "view");
            return new f3(view);
        }
        if (i10 == 5) {
            View view2 = from.inflate(R.layout.shake_sdk_component_input_validation, parent, false);
            Intrinsics.c(view2, "view");
            return new qa(view2);
        }
        if (i10 != 11) {
            throw new RuntimeException("Component not found");
        }
        View view3 = from.inflate(R.layout.shake_sdk_component_heading, parent, false);
        Intrinsics.c(view3, "view");
        return new w2(view3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractC2781q0 holder, int i10) {
        Intrinsics.d(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 1) {
            Object item = getItem(i10);
            Intrinsics.b(item, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.input.InputComponent");
            ((f3) holder).a((e3) item);
            holder.a();
            return;
        }
        if (itemViewType == 5) {
            Object item2 = getItem(i10);
            Intrinsics.b(item2, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.input.validation.ValidationComponent");
            ((qa) holder).a((pa) item2);
            holder.a();
            return;
        }
        if (itemViewType != 11) {
            return;
        }
        Object item3 = getItem(i10);
        Intrinsics.b(item3, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.heading.HeadingComponent");
        ((w2) holder).a((v2) item3);
        holder.a();
    }
}

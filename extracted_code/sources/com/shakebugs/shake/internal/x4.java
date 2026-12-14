package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.shakebugs.shake.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x4 extends AbstractC2784r0 {
    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC2781q0 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (i10 == 11) {
            View view = from.inflate(R.layout.shake_sdk_component_heading, parent, false);
            Intrinsics.c(view, "view");
            return new w2(view);
        }
        switch (i10) {
            case 0:
                View view2 = from.inflate(R.layout.shake_sdk_component_text, parent, false);
                Intrinsics.c(view2, "view");
                return new f9(view2);
            case 1:
                View view3 = from.inflate(R.layout.shake_sdk_component_input, parent, false);
                Intrinsics.c(view3, "view");
                return new f3(view3);
            case 2:
                View view4 = from.inflate(R.layout.shake_sdk_component_picker, parent, false);
                Intrinsics.c(view4, "view");
                return new z5(view4);
            case 3:
                View view5 = from.inflate(R.layout.shake_sdk_component_logo, parent, false);
                Intrinsics.c(view5, "view");
                return new g4(view5);
            case 4:
                View view6 = from.inflate(R.layout.shake_sdk_component_files, parent, false);
                Intrinsics.c(view6, "view");
                return new C2779p2(view6);
            case 5:
                View view7 = from.inflate(R.layout.shake_sdk_component_input_validation, parent, false);
                Intrinsics.c(view7, "view");
                return new qa(view7);
            case 6:
                View view8 = from.inflate(R.layout.shake_sdk_component_option, parent, false);
                Intrinsics.c(view8, "view");
                return new m5(view8);
            default:
                throw new RuntimeException("Component not found");
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractC2781q0 holder, int i10) {
        Intrinsics.d(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType != 11) {
            switch (itemViewType) {
                case 0:
                    Object item = getItem(i10);
                    Intrinsics.b(item, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.text.TextComponent");
                    ((f9) holder).a((d9) item);
                    holder.a();
                    break;
                case 1:
                    Object item2 = getItem(i10);
                    Intrinsics.b(item2, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.input.InputComponent");
                    ((f3) holder).a((e3) item2);
                    holder.a();
                    break;
                case 2:
                    Object item3 = getItem(i10);
                    Intrinsics.b(item3, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.picker.PickerComponent");
                    ((z5) holder).a((x5) item3);
                    holder.a();
                    break;
                case 3:
                    Object item4 = getItem(i10);
                    Intrinsics.b(item4, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.logo.LogoComponent");
                    ((g4) holder).a((f4) item4);
                    holder.a();
                    break;
                case 4:
                    Object item5 = getItem(i10);
                    Intrinsics.b(item5, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.files.FilesComponent");
                    ((C2779p2) holder).a((C2735e2) item5);
                    holder.a();
                    break;
                case 5:
                    Object item6 = getItem(i10);
                    Intrinsics.b(item6, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.input.validation.ValidationComponent");
                    ((qa) holder).a((pa) item6);
                    holder.a();
                    break;
                case 6:
                    Object item7 = getItem(i10);
                    Intrinsics.b(item7, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.option.OptionComponent");
                    ((m5) holder).a((l5) item7);
                    holder.a();
                    break;
            }
            return;
        }
        Object item8 = getItem(i10);
        Intrinsics.b(item8, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.heading.HeadingComponent");
        ((w2) holder).a((v2) item8);
        holder.a();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractC2781q0 holder, int i10, List payloads) {
        Intrinsics.d(holder, "holder");
        Intrinsics.d(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i10, payloads);
            return;
        }
        if (holder.getItemViewType() == 4) {
            Object obj = payloads.get(0);
            List list = obj instanceof List ? (List) obj : null;
            ArrayList t9 = list != null ? kotlin.collections.q.t(C2747h2.class, list) : null;
            if (t9 != null) {
                ((C2779p2) holder).a(t9);
            }
        }
    }
}

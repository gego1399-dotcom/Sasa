package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.shakebugs.shake.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.h0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2745h0 extends AbstractC2784r0 {
    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC2781q0 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (i10 == 3) {
            View view = from.inflate(R.layout.shake_sdk_component_logo, parent, false);
            Intrinsics.c(view, "view");
            return new g4(view);
        }
        if (i10 == 12) {
            View view2 = from.inflate(R.layout.shake_sdk_component_chat_sender, parent, false);
            Intrinsics.c(view2, "view");
            return new C2729d0(view2);
        }
        if (i10 != 13) {
            throw new RuntimeException("Component not found");
        }
        View view3 = from.inflate(R.layout.shake_sdk_component_chat_recipient, parent, false);
        Intrinsics.c(view3, "view");
        return new C2717a0(view3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractC2781q0 holder, int i10) {
        Intrinsics.d(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 3) {
            Object item = getItem(i10);
            Intrinsics.b(item, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.base.components.logo.LogoComponent");
            ((g4) holder).a((f4) item);
            holder.a();
            return;
        }
        if (itemViewType == 12) {
            Object item2 = getItem(i10);
            Intrinsics.b(item2, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.chat.components.sender.ChatBubbleSenderComponent");
            ((C2729d0) holder).a((C2721b0) item2);
            holder.a();
            return;
        }
        if (itemViewType != 13) {
            return;
        }
        Object item3 = getItem(i10);
        Intrinsics.b(item3, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.chat.components.recipient.ChatBubbleRecipientComponent");
        ((C2717a0) holder).a((C2807y) item3);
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
        if (holder.getItemViewType() == 12) {
            Object obj = payloads.get(0);
            Intrinsics.b(obj, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.chat.components.sender.ChatBubbleSenderComponent");
            ((C2729d0) holder).a((C2721b0) obj);
            holder.a();
        }
    }
}

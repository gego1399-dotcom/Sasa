package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.Attachment;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.i2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2751i2 extends androidx.recyclerview.widget.V {

    /* renamed from: f, reason: collision with root package name */
    public static final a f40652f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private Function0 f40653a;

    /* renamed from: b, reason: collision with root package name */
    private Function1 f40654b;

    /* renamed from: c, reason: collision with root package name */
    private Function1 f40655c;

    /* renamed from: d, reason: collision with root package name */
    private Function1 f40656d;

    /* renamed from: e, reason: collision with root package name */
    private Function1 f40657e;

    /* renamed from: com.shakebugs.shake.internal.i2$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2751i2() {
        super(new C2755j2());
    }

    public final void a(Function0 function0) {
        this.f40653a = function0;
    }

    public final void b(Function1 function1) {
        this.f40657e = function1;
    }

    public final void c(Function1 function1) {
        this.f40654b = function1;
    }

    public final void d(Function1 function1) {
        this.f40656d = function1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemViewType(int i10) {
        return ((C2747h2) getItem(i10)).b();
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public void onBindViewHolder(androidx.recyclerview.widget.G0 holder, int i10) {
        Intrinsics.d(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 0) {
            ((C2731d2) holder).a(this.f40653a);
            return;
        }
        if (itemViewType == 1) {
            Object item = getItem(i10);
            Intrinsics.b(item, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.files.FilesImageItem");
            ((C2743g2) holder).a(((C2739f2) item).c());
        } else if (itemViewType == 2) {
            Object item2 = getItem(i10);
            Intrinsics.b(item2, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.files.FilesVideoItem");
            ((C2775o2) holder).a(((C2771n2) item2).c());
        } else {
            if (itemViewType != 3) {
                return;
            }
            Object item3 = getItem(i10);
            Intrinsics.b(item3, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.files.FilesOtherItem");
            ((C2763l2) holder).a(((C2759k2) item3).c());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public androidx.recyclerview.widget.G0 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.d(parent, "parent");
        if (i10 == 0) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_item_file_button, parent, false);
            Intrinsics.c(view, "view");
            return new C2731d2(view);
        }
        if (i10 == 1) {
            View view2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_item_file_image, parent, false);
            Intrinsics.c(view2, "view");
            return new C2743g2(view2, this.f40655c, this.f40654b);
        }
        if (i10 == 2) {
            View view3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_item_file_video, parent, false);
            Intrinsics.c(view3, "view");
            return new C2775o2(view3, this.f40656d, this.f40654b);
        }
        if (i10 != 3) {
            throw new RuntimeException("Cannot recognize item type.");
        }
        View view4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.shake_sdk_item_file_other, parent, false);
        Intrinsics.c(view4, "view");
        return new C2763l2(view4, this.f40657e, this.f40654b);
    }

    public final void a(Function1 function1) {
        this.f40655c = function1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public void onBindViewHolder(androidx.recyclerview.widget.G0 holder, int i10, List payloads) {
        Intrinsics.d(holder, "holder");
        Intrinsics.d(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i10, payloads);
            return;
        }
        if (holder.getItemViewType() == 1) {
            C2743g2 c2743g2 = (C2743g2) holder;
            Object obj = payloads.get(0);
            Attachment attachment = obj instanceof Attachment ? (Attachment) obj : null;
            if (attachment != null) {
                c2743g2.a(attachment);
            }
        }
        if (holder.getItemViewType() == 2) {
            C2775o2 c2775o2 = (C2775o2) holder;
            Object obj2 = payloads.get(0);
            Attachment attachment2 = obj2 instanceof Attachment ? (Attachment) obj2 : null;
            if (attachment2 != null) {
                c2775o2.a(attachment2);
            }
        }
        if (holder.getItemViewType() == 3) {
            C2763l2 c2763l2 = (C2763l2) holder;
            Object obj3 = payloads.get(0);
            Attachment attachment3 = obj3 instanceof Attachment ? (Attachment) obj3 : null;
            if (attachment3 != null) {
                c2763l2.a(attachment3);
            }
        }
    }
}

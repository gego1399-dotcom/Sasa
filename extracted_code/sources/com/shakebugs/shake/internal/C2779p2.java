package com.shakebugs.shake.internal;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.AbstractC1381o0;
import androidx.recyclerview.widget.RecyclerView;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.helpers.SpeedyLinearLayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.p2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2779p2 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public C2735e2 f40953b;

    /* renamed from: c, reason: collision with root package name */
    private final RecyclerView f40954c;

    /* renamed from: d, reason: collision with root package name */
    private final SpeedyLinearLayoutManager f40955d;

    /* renamed from: e, reason: collision with root package name */
    private final C2751i2 f40956e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2779p2(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.shake_sdk_recycler_files);
        this.f40954c = recyclerView;
        SpeedyLinearLayoutManager speedyLinearLayoutManager = new SpeedyLinearLayoutManager(itemView.getContext(), 0, false);
        this.f40955d = speedyLinearLayoutManager;
        C2751i2 c2751i2 = new C2751i2();
        this.f40956e = c2751i2;
        recyclerView.setLayoutManager(speedyLinearLayoutManager);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(c2751i2);
    }

    public final void a(C2735e2 c2735e2) {
        Intrinsics.d(c2735e2, "<set-?>");
        this.f40953b = c2735e2;
    }

    public final C2735e2 c() {
        C2735e2 c2735e2 = this.f40953b;
        if (c2735e2 != null) {
            return c2735e2;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        this.f40956e.a(c().e());
        this.f40956e.c(c().h());
        this.f40956e.a(c().f());
        this.f40956e.d(c().i());
        this.f40956e.b(c().g());
        a(c().d());
    }

    public final void a(List fileItems) {
        Intrinsics.d(fileItems, "fileItems");
        c().a(fileItems);
        boolean z5 = this.f40956e.getItemCount() < fileItems.size();
        this.f40956e.submitList(fileItems);
        if (z5) {
            RecyclerView recyclerView = this.f40954c;
            int itemCount = this.f40956e.getItemCount();
            if (recyclerView.f22159x) {
                return;
            }
            AbstractC1381o0 abstractC1381o0 = recyclerView.n;
            if (abstractC1381o0 == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                abstractC1381o0.smoothScrollToPosition(recyclerView, recyclerView.f22120W0, itemCount);
            }
        }
    }
}

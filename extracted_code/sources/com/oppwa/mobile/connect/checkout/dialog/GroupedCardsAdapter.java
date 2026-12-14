package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.G0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public class GroupedCardsAdapter extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f38923a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f38924b;

    /* renamed from: c, reason: collision with root package name */
    private b f38925c;

    /* renamed from: d, reason: collision with root package name */
    private GroupedCardsItemAdapter f38926d;

    public static class a extends G0 {

        /* renamed from: a, reason: collision with root package name */
        RecyclerView f38927a;

        public a(View view) {
            super(view);
            this.f38927a = (RecyclerView) view.findViewById(R.id.card_brands_recycler_view);
        }
    }

    public interface b {
        void a(String str);
    }

    public GroupedCardsAdapter(Context context, String[] strArr) {
        this.f38923a = context;
        this.f38924b = strArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public void onBindViewHolder(G0 g02, int i10) {
        a aVar = (a) g02;
        aVar.f38927a.setLayoutManager(new GridLayoutManager(a(this.f38923a)));
        GroupedCardsItemAdapter groupedCardsItemAdapter = new GroupedCardsItemAdapter(this.f38923a, this.f38924b);
        this.f38926d = groupedCardsItemAdapter;
        aVar.f38927a.setAdapter(groupedCardsItemAdapter);
        aVar.f38927a.suppressLayout(true);
        aVar.itemView.setOnClickListener(new n0(3, this));
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public G0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(this.f38923a).inflate(R.layout.opp_item_grouped_cards, viewGroup, false));
    }

    public void setListener(b bVar) {
        this.f38925c = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        b bVar = this.f38925c;
        if (bVar != null) {
            bVar.a("CARD");
        }
    }

    public GroupedCardsItemAdapter a() {
        return this.f38926d;
    }

    private static int a(Context context) {
        Resources resources = context.getResources();
        return resources.getDisplayMetrics().widthPixels / ((((int) resources.getDimension(R.dimen.card_brand_logo_padding)) * 2) + ((int) resources.getDimension(R.dimen.card_brand_logo_width)));
    }
}

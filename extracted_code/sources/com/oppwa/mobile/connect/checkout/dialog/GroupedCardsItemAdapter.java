package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.G0;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public class GroupedCardsItemAdapter extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f38928a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f38929b;

    public static class ViewHolder extends G0 {

        /* renamed from: a, reason: collision with root package name */
        ImageView f38930a;

        /* renamed from: b, reason: collision with root package name */
        ProgressBar f38931b;

        public ViewHolder(View view) {
            super(view);
            this.f38930a = (ImageView) view.findViewById(R.id.grouped_cards_item_image);
            this.f38931b = (ProgressBar) view.findViewById(R.id.loading_panel);
        }
    }

    public GroupedCardsItemAdapter(Context context, String[] strArr) {
        this.f38928a = strArr;
        this.f38929b = context;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f38928a.length;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public void onBindViewHolder(ViewHolder viewHolder, int i10) {
        viewHolder.f38931b.setVisibility(0);
        String str = this.f38928a[i10];
        Bitmap image = ImageLoader.getInstance(this.f38929b).getImage(str);
        String b7 = C2697g.b(this.f38929b, str);
        if (image != null) {
            viewHolder.f38931b.setVisibility(8);
            viewHolder.f38930a.setImageBitmap(image);
            viewHolder.f38930a.setContentDescription(b7);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(this.f38929b).inflate(R.layout.opp_item_card, viewGroup, false));
    }
}

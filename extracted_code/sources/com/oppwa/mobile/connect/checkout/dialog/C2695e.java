package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.G0;
import com.oppwa.mobile.connect.R;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2695e extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39108a;

    /* renamed from: b, reason: collision with root package name */
    private String[] f39109b;

    /* renamed from: c, reason: collision with root package name */
    private a f39110c;

    /* renamed from: d, reason: collision with root package name */
    private int f39111d = 0;

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.e$a */
    public interface a {
        void onCardBrandSelected(String str);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.e$b */
    public static class b extends G0 {

        /* renamed from: a, reason: collision with root package name */
        ImageView f39112a;

        /* renamed from: b, reason: collision with root package name */
        ProgressBar f39113b;

        /* renamed from: c, reason: collision with root package name */
        RelativeLayout f39114c;

        public b(View view) {
            super(view);
            this.f39112a = (ImageView) view.findViewById(R.id.card_brand_logo);
            this.f39113b = (ProgressBar) view.findViewById(R.id.loading_panel);
            this.f39114c = (RelativeLayout) view.findViewById(R.id.card_brand_border);
        }
    }

    public C2695e(Context context, String[] strArr) {
        this.f39108a = context;
        this.f39109b = strArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f39109b.length;
    }

    public void a(a aVar) {
        this.f39110c = aVar;
    }

    public void a(String[] strArr) {
        this.f39109b = strArr;
    }

    public void a(String str) {
        String[] strArr = this.f39109b;
        int length = strArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length && !strArr[i11].equals(str); i11++) {
            i10++;
        }
        this.f39111d = i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(this.f39108a).inflate(R.layout.opp_item_card_brands, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        bVar.f39113b.setVisibility(0);
        String str = this.f39109b[i10];
        Bitmap image = ImageLoader.getInstance(this.f39108a).getImage(str);
        String b7 = C2697g.b(this.f39108a, str);
        if (image != null) {
            bVar.f39112a.setImageBitmap(image);
            bVar.f39113b.setVisibility(8);
        }
        bVar.itemView.setOnClickListener(new I(2, this, bVar));
        if (i10 == this.f39111d) {
            bVar.f39114c.setSelected(true);
            View view = bVar.itemView;
            StringBuilder o3 = j0.f.o(b7, " ");
            o3.append(this.f39108a.getString(R.string.checkout_layout_text_selected));
            view.setContentDescription(o3.toString());
        } else {
            bVar.f39114c.setSelected(false);
            bVar.itemView.setContentDescription(b7);
        }
        bVar.itemView.setTag(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, View view) {
        this.f39111d = bVar.getAdapterPosition();
        notifyDataSetChanged();
        a aVar = this.f39110c;
        if (aVar != null) {
            aVar.onCardBrandSelected(this.f39109b[this.f39111d]);
        }
    }
}

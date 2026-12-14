package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.G0;
import com.oppwa.mobile.connect.R;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2712w extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39260a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f39261b;

    /* renamed from: c, reason: collision with root package name */
    private final Bundle f39262c;

    /* renamed from: d, reason: collision with root package name */
    private a f39263d;

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.w$a */
    public interface a {
        void a(String str);
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.w$b */
    public static class b extends G0 {

        /* renamed from: a, reason: collision with root package name */
        ImageView f39264a;

        /* renamed from: b, reason: collision with root package name */
        TextView f39265b;

        /* renamed from: c, reason: collision with root package name */
        ProgressBar f39266c;

        public b(View view) {
            super(view);
            this.f39264a = (ImageView) view.findViewById(R.id.payment_brand_image);
            this.f39265b = (TextView) view.findViewById(R.id.payment_brand_title);
            this.f39266c = (ProgressBar) view.findViewById(R.id.loading_panel);
        }
    }

    public C2712w(Context context, String[] strArr, Bundle bundle) {
        this.f39260a = context;
        this.f39261b = strArr;
        this.f39262c = bundle;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f39261b.length;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(this.f39260a).inflate(R.layout.opp_item_payment_brand, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        bVar.f39266c.setVisibility(0);
        String str = this.f39261b[i10];
        Bitmap image = ImageLoader.getInstance(this.f39260a).getImage(str);
        if (image != null) {
            bVar.f39266c.setVisibility(8);
            bVar.f39264a.setImageBitmap(image);
        }
        String a2 = a(this.f39260a, str);
        bVar.f39265b.setText(a2);
        bVar.itemView.setContentDescription(a2);
        bVar.itemView.setOnClickListener(new I(3, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, View view) {
        a aVar = this.f39263d;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public void a(a aVar) {
        this.f39263d = aVar;
    }

    private String a(Context context, String str) {
        int c2 = C2697g.c(context, str);
        if (c2 != 0) {
            return context.getString(c2);
        }
        String string = this.f39262c.getString(str);
        return (string == null || string.isEmpty()) ? Utils.formatPaymentBrandString(str) : string;
    }
}

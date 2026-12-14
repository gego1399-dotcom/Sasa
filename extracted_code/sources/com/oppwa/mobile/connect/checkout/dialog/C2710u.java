package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2710u extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private final b[] f39247a;

    /* renamed from: b, reason: collision with root package name */
    private final LayoutInflater f39248b;

    /* renamed from: c, reason: collision with root package name */
    private int f39249c;

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.u$b */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        String f39250a;

        /* renamed from: b, reason: collision with root package name */
        String f39251b;

        public b(String str, String str2) {
            this.f39250a = str;
            this.f39251b = str2;
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.u$c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        TextView f39252a;

        /* renamed from: b, reason: collision with root package name */
        ImageView f39253b;

        private c() {
        }
    }

    public C2710u(Context context, b[] bVarArr) {
        this.f39247a = bVarArr;
        this.f39248b = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public int a() {
        return this.f39249c;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f39247a.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.f39247a[i10];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        c cVar;
        if (view == null) {
            view = this.f39248b.inflate(R.layout.opp_item_payment_info, viewGroup, false);
            cVar = new c();
            cVar.f39252a = (TextView) view.findViewById(R.id.text_view);
            cVar.f39253b = (ImageView) view.findViewById(R.id.mark_image_view);
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        cVar.f39252a.setText(this.f39247a[i10].f39250a);
        if (i10 == this.f39249c) {
            cVar.f39253b.setVisibility(0);
            return view;
        }
        cVar.f39253b.setVisibility(4);
        return view;
    }

    public void a(int i10) {
        this.f39249c = i10;
    }
}

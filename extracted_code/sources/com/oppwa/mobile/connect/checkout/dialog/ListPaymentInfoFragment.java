package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.C2710u;

/* loaded from: classes4.dex */
public abstract class ListPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    protected ListView f38996o;

    /* renamed from: p, reason: collision with root package name */
    protected C2710u f38997p;

    /* renamed from: q, reason: collision with root package name */
    protected RelativeLayout f38998q;

    /* renamed from: r, reason: collision with root package name */
    protected RelativeLayout f38999r;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AdapterView adapterView, View view, int i10, long j10) {
        this.f38997p.a(i10);
        this.f38997p.notifyDataSetChanged();
    }

    public abstract C2710u.b[] e();

    public String f() {
        return ((C2710u.b) this.f38996o.getItemAtPosition(this.f38997p.a())).f39251b;
    }

    public void g() {
        this.f38999r.setVisibility(0);
        this.f38998q.setVisibility(8);
    }

    public void h() {
        this.f39032l.setVisibility(8);
    }

    public void i() {
        C2710u c2710u = new C2710u(getContext(), e());
        this.f38997p = c2710u;
        this.f38996o.setAdapter((ListAdapter) c2710u);
        this.f38996o.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oppwa.mobile.connect.checkout.dialog.g0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                ListPaymentInfoFragment.this.a(adapterView, view, i10, j10);
            }
        });
        this.f38997p.a(0);
    }

    public void j() {
        this.f38999r.setVisibility(8);
        this.f38998q.setVisibility(0);
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_list_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38996o = (ListView) view.findViewById(R.id.list_view);
        this.f38998q = (RelativeLayout) view.findViewById(R.id.list_payment_info_view);
        this.f38999r = (RelativeLayout) view.findViewById(R.id.progress_view);
    }
}

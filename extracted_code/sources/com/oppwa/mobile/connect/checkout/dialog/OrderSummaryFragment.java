package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public class OrderSummaryFragment extends BaseFragment {

    /* renamed from: d, reason: collision with root package name */
    private LayoutInflater f39017d;

    /* renamed from: e, reason: collision with root package name */
    private OrderSummary f39018e;

    /* renamed from: f, reason: collision with root package name */
    private String f39019f;

    private View a(String str, String str2) {
        LinearLayout linearLayout = (LinearLayout) this.f39017d.inflate(R.layout.opp_item_order_details, (ViewGroup) null);
        TextView textView = (TextView) linearLayout.findViewById(R.id.order_item_title);
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.order_item_amount);
        textView.setText(str);
        textView2.setText(str2);
        return linearLayout;
    }

    private void b(View view) {
        ((TextView) view.findViewById(R.id.total_amount_value)).setText(Utils.getFormattedAmount(this.f39018e.getOrderTotal().doubleValue(), this.f39019f));
        LinkedHashMap<String, Double> orderItems = this.f39018e.getOrderItems();
        if (orderItems.isEmpty()) {
            view.findViewById(R.id.total_amount_divider).setVisibility(8);
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.order_details_layout);
        for (String str : orderItems.keySet()) {
            Double d7 = orderItems.get(str);
            if (d7 != null) {
                linearLayout.addView(a(str, Utils.getFormattedAmount(d7.doubleValue(), this.f39019f)));
            }
        }
    }

    private void c(View view) {
        ((TextView) view.findViewById(R.id.card_description)).setText(this.f39018e.getPaymentDetails());
        ((ImageView) view.findViewById(R.id.brand_logo)).setImageBitmap(ImageLoader.getInstance(getContext()).getImage(this.f39018e.getPaymentBrand()));
    }

    private void d(View view) {
        Button button = (Button) view.findViewById(R.id.payment_button);
        button.setText(R.string.checkout_layout_text_pay);
        button.setOnClickListener(new n0(4, this));
    }

    private void e(View view) {
        if (TextUtils.isEmpty(this.f39018e.getShippingInfo())) {
            view.findViewById(R.id.shipping_address_layout).setVisibility(8);
        } else {
            ((TextView) view.findViewById(R.id.shipping_address)).setText(this.f39018e.getShippingInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        getParentFragmentManager().a0(new Bundle(), OrderSummaryFragment.class.getName());
    }

    public static OrderSummaryFragment newInstance(OrderSummary orderSummary, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(CheckoutActivity.EXTRA_ORDER_SUMMARY, orderSummary);
        bundle.putString("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CURRENCY", str);
        OrderSummaryFragment orderSummaryFragment = new OrderSummaryFragment();
        orderSummaryFragment.setArguments(bundle);
        return orderSummaryFragment;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f39018e = (OrderSummary) arguments.getParcelable(CheckoutActivity.EXTRA_ORDER_SUMMARY);
            this.f39019f = arguments.getString("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CURRENCY");
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f39017d = layoutInflater;
        return layoutInflater.inflate(R.layout.opp_fragment_order_summary, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38813a.setText(R.string.checkout_order_review);
        c(view);
        e(view);
        b(view);
        d(view);
    }
}

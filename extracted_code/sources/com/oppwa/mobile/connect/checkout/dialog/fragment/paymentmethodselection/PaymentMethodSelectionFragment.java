package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.dialog.Utils;
import com.oppwa.mobile.connect.checkout.dialog.fragment.CheckoutFragment;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponent;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction;
import com.oppwa.mobile.connect.databinding.OppwaPaymentMethodSelectionFragmentBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/* loaded from: classes4.dex */
public class PaymentMethodSelectionFragment extends CheckoutFragment<OppwaPaymentMethodSelectionFragmentBinding> implements PaymentMethodSelectionUiComponent {

    /* renamed from: b, reason: collision with root package name */
    private final List<a<?>> f39168b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction, String str) {
        a(paymentMethodSelectionUiComponentInteraction.getCheckoutInfo().getAmount(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction r7) {
        /*
            r6 = this;
            com.oppwa.mobile.connect.checkout.meta.PaymentMethod[] r0 = r7.getPaymentMethods()
            com.oppwa.mobile.connect.checkout.meta.PaymentMethod[] r1 = r6.b(r0)
            int r2 = r1.length
            r3 = 1
            r4 = 0
            if (r2 <= 0) goto L12
            r6.b(r1, r7)
            r1 = r3
            goto L13
        L12:
            r1 = r4
        L13:
            com.oppwa.mobile.connect.checkout.meta.CheckoutSettings r2 = r7.getCheckoutSettings()
            com.oppwa.mobile.connect.checkout.meta.CheckoutCardBrandsDisplayMode r2 = r2.getCardBrandsDisplayMode()
            com.oppwa.mobile.connect.checkout.meta.CheckoutCardBrandsDisplayMode r5 = com.oppwa.mobile.connect.checkout.meta.CheckoutCardBrandsDisplayMode.GROUPED
            if (r2 != r5) goto L2b
            com.oppwa.mobile.connect.checkout.meta.PaymentMethod[] r2 = r6.a(r0)
            int r5 = r2.length
            if (r5 <= 0) goto L2b
            r6.a(r2, r7)
            r2 = r3
            goto L2c
        L2b:
            r2 = r4
        L2c:
            com.oppwa.mobile.connect.checkout.meta.PaymentMethod[] r0 = r6.a(r0, r2)
            int r5 = r0.length
            if (r5 <= 0) goto L3c
            if (r1 != 0) goto L39
            if (r2 == 0) goto L38
            goto L39
        L38:
            r3 = r4
        L39:
            r6.a(r0, r7, r3)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection.PaymentMethodSelectionFragment.b(com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentMethod[] c(int i10) {
        return new PaymentMethod[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(PaymentMethod paymentMethod) {
        return true;
    }

    private void e() {
        Iterator<a<?>> it = this.f39168b.iterator();
        while (it.hasNext()) {
            ImageLoader.getInstance(requireContext()).removeListener(it.next());
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppwaPaymentMethodSelectionFragmentBinding inflate = OppwaPaymentMethodSelectionFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.f39126a = inflate;
        return inflate.getRoot();
    }

    @Override // androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        c();
    }

    @Override // androidx.fragment.app.I
    public void onStop() {
        super.onStop();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(PaymentMethod paymentMethod) {
        return !paymentMethod.isCard();
    }

    private int d() {
        return requireContext().getResources().getDisplayMetrics().widthPixels / ((int) requireContext().getResources().getDimension(R.dimen.oppwa_checkout_grouped_cards_grid_item_width));
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponent
    public void onUiComponentCreated(PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction) {
        a(paymentMethodSelectionUiComponentInteraction);
        if (paymentMethodSelectionUiComponentInteraction.getCheckoutSettings().isTotalAmountRequired()) {
            Optional.ofNullable(paymentMethodSelectionUiComponentInteraction.getCheckoutInfo().getCurrencyCode()).ifPresent(new Cg.f(2, this, paymentMethodSelectionUiComponentInteraction));
        }
        b(paymentMethodSelectionUiComponentInteraction);
    }

    private void a(final PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction) {
        b().header.title.setText(R.string.checkout_layout_text_select_payment_method);
        b().header.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodSelectionUiComponentInteraction.this.closeCheckout();
            }
        });
    }

    private void c() {
        Iterator<a<?>> it = this.f39168b.iterator();
        while (it.hasNext()) {
            ImageLoader.getInstance(requireContext()).addListener(it.next());
        }
    }

    private void a(double d7, String str) {
        b().totalAmountView.setVisibility(0);
        b().totalAmountValue.setText(Utils.getFormattedAmount(d7, str));
    }

    private PaymentMethod[] a(PaymentMethod[] paymentMethodArr) {
        return (PaymentMethod[]) Stream.of((Object[]) paymentMethodArr).filter(new e(0)).toArray(new f(1));
    }

    private PaymentMethod[] b(PaymentMethod[] paymentMethodArr) {
        return (PaymentMethod[]) Stream.of((Object[]) paymentMethodArr).filter(new e(4)).toArray(new f(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(PaymentMethod paymentMethod) {
        return !paymentMethod.isToken() && paymentMethod.isCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentMethod[] a(int i10) {
        return new PaymentMethod[i10];
    }

    private PaymentMethod[] a(PaymentMethod[] paymentMethodArr, boolean z5) {
        e eVar;
        Stream filter = Stream.of((Object[]) paymentMethodArr).filter(new e(1));
        if (z5) {
            eVar = new e(2);
        } else {
            eVar = new e(3);
        }
        return (PaymentMethod[]) filter.filter(eVar).toArray(new f(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(PaymentMethod paymentMethod) {
        return !paymentMethod.isToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentMethod[] b(int i10) {
        return new PaymentMethod[i10];
    }

    private void b(PaymentMethod[] paymentMethodArr, PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction) {
        b().paymentTokensSectionTitle.setVisibility(0);
        b().paymentTokensSectionTitle.setAllCaps(true);
        Objects.requireNonNull(paymentMethodSelectionUiComponentInteraction);
        d dVar = new d(paymentMethodArr, new g(paymentMethodSelectionUiComponentInteraction));
        b().paymentTokensRecyclerView.setAdapter(dVar);
        this.f39168b.add(dVar);
    }

    private void a(PaymentMethod[] paymentMethodArr, PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction) {
        requireContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(d());
        b().paymentCardsBrandSectionTitle.setVisibility(0);
        b().paymentCardsBrandSectionTitle.setAllCaps(true);
        Objects.requireNonNull(paymentMethodSelectionUiComponentInteraction);
        b bVar = new b(paymentMethodArr, new g(paymentMethodSelectionUiComponentInteraction));
        b().paymentCardsBrandsRecyclerView.setLayoutManager(gridLayoutManager);
        b().paymentCardsBrandsRecyclerView.setAdapter(bVar);
        this.f39168b.add(bVar);
    }

    private void a(PaymentMethod[] paymentMethodArr, PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction, boolean z5) {
        if (z5) {
            b().paymentBrandSectionTitle.setVisibility(0);
            b().paymentBrandSectionTitle.setAllCaps(true);
        }
        Objects.requireNonNull(paymentMethodSelectionUiComponentInteraction);
        c cVar = new c(paymentMethodArr, new g(paymentMethodSelectionUiComponentInteraction));
        b().paymentBrandsRecyclerView.setAdapter(cVar);
        this.f39168b.add(cVar);
    }
}

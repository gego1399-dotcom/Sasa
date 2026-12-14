package com.oppwa.mobile.connect.checkout.uicomponent;

import Ag.c;
import Rh.J;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1303f0;
import androidx.fragment.app.C1292a;
import androidx.fragment.app.I;
import androidx.fragment.app.W;
import androidx.fragment.app.k0;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponent;
import com.oppwa.mobile.connect.databinding.OppwaUiComponentContainerFragmentBinding;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class UiComponentContainer<T extends UiComponent<? extends UiComponentInteraction>> extends I implements UiComponentInteraction {
    public static final String ARG_CHECKOUT_INFO = "checkoutInfo";
    public static final String ARG_CHECKOUT_SETTINGS = "checkoutSettings";
    public static final String ARG_UI_COMPONENT_CLASS_NAME = "uiComponentClassName";
    public static final String RESULT_CANCELLED = "cancelled";
    public static final String RESULT_ERROR = "error";

    /* renamed from: a, reason: collision with root package name */
    protected T f39377a;

    /* renamed from: b, reason: collision with root package name */
    private OppwaUiComponentContainerFragmentBinding f39378b;

    /* renamed from: c, reason: collision with root package name */
    private CheckoutSettings f39379c;

    /* renamed from: d, reason: collision with root package name */
    private CheckoutInfo f39380d;

    public class a extends AbstractC1303f0 {
        public a() {
        }

        @Override // androidx.fragment.app.AbstractC1303f0
        public void onFragmentViewCreated(k0 k0Var, I i10, View view, Bundle bundle) {
            if (i10 == UiComponentContainer.this.f39377a) {
                k0Var.g0(this);
                UiComponentContainer.this.i();
            }
        }
    }

    private void a(boolean z5) throws ClassNotFoundException {
        if (!z5) {
            Class asSubclass = Class.forName(k()).asSubclass(I.class);
            k0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            C1292a c1292a = new C1292a(childFragmentManager);
            c1292a.e(a(), c1292a.d(asSubclass, null), null, 1);
            c1292a.f21633r = true;
            if (c1292a.f21626i) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c1292a.f21627j = false;
            c1292a.f21475t.A(c1292a, false);
        }
        this.f39377a = a(getChildFragmentManager().C(a()));
        k0 childFragmentManager2 = getChildFragmentManager();
        AbstractC1303f0 cb2 = b();
        J j10 = childFragmentManager2.f21545p;
        j10.getClass();
        Intrinsics.d(cb2, "cb");
        ((CopyOnWriteArrayList) j10.f14493c).add(new W(cb2));
    }

    private AbstractC1303f0 b() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException c() {
        return new IllegalStateException("Missing UI Component fragment.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException d() {
        return new IllegalStateException("Missing checkout info.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException e() {
        return new IllegalStateException("Missing checkout settings.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException f() {
        return new IllegalStateException("Missing fragment container.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException g() {
        return new IllegalStateException("Missing UI Component.");
    }

    public static String getRequestKey() {
        return UiComponentContainer.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException h() {
        return new IllegalStateException("Missing UI Component class name.");
    }

    private String k() {
        return (String) Optional.ofNullable(requireArguments().getString(ARG_UI_COMPONENT_CLASS_NAME)).orElseThrow(new c(22));
    }

    public CheckoutInfo getCheckoutInfo() {
        return (CheckoutInfo) Optional.ofNullable(this.f39380d).orElseThrow(new c(19));
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentInteraction
    public CheckoutSettings getCheckoutSettings() {
        return (CheckoutSettings) Optional.ofNullable(this.f39379c).orElseThrow(new c(20));
    }

    public abstract void i();

    public T j() {
        return (T) Optional.ofNullable(this.f39377a).orElseThrow(new c(21));
    }

    public void l() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(RESULT_CANCELLED, true);
        a(getRequestKey(), bundle);
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppwaUiComponentContainerFragmentBinding inflate = OppwaUiComponentContainerFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.f39378b = inflate;
        return inflate.getRoot();
    }

    @Override // androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39379c = (CheckoutSettings) requireArguments().getParcelable("checkoutSettings");
        this.f39380d = (CheckoutInfo) requireArguments().getParcelable("checkoutInfo");
        try {
            a(bundle != null);
        } catch (Exception e10) {
            a(PaymentError.getUiComponentError(e10.toString()));
        }
    }

    private T a(I i10) {
        return (T) Optional.ofNullable(i10).orElseThrow(new c(17));
    }

    public void a(PaymentError paymentError) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(RESULT_ERROR, paymentError);
        a(getRequestKey(), bundle);
    }

    public void a(String str, Bundle bundle) {
        getParentFragmentManager().a0(bundle, str);
    }

    private int a() {
        return ((Integer) Optional.ofNullable(this.f39378b).map(new Ag.a(22)).orElseThrow(new c(18))).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer a(OppwaUiComponentContainerFragmentBinding oppwaUiComponentContainerFragmentBinding) {
        return Integer.valueOf(oppwaUiComponentContainerFragmentBinding.uiComponentContainer.getId());
    }
}

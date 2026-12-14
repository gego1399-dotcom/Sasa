package com.oppwa.mobile.connect.checkout.dialog;

import Rj.InterfaceC0848d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.meta.CheckoutCardBrandsDisplayMode;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.token.Token;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class PaymentMethodSelectionFragment extends BaseFragment implements ImageLoader.Listener {

    /* renamed from: d, reason: collision with root package name */
    private Token[] f39034d;

    /* renamed from: e, reason: collision with root package name */
    private String[] f39035e;

    /* renamed from: f, reason: collision with root package name */
    private String[] f39036f;

    /* renamed from: g, reason: collision with root package name */
    private String[] f39037g;

    /* renamed from: h, reason: collision with root package name */
    private CheckoutInfo f39038h;

    /* renamed from: i, reason: collision with root package name */
    private CheckoutSettings f39039i;

    /* renamed from: j, reason: collision with root package name */
    private BrandsValidation f39040j;

    /* renamed from: k, reason: collision with root package name */
    private C2712w f39041k;

    /* renamed from: l, reason: collision with root package name */
    private GroupedCardsAdapter f39042l;
    private a0 m;
    protected CheckoutViewModel n;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        a(str, (Token) null);
    }

    private void c(View view) {
        TextView textView = (TextView) view.findViewById(R.id.payment_cards_brand_section_title);
        textView.setVisibility(0);
        textView.setText(textView.getText().toString().toUpperCase());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.payment_cards_brands_recycler_view);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        this.f39042l = new GroupedCardsAdapter(getContext(), this.f39036f);
        linearLayoutManager.setOrientation(1);
        recyclerView.setHasFixedSize(true);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.f39042l);
        this.f39042l.setListener(new i0(this, 1));
    }

    private void d(View view) {
        if (this.f39036f.length > 0) {
            c(view);
        }
        if (this.f39037g.length > 0) {
            e(view);
        }
    }

    private void e(View view) {
        a(view, this.f39037g);
    }

    private void f(View view) {
        a(view, this.f39035e);
    }

    private void g(View view) {
        Token[] tokenArr = this.f39034d;
        if (tokenArr != null && tokenArr.length > 0) {
            TextView textView = (TextView) view.findViewById(R.id.payment_tokens_section_title);
            textView.setVisibility(0);
            textView.setText(textView.getText().toString().toUpperCase());
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.payment_tokens_recycler_view);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        this.m = new a0(getContext(), this.f39034d, Utils.getScreenWidth(getActivity()));
        linearLayoutManager.setOrientation(0);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.m);
        this.m.a(new i0(this, 2));
    }

    private void h(View view) {
        view.findViewById(R.id.total_amount_view).setVisibility(0);
        TextView textView = (TextView) view.findViewById(R.id.total_amount_header);
        TextView textView2 = (TextView) view.findViewById(R.id.total_amount_value);
        textView.setText(getString(R.string.checkout_layout_text_total_amount));
        textView2.setText(Utils.getFormattedAmount(this.f39038h.getAmount(), this.f39038h.getCurrencyCode()));
    }

    public static PaymentMethodSelectionFragment newInstance(C2714y c2714y) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_PAYMENT_METHODS", c2714y);
        PaymentMethodSelectionFragment paymentMethodSelectionFragment = new PaymentMethodSelectionFragment();
        paymentMethodSelectionFragment.setArguments(bundle);
        return paymentMethodSelectionFragment;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.fragment.app.N owner = requireActivity();
        Intrinsics.d(owner, "owner");
        androidx.lifecycle.m0 store = owner.getViewModelStore();
        androidx.lifecycle.i0 factory = owner.getDefaultViewModelProviderFactory();
        AbstractC4845c defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(factory, "factory");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(CheckoutViewModel.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.n = (CheckoutViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C2714y c2714y;
        this.f39039i = this.n.requireCheckoutSettings();
        this.f39038h = this.n.requireCheckoutInfo();
        this.f39040j = this.n.requireBrandsValidation();
        Bundle arguments = getArguments();
        if (arguments != null && (c2714y = (C2714y) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_PAYMENT_METHODS")) != null) {
            this.f39034d = c2714y.d();
            this.f39035e = c2714y.c();
            b();
        }
        return layoutInflater.inflate(R.layout.opp_fragment_payment_method_selection, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.ImageLoader.Listener
    public void onImageLoaded(String str) {
        if (this.m != null) {
            int i10 = 0;
            for (Token token : this.f39034d) {
                if (token.getPaymentBrand().equals(str)) {
                    this.m.notifyItemChanged(i10);
                }
                i10++;
            }
        }
        if (this.f39041k != null) {
            int i11 = 0;
            for (String str2 : c() ? this.f39037g : this.f39035e) {
                if (str2.equalsIgnoreCase(str)) {
                    this.f39041k.notifyItemChanged(i11);
                }
                i11++;
            }
        }
        if (this.f39042l != null) {
            int i12 = 0;
            for (String str3 : this.f39036f) {
                if (str3.equals(str)) {
                    if (this.f39042l.a() != null) {
                        this.f39042l.a().notifyItemChanged(i12);
                    }
                    this.f39042l.notifyItemChanged(0);
                }
                i12++;
            }
        }
    }

    @Override // androidx.fragment.app.I
    public void onPause() {
        super.onPause();
        ImageLoader.getInstance(requireContext()).removeListener(this);
    }

    @Override // androidx.fragment.app.I
    public void onResume() {
        super.onResume();
        ImageLoader.getInstance(requireContext()).addListener(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        C2696f U10;
        super.onViewCreated(view, bundle);
        this.f38813a.setText(R.string.checkout_layout_text_select_payment_method);
        if (this.f39034d != null) {
            g(view);
        }
        if (this.f39035e != null) {
            if (c()) {
                d(view);
            } else {
                f(view);
            }
        }
        if (this.f39039i.isTotalAmountRequired() && this.f39038h != null) {
            h(view);
        }
        androidx.fragment.app.N activity = getActivity();
        if (activity == null || !(activity instanceof CheckoutActivity) || Utils.isScreenOrientationLandscape(getActivity()) || (U10 = ((CheckoutActivity) getActivity()).U()) == null) {
            return;
        }
        view.post(new j0(this, view, U10, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Token token) {
        a(token.getPaymentBrand(), token);
    }

    private void b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : this.f39035e) {
            if (this.f39040j.isCardBrand(str)) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        this.f39036f = (String[]) arrayList.toArray(new String[0]);
        this.f39037g = (String[]) arrayList2.toArray(new String[0]);
    }

    private void a(View view, String[] strArr) {
        Token[] tokenArr = this.f39034d;
        boolean z5 = tokenArr != null && tokenArr.length > 0;
        boolean z6 = this.f39036f.length > 0 && c();
        if (z5 || z6) {
            TextView textView = (TextView) view.findViewById(R.id.payment_brand_section_title);
            textView.setVisibility(0);
            textView.setText(textView.getText().toString().toUpperCase());
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.payment_brands_recycler_view);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        this.f39041k = new C2712w(getContext(), strArr, this.f39040j.getLabels());
        linearLayoutManager.setOrientation(1);
        recyclerView.setHasFixedSize(true);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.f39041k);
        this.f39041k.a(new i0(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(View view, C2696f c2696f) {
        int c2 = c2696f.c();
        int b7 = b(view.findViewById(R.id.payment_method_selection_layout));
        if (b7 > 0) {
            a(c2696f, c2, b7);
        }
    }

    private int b(View view) {
        if (view == null) {
            return 0;
        }
        return view.getHeight();
    }

    private boolean c() {
        return this.f39039i.getCardBrandsDisplayMode() == CheckoutCardBrandsDisplayMode.GROUPED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        a(str, (Token) null);
    }

    public static void a(C2696f c2696f, int i10, int i11) {
        if (i10 <= i11) {
            if (i10 < i11) {
                c2696f.a(i11, i10);
            }
        } else {
            int i12 = i10 - (i10 - i11);
            if (i12 < c2696f.d()) {
                i12 = c2696f.d();
            }
            c2696f.a(i10, i12);
        }
    }

    private void a(String str, Token token) {
        Bundle bundle = new Bundle();
        bundle.putString("PAYMENT_METHOD_RESULT_KEY", str);
        bundle.putParcelable("TOKEN_RESULT_KEY", token);
        getParentFragmentManager().a0(bundle, PaymentMethodSelectionFragment.class.getName());
    }
}

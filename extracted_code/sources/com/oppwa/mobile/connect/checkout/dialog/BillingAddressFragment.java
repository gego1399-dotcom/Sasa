package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.fragment.app.C1309i0;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.utils.FeatureSwitch;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/* loaded from: classes4.dex */
public class BillingAddressFragment extends BaseFragment implements AdapterView.OnItemSelectedListener {
    public static final String BILLING_ADDRESS_KEY = "BILLING_ADDRESS_KEY";

    /* renamed from: d, reason: collision with root package name */
    private final Set<InputLayout> f38822d;

    /* renamed from: e, reason: collision with root package name */
    private BillingAddress f38823e;

    /* renamed from: f, reason: collision with root package name */
    private AppCompatSpinner f38824f;

    /* renamed from: g, reason: collision with root package name */
    private CheckoutTextView f38825g;

    /* renamed from: h, reason: collision with root package name */
    private AppCompatSpinner f38826h;

    /* renamed from: i, reason: collision with root package name */
    private CheckoutTextView f38827i;

    /* renamed from: j, reason: collision with root package name */
    private ArrayAdapter<String> f38828j;

    /* renamed from: k, reason: collision with root package name */
    private InputLayout f38829k;

    /* renamed from: l, reason: collision with root package name */
    private InputLayout f38830l;
    private InputLayout m;
    private InputLayout n;

    /* renamed from: o, reason: collision with root package name */
    private InputLayout f38831o;

    /* renamed from: p, reason: collision with root package name */
    private e.y f38832p;

    /* renamed from: q, reason: collision with root package name */
    private LinkedList<String> f38833q;

    /* renamed from: r, reason: collision with root package name */
    private LinkedList<String> f38834r;

    public class a extends e.y {
        public a(boolean z5) {
            super(z5);
        }

        @Override // e.y
        public void handleOnBackPressed() {
            BillingAddressFragment.this.h();
        }
    }

    public class b extends ArrayAdapter<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f38836a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f38837b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int i10, List list, String str, List list2) {
            super(context, i10, list);
            this.f38836a = str;
            this.f38837b = list2;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String getItem(int i10) {
            return i10 == 0 ? this.f38836a : (String) this.f38837b.get(i10);
        }
    }

    public BillingAddressFragment() {
        super(R.layout.opp_fragment_billing_address);
        this.f38822d = new HashSet();
    }

    private void b(View view) {
        InputLayout inputLayout = (InputLayout) view.findViewById(R.id.city_input_layout);
        this.f38830l = inputLayout;
        a(inputLayout, this.f38823e.getCity(), this.f38823e.isCityRequired(), R.string.checkout_billing_address_city_hint, R.string.checkout_billing_address_city_required_error);
    }

    private void c(View view) {
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) view.findViewById(R.id.country_spinner);
        this.f38824f = appCompatSpinner;
        appCompatSpinner.setOnItemSelectedListener(this);
        LinkedList linkedList = new LinkedList(C2698h.b().values());
        linkedList.addFirst("NOT_SELECTED");
        ArrayAdapter<String> a2 = a(linkedList, R.string.checkout_billing_address_country_spinner_hint, this.f38823e.isCountryRequired());
        this.f38824f.setAdapter((SpinnerAdapter) a2);
        this.f38824f.setSelection(a(a2, C2698h.b().get(this.f38823e.getCountry())), false);
        this.f38825g = (CheckoutTextView) view.findViewById(R.id.country_spinner_helper_text_view);
    }

    private void d(View view) {
        InputLayout inputLayout = (InputLayout) view.findViewById(R.id.post_code_input_layout);
        this.m = inputLayout;
        a(inputLayout, this.f38823e.getPostCode(), this.f38823e.isPostCodeRequired(), R.string.checkout_billing_address_post_code_hint, R.string.checkout_billing_address_post_code_required_error);
    }

    private void e(View view) {
        InputLayout inputLayout = (InputLayout) view.findViewById(R.id.state_input_layout);
        this.f38829k = inputLayout;
        a(inputLayout, this.f38823e.getState(), this.f38823e.isStateRequired(), R.string.checkout_billing_address_state_hint, R.string.checkout_billing_address_state_required_error);
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) view.findViewById(R.id.state_spinner);
        this.f38826h = appCompatSpinner;
        appCompatSpinner.setOnItemSelectedListener(this);
        this.f38827i = (CheckoutTextView) view.findViewById(R.id.state_spinner_helper_text_view);
    }

    private void f(View view) {
        InputLayout inputLayout = (InputLayout) view.findViewById(R.id.street1_input_layout);
        this.n = inputLayout;
        a(inputLayout, this.f38823e.getStreet1(), this.f38823e.isStreet1Required(), R.string.checkout_billing_address_street1_hint, R.string.checkout_billing_address_street_required_error);
    }

    private void g(View view) {
        InputLayout inputLayout = (InputLayout) view.findViewById(R.id.street2_input_layout);
        this.f38831o = inputLayout;
        a(inputLayout, this.f38823e.getStreet2(), this.f38823e.isStreet2Required(), R.string.checkout_billing_address_street2_hint, R.string.checkout_billing_address_street_required_error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (g()) {
            this.f38832p.setEnabled(false);
            if (FeatureSwitch.isActivated(FeatureSwitch.DEFAULT_UI_COMPONENTS)) {
                Optional.ofNullable(getParentFragment()).ifPresent(new D(1, this));
                return;
            }
            getParentFragmentManager().a0(c(), BillingAddressFragment.class.getName());
            requireActivity().onBackPressed();
        }
    }

    private void i() {
        String e10 = e();
        this.f38825g.setVisibility(4);
        if ("CA".equals(e10)) {
            a(new LinkedList(d()), C2698h.a().get(this.f38823e.getState()));
            return;
        }
        if (CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY.equals(e10)) {
            a(new LinkedList(f()), C2698h.c().get(this.f38823e.getState()));
            return;
        }
        if (!TextUtils.equals(e10, this.f38823e.getCountry()) || !this.f38829k.getText().equals(this.f38823e.getState())) {
            this.f38829k.getEditText().setText("");
        }
        this.f38826h.setVisibility(8);
        this.f38827i.setVisibility(8);
        this.f38829k.setVisibility(0);
    }

    private void j() {
        this.f38827i.setVisibility(4);
        this.f38829k.clearError();
        this.f38829k.getEditText().setText(this.f38826h.getSelectedItem().toString());
    }

    private void k() {
        this.f38829k.setVisibility(8);
        this.f38826h.setVisibility(0);
        this.f38827i.setVisibility(4);
    }

    @Override // androidx.fragment.app.I
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f38832p = new a(true);
        requireActivity().getOnBackPressedDispatcher().a(this, this.f38832p);
    }

    @Override // androidx.fragment.app.I
    public void onDetach() {
        super.onDetach();
        this.f38832p.remove();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        if (adapterView == this.f38824f) {
            i();
        }
        if (adapterView == this.f38826h) {
            j();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38823e = (BillingAddress) requireArguments().getParcelable(BILLING_ADDRESS_KEY);
        this.f38813a.setText(R.string.checkout_billing_address_title);
        this.f38814b.setVisibility(0);
        this.f38814b.setOnClickListener(new n0(2, this));
        c(view);
        e(view);
        b(view);
        d(view);
        f(view);
        g(view);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        h();
    }

    private int a(ArrayAdapter<String> arrayAdapter, String str) {
        if (arrayAdapter.getPosition(str) == -1) {
            return 0;
        }
        return arrayAdapter.getPosition(str);
    }

    private ArrayAdapter<String> a(List<String> list, int i10, boolean z5) {
        String format;
        if (z5) {
            format = getString(i10);
        } else {
            format = String.format(getString(R.string.checkout_billing_address_optional), getString(i10));
        }
        return new b(getActivity(), R.layout.opp_item_countries_states, list, format, list);
    }

    private void b() {
        this.f38829k.getEditText().setInputType(528384);
        this.f38829k.getEditText().setImeOptions(5);
        this.f38830l.getEditText().setInputType(528384);
        this.f38830l.getEditText().setImeOptions(5);
        this.m.getEditText().setInputType(2);
        this.m.getEditText().setImeOptions(5);
        this.n.getEditText().setInputType(528384);
        this.n.getEditText().setImeOptions(5);
        this.f38831o.getEditText().setInputType(528384);
        this.f38831o.getEditText().setImeOptions(6);
    }

    private List<String> d() {
        if (this.f38834r == null) {
            LinkedList<String> linkedList = new LinkedList<>(C2698h.a().values());
            this.f38834r = linkedList;
            linkedList.addFirst("NOT_SELECTED");
        }
        return this.f38834r;
    }

    private List<String> f() {
        if (this.f38833q == null) {
            LinkedList<String> linkedList = new LinkedList<>(C2698h.c().values());
            this.f38833q = linkedList;
            linkedList.addFirst("NOT_SELECTED");
        }
        return this.f38833q;
    }

    private boolean g() {
        boolean z5;
        if (this.f38823e.isCountryRequired() && this.f38824f.getSelectedItemPosition() == 0) {
            this.f38825g.setVisibility(0);
            z5 = false;
        } else {
            z5 = true;
        }
        if (this.f38826h.getVisibility() == 0 && this.f38823e.isStateRequired() && this.f38826h.getSelectedItemPosition() == 0) {
            this.f38827i.setVisibility(0);
            z5 = false;
        }
        Iterator<InputLayout> it = this.f38822d.iterator();
        while (it.hasNext()) {
            if (!it.next().validate()) {
                z5 = false;
            }
        }
        return z5;
    }

    private String e() {
        return a(C2698h.b(), this.f38824f.getSelectedItem().toString());
    }

    private void a(InputLayout inputLayout, String str, boolean z5, int i10, int i11) {
        String string = getString(i10);
        if (!z5) {
            string = String.format(getString(R.string.checkout_billing_address_optional), string);
            inputLayout.setOptional(true);
        }
        inputLayout.setHint(string);
        inputLayout.setText(str);
        inputLayout.setInputValidator(C2707q.c(i11));
        this.f38822d.add(inputLayout);
    }

    private String b(String str) {
        if (CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY.equals(str)) {
            return a(C2698h.c(), this.f38826h.getSelectedItem().toString());
        }
        if ("CA".equals(str)) {
            return a(C2698h.a(), this.f38826h.getSelectedItem().toString());
        }
        return null;
    }

    private Bundle c() {
        String e10 = e();
        String a2 = a(e10);
        String text = this.f38830l.getText();
        String text2 = this.m.getText();
        String text3 = this.n.getText();
        String text4 = this.f38831o.getText();
        BillingAddress.Builder country = new BillingAddress.Builder().setCountry(e10);
        if (TextUtils.isEmpty(a2)) {
            a2 = null;
        }
        BillingAddress.Builder state = country.setState(a2);
        if (TextUtils.isEmpty(text)) {
            text = null;
        }
        BillingAddress.Builder city = state.setCity(text);
        if (TextUtils.isEmpty(text2)) {
            text2 = null;
        }
        BillingAddress.Builder postCode = city.setPostCode(text2);
        if (TextUtils.isEmpty(text3)) {
            text3 = null;
        }
        BillingAddress.Builder street1 = postCode.setStreet1(text3);
        if (TextUtils.isEmpty(text4)) {
            text4 = null;
        }
        BillingAddress build = street1.setStreet2(text4).setCountryRequired(Boolean.valueOf(this.f38823e.isCountryRequired())).setStateRequired(Boolean.valueOf(this.f38823e.isStateRequired())).setCityRequired(Boolean.valueOf(this.f38823e.isCityRequired())).setPostCodeRequired(Boolean.valueOf(this.f38823e.isPostCodeRequired())).setStreet1Required(Boolean.valueOf(this.f38823e.isStreet1Required())).setStreet2Required(Boolean.valueOf(this.f38823e.isStreet2Required())).build();
        Bundle bundle = new Bundle();
        bundle.putParcelable(BILLING_ADDRESS_KEY, build);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(androidx.fragment.app.I i10) {
        androidx.fragment.app.k0 childFragmentManager = i10.getChildFragmentManager();
        childFragmentManager.a0(c(), BillingAddressFragment.class.getName());
        childFragmentManager.x(new C1309i0(childFragmentManager, -1, 0), false);
    }

    private String a(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (TextUtils.equals(entry.getValue(), str)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private String a(String str) {
        if (this.f38829k.getVisibility() == 0) {
            return this.f38829k.getText();
        }
        return b(str);
    }

    private void a(List<String> list, String str) {
        ArrayAdapter<String> arrayAdapter = this.f38828j;
        if (arrayAdapter == null) {
            ArrayAdapter<String> a2 = a(list, R.string.checkout_billing_address_state_spinner_hint, this.f38823e.isStateRequired());
            this.f38828j = a2;
            this.f38826h.setAdapter((SpinnerAdapter) a2);
        } else {
            arrayAdapter.clear();
            this.f38828j.addAll(list);
            this.f38828j.notifyDataSetChanged();
        }
        this.f38826h.setSelection(a(this.f38828j, str), false);
        k();
    }
}

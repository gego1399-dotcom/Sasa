package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.databinding.OppwaPaymentMethodGridItemBinding;
import java.util.Optional;

/* loaded from: classes4.dex */
class b extends a<OppwaPaymentMethodGridItemBinding> {
    public b(PaymentMethod[] paymentMethodArr, BaseRecyclerViewAdapter.OnItemSelectedListener<PaymentMethod> onItemSelectedListener) {
        super(paymentMethodArr, onItemSelectedListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseRecyclerViewAdapter.ViewHolder<OppwaPaymentMethodGridItemBinding> viewHolder, int i10) {
        Optional.ofNullable(ImageLoader.getInstance(viewHolder.itemView.getContext()).getImage(((PaymentMethod[]) this.f38816a)[i10].getBrand())).ifPresent(new i(viewHolder, 0));
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppwaPaymentMethodGridItemBinding a(ViewGroup viewGroup) {
        return OppwaPaymentMethodGridItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(BaseRecyclerViewAdapter.ViewHolder viewHolder, Bitmap bitmap) {
        ((OppwaPaymentMethodGridItemBinding) viewHolder.getBinding()).logo.setImageBitmap(bitmap);
        ((OppwaPaymentMethodGridItemBinding) viewHolder.getBinding()).progress.setVisibility(8);
    }
}

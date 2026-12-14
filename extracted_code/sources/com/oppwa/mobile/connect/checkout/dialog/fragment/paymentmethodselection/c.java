package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.databinding.OppwaPaymentMethodListItemBinding;
import java.util.Optional;

/* loaded from: classes4.dex */
class c extends a<OppwaPaymentMethodListItemBinding> {
    public c(PaymentMethod[] paymentMethodArr, BaseRecyclerViewAdapter.OnItemSelectedListener<PaymentMethod> onItemSelectedListener) {
        super(paymentMethodArr, onItemSelectedListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseRecyclerViewAdapter.ViewHolder<OppwaPaymentMethodListItemBinding> viewHolder, int i10) {
        PaymentMethod paymentMethod = ((PaymentMethod[]) this.f38816a)[i10];
        Optional.ofNullable(ImageLoader.getInstance(viewHolder.itemView.getContext()).getImage(paymentMethod.getBrand())).ifPresent(new i(viewHolder, 1));
        viewHolder.getBinding().paymentBrandTitle.setText(paymentMethod.getDisplayableName());
        viewHolder.itemView.setContentDescription(paymentMethod.getDisplayableName());
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppwaPaymentMethodListItemBinding a(ViewGroup viewGroup) {
        return OppwaPaymentMethodListItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(BaseRecyclerViewAdapter.ViewHolder viewHolder, Bitmap bitmap) {
        ((OppwaPaymentMethodListItemBinding) viewHolder.getBinding()).paymentBrandImage.setImageBitmap(bitmap);
        ((OppwaPaymentMethodListItemBinding) viewHolder.getBinding()).loadingPanel.setVisibility(8);
    }
}

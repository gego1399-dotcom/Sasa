package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.dialog.Utils;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.databinding.OppwaPaymentMethodTokenListItemBinding;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.token.Card;
import com.oppwa.mobile.connect.payment.token.Token;
import java.util.Optional;
import java.util.function.Function;

/* loaded from: classes4.dex */
class d extends a<OppwaPaymentMethodTokenListItemBinding> {
    public d(PaymentMethod[] paymentMethodArr, BaseRecyclerViewAdapter.OnItemSelectedListener<PaymentMethod> onItemSelectedListener) {
        super(paymentMethodArr, onItemSelectedListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseRecyclerViewAdapter.ViewHolder<OppwaPaymentMethodTokenListItemBinding> viewHolder, int i10) {
        PaymentMethod paymentMethod = ((PaymentMethod[]) this.f38816a)[i10];
        Context context = viewHolder.itemView.getContext();
        Optional.ofNullable(ImageLoader.getInstance(context).getImage(paymentMethod.getBrand())).ifPresent(new i(viewHolder, 2));
        String a2 = a(paymentMethod);
        if (a(paymentMethod.getToken())) {
            viewHolder.getBinding().paymentTokenErroredTitle.setText(a2);
            viewHolder.getBinding().paymentTokenErroredTitle.setVisibility(0);
            viewHolder.getBinding().paymentTokenTitle.setVisibility(8);
        } else {
            viewHolder.getBinding().paymentTokenTitle.setText(a2);
            viewHolder.getBinding().paymentTokenTitle.setVisibility(0);
            viewHolder.getBinding().paymentTokenErroredTitle.setVisibility(8);
        }
        viewHolder.itemView.setContentDescription(a(context, paymentMethod));
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppwaPaymentMethodTokenListItemBinding a(ViewGroup viewGroup) {
        return OppwaPaymentMethodTokenListItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(BaseRecyclerViewAdapter.ViewHolder viewHolder, Bitmap bitmap) {
        ((OppwaPaymentMethodTokenListItemBinding) viewHolder.getBinding()).paymentTokenImage.setImageBitmap(bitmap);
        ((OppwaPaymentMethodTokenListItemBinding) viewHolder.getBinding()).loadingPanel.setVisibility(8);
    }

    private String a(final PaymentMethod paymentMethod) {
        return (String) Optional.ofNullable(paymentMethod.getToken()).map(new Function() { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String a2;
                a2 = d.a(PaymentMethod.this, (Token) obj);
                return a2;
            }
        }).orElse(paymentMethod.getDisplayableName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(PaymentMethod paymentMethod, Token token) {
        if (token.getCard() != null) {
            return Utils.maskCardNumber(token.getCard().getLast4Digits()) + " " + Utils.getFormattedCardExpirationDate(token.getCard());
        }
        if (token.getBankAccount() != null) {
            return Utils.maskIban(token.getBankAccount().getIban());
        }
        if (token.getVirtualAccount() != null) {
            return Utils.maskEmail(token.getVirtualAccount().getAccountId());
        }
        return paymentMethod.getDisplayableName();
    }

    private String a(Context context, PaymentMethod paymentMethod) {
        return String.format(context.getString(R.string.checkout_layout_text_pay_with_stored_payment_method), paymentMethod.getDisplayableName());
    }

    private boolean a(Token token) {
        final int i10 = 1;
        Optional map = Optional.ofNullable(token).map(new Function() { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Boolean a2;
                switch (i10) {
                    case 0:
                        a2 = d.a((Card) obj);
                        return a2;
                    default:
                        return ((Token) obj).getCard();
                }
            }
        });
        final int i11 = 0;
        return ((Boolean) map.map(new Function() { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Boolean a2;
                switch (i11) {
                    case 0:
                        a2 = d.a((Card) obj);
                        return a2;
                    default:
                        return ((Token) obj).getCard();
                }
            }
        }).orElse(Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(Card card) {
        return Boolean.valueOf(CardPaymentParams.isCardExpired(card.getExpiryMonth(), card.getExpiryYear()));
    }
}

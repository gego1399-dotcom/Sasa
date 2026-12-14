package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1361e0;
import androidx.recyclerview.widget.C1383p0;
import androidx.recyclerview.widget.G0;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.token.Card;
import com.oppwa.mobile.connect.payment.token.Token;

/* loaded from: classes4.dex */
class a0 extends AbstractC1361e0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39074a;

    /* renamed from: b, reason: collision with root package name */
    private final Token[] f39075b;

    /* renamed from: c, reason: collision with root package name */
    private final int f39076c;

    /* renamed from: d, reason: collision with root package name */
    private b f39077d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f39078e = false;

    /* renamed from: f, reason: collision with root package name */
    private int f39079f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f39080g = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f39081a;

        public a(c cVar) {
            this.f39081a = cVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f39081a.itemView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            a0.this.a(this.f39081a.itemView);
            a0.this.notifyDataSetChanged();
        }
    }

    public interface b {
        void a(Token token);
    }

    public class c extends G0 {

        /* renamed from: a, reason: collision with root package name */
        ImageView f39083a;

        /* renamed from: b, reason: collision with root package name */
        TextView f39084b;

        /* renamed from: c, reason: collision with root package name */
        ProgressBar f39085c;

        public c(View view) {
            super(view);
            this.f39083a = (ImageView) view.findViewById(R.id.payment_token_image);
            this.f39084b = (TextView) view.findViewById(R.id.payment_token_title);
            this.f39085c = (ProgressBar) view.findViewById(R.id.loading_panel);
            a0.this.f39080g = this.f39084b.getCurrentTextColor();
        }
    }

    public a0(Context context, Token[] tokenArr, int i10) {
        this.f39074a = context;
        this.f39075b = tokenArr;
        this.f39076c = i10;
    }

    private boolean b(Token token) {
        Card card = token.getCard();
        return card != null && CardPaymentParams.isCardExpired(card.getExpiryMonth(), card.getExpiryYear());
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.f39075b.length;
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        c cVar = new c(LayoutInflater.from(this.f39074a).inflate(R.layout.opp_item_payment_token, viewGroup, false));
        if (!this.f39078e) {
            ViewTreeObserver viewTreeObserver = cVar.itemView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                this.f39078e = true;
                viewTreeObserver.addOnGlobalLayoutListener(new a(cVar));
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        this.f39079f = (int) (view.getWidth() * ((this.f39076c / ((this.f39076c / view.getWidth()) - 0.5d)) / view.getWidth()));
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        Token token = this.f39075b[i10];
        String a2 = a(token);
        String format = String.format(this.f39074a.getString(R.string.checkout_layout_text_pay_with_stored_payment_method), C2697g.b(this.f39074a, token.getPaymentBrand()));
        Bitmap image = ImageLoader.getInstance(this.f39074a).getImage(token.getPaymentBrand());
        if (image != null) {
            cVar.f39083a.setImageBitmap(image);
            cVar.f39085c.setVisibility(8);
        }
        cVar.f39084b.setText(a2);
        cVar.itemView.setContentDescription(format);
        if (b(token)) {
            cVar.f39084b.setTextColor(this.f39074a.getResources().getColor(R.color.error_color));
        } else {
            cVar.f39084b.setTextColor(this.f39080g);
        }
        cVar.itemView.setOnClickListener(new I(1, this, token));
        if (this.f39079f != 0) {
            C1383p0 c1383p0 = (C1383p0) cVar.itemView.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) c1383p0).width = this.f39079f;
            cVar.itemView.setLayoutParams(c1383p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Token token, View view) {
        b bVar = this.f39077d;
        if (bVar != null) {
            bVar.a(token);
        }
    }

    private String a(Token token) {
        if (CheckoutConstants.PaymentBrands.DIRECTDEBIT_SEPA.equals(token.getPaymentBrand())) {
            return Utils.maskIban(token.getBankAccount().getIban());
        }
        if (CheckoutConstants.PaymentBrands.PAYPAL.equals(token.getPaymentBrand())) {
            return a(token.getVirtualAccount().getAccountId());
        }
        Card card = token.getCard();
        return Utils.maskCardNumber(card.getLast4Digits()) + " " + Utils.getFormattedCardExpirationDate(card);
    }

    private String a(String str) {
        try {
            String[] split = str.split("@");
            return split[0].charAt(0) + "***@" + split[1];
        } catch (Exception unused) {
            return str;
        }
    }

    public void a(b bVar) {
        this.f39077d = bVar;
    }
}

package com.oppwa.mobile.connect.provider.parser;

import Ag.a;
import Cg.f;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.Cart;
import com.oppwa.mobile.connect.payment.CartItem;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.payment.Customer;
import com.oppwa.mobile.connect.payment.Merchant;
import com.oppwa.mobile.connect.payment.ShippingAddress;
import com.oppwa.mobile.connect.provider.model.response.CheckoutDataResponse;
import com.oppwa.mobile.connect.provider.parser.CheckoutDataResponseParser;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public class CheckoutDataResponseParser extends AbstractResponseParser<CheckoutData, CheckoutDataResponse> {
    @Override // com.oppwa.mobile.connect.provider.parser.AbstractResponseParser
    public CheckoutData a(CheckoutDataResponse checkoutDataResponse) {
        final CheckoutData.Builder builder = new CheckoutData.Builder();
        builder.setAmount(checkoutDataResponse.getAmount()).setCurrency(checkoutDataResponse.getCurrency()).setMerchantTransactionId(checkoutDataResponse.getMerchantTransactionId()).setTaxAmount(checkoutDataResponse.getTaxAmount());
        final int i10 = 0;
        Optional.ofNullable(checkoutDataResponse.getBilling()).ifPresent(new Consumer(this) { // from class: Cg.g

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CheckoutDataResponseParser f2701b;

            {
                this.f2701b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        this.f2701b.a(builder, (CheckoutDataResponse.BillingAddress) obj);
                        break;
                    case 1:
                        this.f2701b.a(builder, (CheckoutDataResponse.ShippingAddress) obj);
                        break;
                    case 2:
                        this.f2701b.a(builder, (CheckoutDataResponse.Cart) obj);
                        break;
                    default:
                        this.f2701b.a(builder, (CheckoutDataResponse.Merchant) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        Optional.ofNullable(checkoutDataResponse.getShipping()).ifPresent(new Consumer(this) { // from class: Cg.g

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CheckoutDataResponseParser f2701b;

            {
                this.f2701b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        this.f2701b.a(builder, (CheckoutDataResponse.BillingAddress) obj);
                        break;
                    case 1:
                        this.f2701b.a(builder, (CheckoutDataResponse.ShippingAddress) obj);
                        break;
                    case 2:
                        this.f2701b.a(builder, (CheckoutDataResponse.Cart) obj);
                        break;
                    default:
                        this.f2701b.a(builder, (CheckoutDataResponse.Merchant) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        Optional.ofNullable(checkoutDataResponse.getCart()).ifPresent(new Consumer(this) { // from class: Cg.g

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CheckoutDataResponseParser f2701b;

            {
                this.f2701b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        this.f2701b.a(builder, (CheckoutDataResponse.BillingAddress) obj);
                        break;
                    case 1:
                        this.f2701b.a(builder, (CheckoutDataResponse.ShippingAddress) obj);
                        break;
                    case 2:
                        this.f2701b.a(builder, (CheckoutDataResponse.Cart) obj);
                        break;
                    default:
                        this.f2701b.a(builder, (CheckoutDataResponse.Merchant) obj);
                        break;
                }
            }
        });
        final int i13 = 3;
        Optional.ofNullable(checkoutDataResponse.getMerchant()).ifPresent(new Consumer(this) { // from class: Cg.g

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CheckoutDataResponseParser f2701b;

            {
                this.f2701b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i13) {
                    case 0:
                        this.f2701b.a(builder, (CheckoutDataResponse.BillingAddress) obj);
                        break;
                    case 1:
                        this.f2701b.a(builder, (CheckoutDataResponse.ShippingAddress) obj);
                        break;
                    case 2:
                        this.f2701b.a(builder, (CheckoutDataResponse.Cart) obj);
                        break;
                    default:
                        this.f2701b.a(builder, (CheckoutDataResponse.Merchant) obj);
                        break;
                }
            }
        });
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutDataResponse.Merchant merchant, CheckoutData.Builder builder) {
        builder.setMerchant(new Merchant.Builder().setName(merchant.getName()).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutDataResponse.Cart cart, CheckoutData.Builder builder) {
        Cart.Builder builder2 = new Cart.Builder();
        Optional.ofNullable(cart.getItems()).ifPresent(new f(0, this, builder2));
        builder.setCart(builder2.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Cart.Builder builder, List list) {
        a((List<CheckoutDataResponse.CartItem>) list, builder);
    }

    private void a(List<CheckoutDataResponse.CartItem> list, Cart.Builder builder) {
        builder.setItems((List) list.stream().map(new a(6)).map(new a(7)).collect(Collectors.toList()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CartItem.Builder a(CheckoutDataResponse.CartItem cartItem) {
        return new CartItem.Builder().setName(cartItem.getName()).setQuantity(cartItem.getQuantity()).setPrice(cartItem.getPrice()).setProductUrl(cartItem.getProductUrl()).setImageUrl(cartItem.getImageUrl()).setSku(cartItem.getSku()).setTotalDiscountAmount(cartItem.getTotalDiscountAmount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutDataResponse.ShippingAddress shippingAddress, CheckoutData.Builder builder) {
        ShippingAddress.Builder phone = new ShippingAddress.Builder().setStreet1(shippingAddress.getStreet1()).setStreet2(shippingAddress.getStreet2()).setCity(shippingAddress.getCity()).setState(shippingAddress.getState()).setPostcode(shippingAddress.getPostcode()).setCountry(shippingAddress.getCountry()).setCost(shippingAddress.getCost()).setPhone(shippingAddress.getPhone());
        Optional.ofNullable(shippingAddress.getCustomer()).ifPresent(new f(1, this, phone));
        builder.setShipping(phone.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutDataResponse.Customer customer, ShippingAddress.Builder builder) {
        builder.setCustomer(new Customer.Builder().setGivenName(customer.getGivenName()).setSurname(customer.getSurname()).setEmail(customer.getEmail()).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutDataResponse.BillingAddress billingAddress, CheckoutData.Builder builder) {
        builder.setBilling(new BillingAddress.Builder().setStreet1(billingAddress.getStreet1()).setStreet2(billingAddress.getStreet2()).setCity(billingAddress.getCity()).setState(billingAddress.getState()).setPostCode(billingAddress.getPostcode()).setCountry(billingAddress.getCountry()).build());
    }
}

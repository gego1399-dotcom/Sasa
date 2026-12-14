package com.oppwa.mobile.connect.payment.processor.affirm;

import Rh.C;
import android.text.TextUtils;
import com.affirm.android.model.Address;
import com.affirm.android.model.Billing;
import com.affirm.android.model.Checkout;
import com.affirm.android.model.Currency;
import com.affirm.android.model.Discount;
import com.affirm.android.model.Item;
import com.affirm.android.model.Name;
import com.affirm.android.model.Shipping;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.CartItem;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.payment.Customer;
import com.oppwa.mobile.connect.payment.ShippingAddress;
import com.oppwa.mobile.connect.utils.Logger;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: classes4.dex */
class a {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(Customer customer, String str) {
        StringBuilder m = j0.f.m(str);
        m.append((String) Optional.ofNullable(customer.getSurname()).map(new h(1)).orElse(""));
        return m.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(String str) {
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Discount b(Double d7) {
        return Discount.builder().setDisplayName("Discount" + d7).setAmount(new BigDecimal(d7.doubleValue())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(String str) {
        return C.p(" ", str);
    }

    private Map<String, Item> b(List<CartItem> list) {
        return (Map) list.stream().map(new h(2)).collect(new com.oppwa.mobile.connect.checkout.meta.b(7), new k(), new j());
    }

    public Checkout a(final CheckoutData checkoutData) throws PaymentException {
        try {
            final Checkout.Builder builder = Checkout.builder();
            Optional map = Optional.ofNullable(checkoutData.getShipping()).map(new l(0, this));
            Objects.requireNonNull(builder);
            map.ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.payment.processor.affirm.o
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    builder.setShipping((Shipping) obj);
                }
            });
            Optional.ofNullable(checkoutData.getBilling()).map(new Function() { // from class: com.oppwa.mobile.connect.payment.processor.affirm.p
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Billing a2;
                    a2 = a.this.a(checkoutData, (BillingAddress) obj);
                    return a2;
                }
            }).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.payment.processor.affirm.q
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    builder.setBilling((Billing) obj);
                }
            });
            Optional.ofNullable(checkoutData.getCart()).map(new h(15)).ifPresent(new n(this, builder, 1));
            return builder.setShipping(a(checkoutData.getShipping())).setBilling(a(checkoutData.getBilling(), checkoutData.getShipping())).setTaxAmount(a(checkoutData.getTaxAmount())).setOrderId(checkoutData.getMerchantTransactionId()).setShippingAmount(a(checkoutData.getShipping().getCost())).setCurrency(Currency.valueOf(checkoutData.getCurrency())).setTotal(new BigDecimal(checkoutData.getAmount())).build();
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getAffirmError("Failed to create affirm checkout."));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Billing a(CheckoutData checkoutData, BillingAddress billingAddress) {
        return a(billingAddress, checkoutData.getShipping());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Checkout.Builder builder, List list) {
        builder.setItems(b((List<CartItem>) list));
        Optional.ofNullable(a((List<CartItem>) list)).filter(new g(2)).ifPresent(new m(0, builder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Map map) {
        return !map.isEmpty();
    }

    private Map<String, Discount> a(List<CartItem> list) {
        return (Map) list.stream().map(new h(16)).filter(new g(0)).map(new h(12)).filter(new g(1)).map(new h(0)).collect(new com.oppwa.mobile.connect.checkout.meta.b(7), new i(), new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Double d7) {
        return d7.doubleValue() > 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(HashMap hashMap, Discount discount) {
        hashMap.put(discount.displayName(), discount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Item a(CartItem cartItem) {
        Item.Builder url = Item.builder().setDisplayName(cartItem.getName()).setSku(cartItem.getSku()).setUnitPrice(new BigDecimal(cartItem.getPrice())).setImageUrl(cartItem.getImageUrl()).setUrl(cartItem.getProductUrl());
        Optional map = Optional.ofNullable(cartItem.getQuantity()).map(new h(13));
        Objects.requireNonNull(url);
        map.ifPresent(new m(1, url));
        return url.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(HashMap hashMap, Item item) {
        hashMap.put(item.sku(), item);
    }

    private static BigDecimal a(String str) {
        return (BigDecimal) Optional.ofNullable(str).map(new h(11)).orElse(new BigDecimal(0));
    }

    private Billing a(BillingAddress billingAddress, ShippingAddress shippingAddress) {
        Billing.Builder address = Billing.builder().setAddress(Address.builder().setStreet1(billingAddress.getStreet1()).setStreet2(billingAddress.getStreet2()).setCity(billingAddress.getCity()).setCountry(billingAddress.getCountry()).setPostalCode(billingAddress.getPostCode()).setRegion1Code(billingAddress.getState()).build());
        Optional.ofNullable(shippingAddress).map(new h(14)).map(new l(1, this)).ifPresent(new m(2, address));
        return address.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Billing.Builder builder, String str) {
        builder.setName(Name.builder().setFull(str).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Shipping a(ShippingAddress shippingAddress) {
        Shipping.Builder phoneNumber = Shipping.builder().setAddress(Address.builder().setStreet1(shippingAddress.getStreet1()).setStreet2(shippingAddress.getStreet2()).setCity(shippingAddress.getCity()).setCountry(shippingAddress.getCountry()).setPostalCode(shippingAddress.getPostcode()).setRegion1Code(shippingAddress.getState()).build()).setPhoneNumber(shippingAddress.getPhone());
        Optional.ofNullable(shippingAddress.getCustomer()).ifPresent(new n(this, phoneNumber, 0));
        return phoneNumber.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Shipping.Builder builder, Customer customer) {
        builder.setEmail(customer.getEmail());
        Optional.ofNullable(a(customer)).ifPresent(new m(3, builder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Shipping.Builder builder, String str) {
        builder.setName(Name.builder().setFull(str).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Customer customer) {
        return (String) Optional.ofNullable(customer.getGivenName()).map(new l(2, customer)).orElse(null);
    }
}

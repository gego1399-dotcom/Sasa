package com.oppwa.mobile.connect.payment.token;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import io.sentry.protocol.User;
import java.util.Objects;
import java.util.Optional;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Token implements Parcelable, Cloneable {
    public static final Parcelable.Creator<Token> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39805a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39806b;

    /* renamed from: c, reason: collision with root package name */
    private final Card f39807c;

    /* renamed from: d, reason: collision with root package name */
    private final BankAccount f39808d;

    /* renamed from: e, reason: collision with root package name */
    private final VirtualAccount f39809e;

    public class a implements Parcelable.Creator<Token> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Token createFromParcel(Parcel parcel) {
            return new Token(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Token[] newArray(int i10) {
            return new Token[i10];
        }
    }

    public /* synthetic */ Token(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException a() {
        return new IllegalArgumentException("The token id can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException b() {
        return new IllegalArgumentException("The brand can't be null");
    }

    @Deprecated
    public static Token createTokenFromJSON(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString(User.JsonKeys.ID);
        String string2 = jSONObject.getString(PaymentDetailsUiComponentContainer.ARG_PAYMENT_BRAND);
        if (jSONObject.has("card")) {
            return new Token(string, string2, Card.a(jSONObject.getJSONObject("card")));
        }
        if (jSONObject.has("bankAccount")) {
            return new Token(string, string2, BankAccount.a(jSONObject.getJSONObject("bankAccount")));
        }
        if (jSONObject.has("virtualAccount")) {
            return new Token(string, string2, VirtualAccount.a(jSONObject.getJSONObject("virtualAccount")));
        }
        return null;
    }

    public Token copyToken(Token token) {
        return new Token(token);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Token token = (Token) obj;
            if (Objects.equals(this.f39805a, token.f39805a) && Objects.equals(this.f39806b, token.f39806b) && Objects.equals(this.f39807c, token.f39807c) && Objects.equals(this.f39808d, token.f39808d) && Objects.equals(this.f39809e, token.f39809e)) {
                return true;
            }
        }
        return false;
    }

    public BankAccount getBankAccount() {
        return this.f39808d;
    }

    public Card getCard() {
        return this.f39807c;
    }

    public String getPaymentBrand() {
        return this.f39806b;
    }

    public String getTokenId() {
        return this.f39805a;
    }

    public VirtualAccount getVirtualAccount() {
        return this.f39809e;
    }

    public int hashCode() {
        return Objects.hash(this.f39805a, this.f39806b, this.f39807c, this.f39808d, this.f39809e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39805a);
        parcel.writeString(this.f39806b);
        parcel.writeParcelable(this.f39807c, i10);
        parcel.writeParcelable(this.f39808d, i10);
        parcel.writeParcelable(this.f39809e, i10);
    }

    public Token(String str, String str2, Card card) {
        this.f39805a = str;
        this.f39806b = str2;
        this.f39807c = card;
        this.f39808d = null;
        this.f39809e = null;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Token m42clone() {
        try {
            return (Token) super.clone();
        } catch (CloneNotSupportedException unused) {
            return new Token(this);
        }
    }

    public Token(String str, String str2, BankAccount bankAccount) {
        this.f39805a = str;
        this.f39806b = str2;
        this.f39807c = null;
        this.f39808d = bankAccount;
        this.f39809e = null;
    }

    public Token(String str, String str2, VirtualAccount virtualAccount) {
        this.f39805a = str;
        this.f39806b = str2;
        this.f39807c = null;
        this.f39808d = null;
        this.f39809e = virtualAccount;
    }

    private Token(Parcel parcel) {
        this.f39805a = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(10));
        this.f39806b = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(11));
        this.f39807c = (Card) parcel.readParcelable(Card.class.getClassLoader());
        this.f39808d = (BankAccount) parcel.readParcelable(BankAccount.class.getClassLoader());
        this.f39809e = (VirtualAccount) parcel.readParcelable(VirtualAccount.class.getClassLoader());
    }

    private Token(Token token) {
        this.f39805a = token.getTokenId();
        this.f39806b = token.getPaymentBrand();
        this.f39807c = (Card) Optional.ofNullable(token.getCard()).map(new Ag.a(27)).orElse(null);
        this.f39808d = (BankAccount) Optional.ofNullable(token.getBankAccount()).map(new Ag.a(28)).orElse(null);
        this.f39809e = (VirtualAccount) Optional.ofNullable(token.getVirtualAccount()).map(new Ag.a(29)).orElse(null);
    }
}

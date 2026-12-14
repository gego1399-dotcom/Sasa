package com.oppwa.mobile.connect.payment.token;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.utils.JsonUtils;
import java.util.Objects;
import java.util.Optional;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Card implements Parcelable, Cloneable {
    public static final Parcelable.Creator<Card> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39801a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39802b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39803c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39804d;

    public class a implements Parcelable.Creator<Card> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Card createFromParcel(Parcel parcel) {
            return new Card(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Card[] newArray(int i10) {
            return new Card[i10];
        }
    }

    public Card(String str, String str2, String str3, String str4) {
        this.f39801a = str;
        this.f39802b = str2;
        this.f39803c = str3;
        this.f39804d = str4;
    }

    @Deprecated
    public static Card a(JSONObject jSONObject) throws JSONException {
        return new Card(JsonUtils.getStringForKey(jSONObject, "holder"), (String) Optional.ofNullable(JsonUtils.getStringForKey(jSONObject, "last4Digits")).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(4)), (String) Optional.ofNullable(JsonUtils.getStringForKey(jSONObject, "expiryMonth")).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(5)), (String) Optional.ofNullable(JsonUtils.getStringForKey(jSONObject, "expiryYear")).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(6)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONException b() {
        return new JSONException("Missing expiryMonth");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONException c() {
        return new JSONException("Missing expiryYear");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException d() {
        return new IllegalArgumentException("The last 4 digits can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException e() {
        return new IllegalArgumentException("The expiry month can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException f() {
        return new IllegalArgumentException("The expiry year can't be null");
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
            Card card = (Card) obj;
            if (Objects.equals(this.f39801a, card.f39801a) && Objects.equals(this.f39802b, card.f39802b) && Objects.equals(this.f39803c, card.f39803c) && Objects.equals(this.f39804d, card.f39804d)) {
                return true;
            }
        }
        return false;
    }

    public String getExpiryMonth() {
        return this.f39803c;
    }

    public String getExpiryYear() {
        return this.f39804d;
    }

    public String getHolder() {
        return this.f39801a;
    }

    public String getLast4Digits() {
        return this.f39802b;
    }

    public int hashCode() {
        return Objects.hash(this.f39801a, this.f39802b, this.f39803c, this.f39804d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39801a);
        parcel.writeString(this.f39802b);
        parcel.writeString(this.f39803c);
        parcel.writeString(this.f39804d);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Card m41clone() {
        try {
            return (Card) super.clone();
        } catch (CloneNotSupportedException unused) {
            return new Card(this.f39801a, this.f39802b, this.f39803c, this.f39804d);
        }
    }

    public Card(Parcel parcel) {
        this.f39801a = parcel.readString();
        this.f39802b = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(7));
        this.f39803c = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(8));
        this.f39804d = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONException a() {
        return new JSONException("Missing last4Digits");
    }
}

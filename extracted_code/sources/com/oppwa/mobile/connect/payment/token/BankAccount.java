package com.oppwa.mobile.connect.payment.token;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.utils.JsonUtils;
import java.util.Objects;
import java.util.Optional;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BankAccount implements Parcelable, Cloneable {
    public static final Parcelable.Creator<BankAccount> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39799a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39800b;

    public class a implements Parcelable.Creator<BankAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BankAccount createFromParcel(Parcel parcel) {
            return new BankAccount(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BankAccount[] newArray(int i10) {
            return new BankAccount[i10];
        }
    }

    public /* synthetic */ BankAccount(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Deprecated
    public static BankAccount a(JSONObject jSONObject) throws JSONException {
        return new BankAccount((String) Optional.ofNullable(JsonUtils.getStringForKey(jSONObject, "holder")).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(2)), (String) Optional.ofNullable(JsonUtils.getStringForKey(jSONObject, "iban")).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONException b() {
        return new JSONException("Missing iban");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException c() {
        return new IllegalArgumentException("The holder can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException d() {
        return new IllegalArgumentException("The IBAN can't be null");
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
            BankAccount bankAccount = (BankAccount) obj;
            if (Objects.equals(this.f39799a, bankAccount.f39799a) && Objects.equals(this.f39800b, bankAccount.f39800b)) {
                return true;
            }
        }
        return false;
    }

    public String getHolder() {
        return this.f39799a;
    }

    public String getIban() {
        return this.f39800b;
    }

    public int hashCode() {
        return Objects.hash(this.f39799a, this.f39800b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39799a);
        parcel.writeString(this.f39800b);
    }

    public BankAccount(String str, String str2) {
        this.f39799a = str;
        this.f39800b = str2;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BankAccount m40clone() {
        try {
            return (BankAccount) super.clone();
        } catch (CloneNotSupportedException unused) {
            return new BankAccount(this.f39799a, this.f39800b);
        }
    }

    private BankAccount(Parcel parcel) {
        this.f39799a = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(0));
        this.f39800b = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONException a() {
        return new JSONException("Missing holder");
    }
}

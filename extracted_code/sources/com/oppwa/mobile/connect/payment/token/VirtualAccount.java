package com.oppwa.mobile.connect.payment.token;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.utils.JsonUtils;
import java.util.Objects;
import java.util.Optional;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VirtualAccount implements Parcelable, Cloneable {
    public static final Parcelable.Creator<VirtualAccount> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39812a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39813b;

    public class a implements Parcelable.Creator<VirtualAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VirtualAccount createFromParcel(Parcel parcel) {
            return new VirtualAccount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VirtualAccount[] newArray(int i10) {
            return new VirtualAccount[i10];
        }
    }

    public VirtualAccount(String str, String str2) {
        this.f39813b = str;
        this.f39812a = str2;
    }

    @Deprecated
    public static VirtualAccount a(JSONObject jSONObject) throws JSONException {
        return new VirtualAccount(JsonUtils.getStringForKey(jSONObject, "holder"), (String) Optional.ofNullable(JsonUtils.getStringForKey(jSONObject, "accountId")).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(12)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException b() {
        return new IllegalArgumentException("The account id can't be null");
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
            VirtualAccount virtualAccount = (VirtualAccount) obj;
            if (Objects.equals(this.f39812a, virtualAccount.f39812a) && Objects.equals(this.f39813b, virtualAccount.f39813b)) {
                return true;
            }
        }
        return false;
    }

    public String getAccountId() {
        return this.f39812a;
    }

    public String getHolder() {
        return this.f39813b;
    }

    public int hashCode() {
        return Objects.hash(this.f39812a, this.f39813b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39813b);
        parcel.writeString(this.f39812a);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public VirtualAccount m43clone() {
        try {
            return (VirtualAccount) super.clone();
        } catch (CloneNotSupportedException unused) {
            return new VirtualAccount(this.f39813b, this.f39812a);
        }
    }

    public VirtualAccount(Parcel parcel) {
        this.f39813b = parcel.readString();
        this.f39812a = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONException a() {
        return new JSONException("Missing accountId");
    }

    public VirtualAccount(VirtualAccount virtualAccount) {
        this.f39813b = virtualAccount.f39813b;
        this.f39812a = virtualAccount.f39812a;
    }
}

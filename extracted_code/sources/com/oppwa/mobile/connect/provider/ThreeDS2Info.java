package com.oppwa.mobile.connect.provider;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class ThreeDS2Info implements Parcelable {
    public static final Parcelable.Creator<ThreeDS2Info> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final AuthStatus f39821a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39822b;

    /* renamed from: c, reason: collision with root package name */
    private String f39823c;

    /* renamed from: d, reason: collision with root package name */
    private String f39824d;

    /* renamed from: e, reason: collision with root package name */
    private String f39825e;

    /* renamed from: f, reason: collision with root package name */
    private String f39826f;

    /* renamed from: g, reason: collision with root package name */
    private String f39827g;

    /* renamed from: h, reason: collision with root package name */
    private String f39828h;

    /* renamed from: i, reason: collision with root package name */
    private String f39829i;

    /* renamed from: j, reason: collision with root package name */
    private String f39830j;

    /* renamed from: k, reason: collision with root package name */
    private ThreeDSFlow f39831k;

    public enum AuthStatus implements Parcelable {
        AUTHENTICATED,
        ATTEMPT_PROCESSING_PERFORMED,
        CHALLENGE_REQUIRED,
        DECOUPLED_CONFIRMED,
        DENIED,
        REJECTED,
        FAILED,
        INFORMATIONAL_ONLY,
        AUTH_PARAMS_REQUIRED;

        public static final Parcelable.Creator<AuthStatus> CREATOR = new a();

        public class a implements Parcelable.Creator<AuthStatus> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AuthStatus createFromParcel(Parcel parcel) {
                return AuthStatus.values()[parcel.readInt()];
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AuthStatus[] newArray(int i10) {
                return new AuthStatus[i10];
            }
        }

        public static AuthStatus fromString(String str) {
            str.getClass();
            switch (str) {
                case "A":
                    return ATTEMPT_PROCESSING_PERFORMED;
                case "C":
                    return CHALLENGE_REQUIRED;
                case "D":
                    return DECOUPLED_CONFIRMED;
                case "I":
                    return INFORMATIONAL_ONLY;
                case "N":
                    return DENIED;
                case "R":
                    return REJECTED;
                case "U":
                    return FAILED;
                case "Y":
                    return AUTHENTICATED;
                default:
                    return null;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(ordinal());
        }
    }

    public enum ThreeDSFlow implements Parcelable {
        APP,
        APPONLY,
        WEB,
        DISABLED;

        public static final Parcelable.Creator<ThreeDSFlow> CREATOR = new a();

        public class a implements Parcelable.Creator<ThreeDSFlow> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ThreeDSFlow createFromParcel(Parcel parcel) {
                return ThreeDSFlow.values()[parcel.readInt()];
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ThreeDSFlow[] newArray(int i10) {
                return new ThreeDSFlow[i10];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(ordinal());
        }
    }

    public class a implements Parcelable.Creator<ThreeDS2Info> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThreeDS2Info createFromParcel(Parcel parcel) {
            return new ThreeDS2Info(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThreeDS2Info[] newArray(int i10) {
            return new ThreeDS2Info[i10];
        }
    }

    public ThreeDS2Info(AuthStatus authStatus, String str) {
        this.f39821a = authStatus;
        this.f39822b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException a() {
        return new PaymentException(PaymentError.getThreeDS2Error("AuthResponse can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException b() {
        return new PaymentException(PaymentError.getThreeDS2Error("CallbackUrl can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException c() {
        return new PaymentException(PaymentError.getThreeDS2Error("DsCert can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException d() {
        return new PaymentException(PaymentError.getThreeDS2Error("DsRefId can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException e() {
        return new PaymentException(PaymentError.getThreeDS2Error("DsRootCa can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException f() {
        return new PaymentException(PaymentError.getThreeDS2Error("ProtocolVersion can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException g() {
        return new PaymentException(PaymentError.getThreeDS2Error("ThreeDSFlow can't be null"));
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
            ThreeDS2Info threeDS2Info = (ThreeDS2Info) obj;
            if (this.f39821a == threeDS2Info.f39821a && Objects.equals(this.f39822b, threeDS2Info.f39822b) && Objects.equals(this.f39828h, threeDS2Info.f39828h) && Objects.equals(this.f39829i, threeDS2Info.f39829i) && Objects.equals(this.f39830j, threeDS2Info.f39830j) && Objects.equals(this.f39831k, threeDS2Info.f39831k) && Objects.equals(this.f39823c, threeDS2Info.f39823c) && Objects.equals(this.f39824d, threeDS2Info.f39824d) && Objects.equals(this.f39825e, threeDS2Info.f39825e) && Objects.equals(this.f39826f, threeDS2Info.f39826f) && Objects.equals(this.f39827g, threeDS2Info.f39827g)) {
                return true;
            }
        }
        return false;
    }

    public String getAuthResponse() {
        return this.f39822b;
    }

    public AuthStatus getAuthStatus() {
        return this.f39821a;
    }

    public String getBrand() {
        return this.f39824d;
    }

    public String getCallbackUrl() {
        return this.f39826f;
    }

    public String getCardHolderInfo() {
        return this.f39823c;
    }

    public String getChallengeCompletionCallbackUrl() {
        return this.f39827g;
    }

    public String getDsCert() {
        return this.f39829i;
    }

    public String getDsRefId() {
        return this.f39828h;
    }

    public String getDsRootCa() {
        return this.f39830j;
    }

    public String getProtocolVersion() {
        return this.f39825e;
    }

    public ThreeDSFlow getThreeDSFlow() {
        return this.f39831k;
    }

    public int hashCode() {
        return Objects.hash(this.f39821a, this.f39822b, this.f39828h, this.f39829i, this.f39830j, this.f39831k, this.f39823c, this.f39824d, this.f39825e, this.f39826f, this.f39827g);
    }

    public boolean isAuthParamsRequired() {
        return AuthStatus.AUTH_PARAMS_REQUIRED.equals(this.f39821a);
    }

    public boolean isChallengeRequired() {
        return AuthStatus.CHALLENGE_REQUIRED.equals(this.f39821a);
    }

    public String requireAuthResponse() throws PaymentException {
        return (String) Optional.ofNullable(this.f39822b).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(16));
    }

    public String requireCallbackUrl() throws PaymentException {
        return (String) Optional.ofNullable(this.f39826f).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(21));
    }

    public String requireDsCert() throws PaymentException {
        return (String) Optional.ofNullable(this.f39829i).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(18));
    }

    public String requireDsRefId() throws PaymentException {
        return (String) Optional.ofNullable(this.f39828h).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(17));
    }

    public String requireDsRootCa() throws PaymentException {
        return (String) Optional.ofNullable(this.f39830j).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(20));
    }

    public String requireProtocolVersion() throws PaymentException {
        return (String) Optional.ofNullable(this.f39825e).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(22));
    }

    public ThreeDSFlow requireThreeDSFlow() throws PaymentException {
        return (ThreeDSFlow) Optional.ofNullable(this.f39831k).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(19));
    }

    public void setBrand(String str) {
        this.f39824d = str;
    }

    public void setCallbackUrl(String str) {
        this.f39826f = str;
    }

    public void setCardHolderInfo(String str) {
        this.f39823c = str;
    }

    public void setChallengeCompletionCallbackUrl(String str) {
        this.f39827g = str;
    }

    public void setDsCert(String str) {
        this.f39829i = str;
    }

    public void setDsRefId(String str) {
        this.f39828h = str;
    }

    public void setDsRootCa(String str) {
        this.f39830j = str;
    }

    public void setProtocolVersion(String str) {
        this.f39825e = str;
    }

    public void setThreeDSFlow(ThreeDSFlow threeDSFlow) {
        this.f39831k = threeDSFlow;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39821a, 0);
        parcel.writeString(this.f39822b);
        parcel.writeString(this.f39828h);
        parcel.writeString(this.f39829i);
        parcel.writeString(this.f39830j);
        parcel.writeParcelable(this.f39831k, 0);
        parcel.writeString(this.f39823c);
        parcel.writeString(this.f39824d);
        parcel.writeString(this.f39825e);
        parcel.writeString(this.f39826f);
        parcel.writeString(this.f39827g);
    }

    public ThreeDS2Info(Parcel parcel) {
        this.f39821a = (AuthStatus) parcel.readParcelable(AuthStatus.class.getClassLoader());
        this.f39822b = parcel.readString();
        this.f39828h = parcel.readString();
        this.f39829i = parcel.readString();
        this.f39830j = parcel.readString();
        this.f39831k = (ThreeDSFlow) parcel.readParcelable(ThreeDSFlow.class.getClassLoader());
        this.f39823c = parcel.readString();
        this.f39824d = parcel.readString();
        this.f39825e = parcel.readString();
        this.f39826f = parcel.readString();
        this.f39827g = parcel.readString();
    }
}

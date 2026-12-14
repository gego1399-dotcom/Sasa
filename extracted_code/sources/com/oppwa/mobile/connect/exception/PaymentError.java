package com.oppwa.mobile.connect.exception;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class PaymentError implements Parcelable {
    public static final Parcelable.Creator<PaymentError> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private ErrorCode f39532a;

    /* renamed from: b, reason: collision with root package name */
    private String f39533b;

    /* renamed from: c, reason: collision with root package name */
    private String f39534c;

    public class a implements Parcelable.Creator<PaymentError> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaymentError createFromParcel(Parcel parcel) {
            return new PaymentError(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaymentError[] newArray(int i10) {
            return new PaymentError[i10];
        }
    }

    public /* synthetic */ PaymentError(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static PaymentError getAffirmError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_AFFIRM, str);
    }

    public static PaymentError getAfterpayPacificError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_AFTERPAY_PACIFIC, str);
    }

    public static PaymentError getAmazonPayError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_AMAZON_PAY, str);
    }

    public static PaymentError getAsyncCallbackFailedError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_ASYNC_CALLBACK_FAILED, str);
    }

    public static PaymentError getBancontactLinkAppNotInstalledError() {
        return new PaymentError(ErrorCode.ERROR_CODE_BANCONTACT_LINK, "Bancontact Link app is not installed.");
    }

    public static PaymentError getBancontactLinkAppSchemeUrlMissingError() {
        return new PaymentError(ErrorCode.ERROR_CODE_BANCONTACT_LINK, "Bancontact Link app scheme URL is missing.");
    }

    public static PaymentError getBlikError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_BLIK, str);
    }

    public static PaymentError getCashAppPayError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_CASH_APP_PAY, str);
    }

    public static PaymentError getCheckoutSettingsMissedError() {
        return new PaymentError(ErrorCode.ERROR_CODE_CHECKOUT_SETTINGS_MISSED, "CheckoutSettings is null.");
    }

    public static PaymentError getNoAvailablePaymentMethodsError() {
        return new PaymentError(ErrorCode.ERROR_CODE_NO_AVAILABLE_PAYMENT_METHODS, "There are no available payment methods in checkout.");
    }

    public static PaymentError getOnBeforeSubmitError() {
        return new PaymentError(ErrorCode.ERROR_CODE_ON_BEFORE_SUBMIT, "No object returned during onBeforeSubmit");
    }

    public static PaymentError getPaymentMethodNotAvailableError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, "Payment method is not available.");
    }

    public static PaymentError getPaymentParamsAccountVerificationInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_ACCOUNT_VERIFICATION_INVALID, "The account verification is not valid.");
    }

    public static PaymentError getPaymentParamsBankAccountBankCodeInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_BANK_CODE_INVALID, "The Bank code is not valid");
    }

    public static PaymentError getPaymentParamsBankAccountBicInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_BIC_INVALID, "The Bic is not valid");
    }

    public static PaymentError getPaymentParamsBankAccountHolderInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_HOLDER_INVALID, "The account holder is not valid.");
    }

    public static PaymentError getPaymentParamsBankAccountIbanInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_IBAN_INVALID, "The IBAN is not valid.");
    }

    public static PaymentError getPaymentParamsBankAccountNumberInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_NUMBER_INVALID, "The Account number is not valid");
    }

    public static PaymentError getPaymentParamsBankNameInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_BANK_NAME_INVALID, "The bank name is not valid");
    }

    public static PaymentError getPaymentParamsCardCvvInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CARD_CVV_INVALID, "The card cvv is not valid.");
    }

    public static PaymentError getPaymentParamsCardExpiredError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CARD_EXPIRED, "The card is expired.");
    }

    public static PaymentError getPaymentParamsCardHolderInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CARD_HOLDER_INVALID, "The card holder is not valid.");
    }

    public static PaymentError getPaymentParamsCardMonthInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CARD_MONTH_INVALID, "The card expiry month is not valid.");
    }

    public static PaymentError getPaymentParamsCardNumberInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CARD_NUMBER_INVALID, "The card number is not valid.");
    }

    public static PaymentError getPaymentParamsCardYearInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CARD_YEAR_INVALID, "The card expiry year is not valid.");
    }

    public static PaymentError getPaymentParamsCheckoutIdInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_CHECKOUT_ID_INVALID, "The checkout ID is not valid.");
    }

    public static PaymentError getPaymentParamsCountryCodeInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_COUNTRY_CODE_INVALID, "The country code is not valid");
    }

    public static PaymentError getPaymentParamsEmailInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_EMAIL_INVALID, "The email is not valid");
    }

    public static PaymentError getPaymentParamsGooglePayTokenInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, "The Google Pay payment token data is invalid");
    }

    public static PaymentError getPaymentParamsInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_INVALID, "The payment params are not valid.");
    }

    public static PaymentError getPaymentParamsMobilePhoneInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_MOBILE_PHONE_INVALID, "The mobile phone number is not valid");
    }

    public static PaymentError getPaymentParamsNationalIdentifierInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_NATIONAL_IDENTIFIER_INVALID, "The national identifier is not valid");
    }

    public static PaymentError getPaymentParamsPaymentSchemeInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_PAYMENT_BRAND_INVALID, "The payment scheme is not valid.");
    }

    public static PaymentError getPaymentParamsPaymentTokenMissingError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_PAYMENT_TOKEN_MISSING, "The payment token is missing.");
    }

    public static PaymentError getPaymentParamsRoutingNumberInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_ROUTING_NUMBER_INVALID, "The Routing number is not valid");
    }

    public static PaymentError getPaymentParamsSofortCountryInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_BANK_ACCOUNT_COUNTRY_INVALID, "The SOFORT country is not valid.");
    }

    public static PaymentError getPaymentParamsTokenInvalidError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_TOKEN_INVALID, "The provided token is not valid.");
    }

    public static PaymentError getPaymentProviderConnectionFailureError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PROVIDER_CONNECTION_FAILURE, "Unexpected connection error.");
    }

    public static PaymentError getPaymentProviderConnectionMalformedResponseError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PROVIDER_CONNECTION_MALFORMED_RESPONSE, "Malformed server response.", str);
    }

    public static PaymentError getPaymentProviderInternalError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PROVIDER_INTERNAL_ERROR, str);
    }

    public static PaymentError getPaymentProviderNotInitializedError() {
        return new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PROVIDER_NOT_INITIALIZED, "The provider must be initialized prior to using any methods. Please initialize the provider via initializeProvider()");
    }

    public static PaymentError getSamsungPayCardInfoUpdatedError(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return new PaymentError(ErrorCode.ERROR_CODE_SAMSUNGPAY, "SamsungPay wasn't able to update card info. See stack trace in getErrorInfo().", stringWriter.toString());
    }

    public static PaymentError getSamsungPayCheckStatusError(int i10, Bundle bundle) {
        return new PaymentError(ErrorCode.ERROR_CODE_SAMSUNGPAY, "Samsung pay failed to start. Error message: " + i10 + ", " + bundle);
    }

    public static PaymentError getSamsungPayCustomSheetPaymentInfoError() {
        return new PaymentError(ErrorCode.ERROR_CODE_SAMSUNGPAY, "SamsungPay's Custom sheet payment info object is not set.");
    }

    public static PaymentError getSamsungPayServiceIdError() {
        return new PaymentError(ErrorCode.ERROR_CODE_SAMSUNGPAY, "SamsungPay's serviceId is not set.");
    }

    public static PaymentError getSamsungPayTokenError(int i10, Bundle bundle) {
        return new PaymentError(ErrorCode.ERROR_CODE_SAMSUNGPAY, "SamsungPay's Payment manager failed. Error message: " + i10 + ", " + bundle);
    }

    public static PaymentError getThreeDS2ChallengeCanceledError() {
        return new PaymentError(ErrorCode.ERROR_CODE_THREEDS2_CANCELED, "Challenge is canceled.");
    }

    public static PaymentError getThreeDS2Error(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_THREEDS2_FAILED, str);
    }

    public static PaymentError getThreeDS2TimedOutError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_THREEDS2_TIMED_OUT, str);
    }

    public static PaymentError getTransactionAbortedError() {
        return new PaymentError(ErrorCode.ERROR_CODE_TRANSACTION_ABORTED, "Transaction was aborted.");
    }

    public static PaymentError getUiComponentError(String str) {
        return new PaymentError(ErrorCode.ERROR_CODE_UI_COMPONENT, str);
    }

    public static PaymentError getUnexpectedExceptionError(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return new PaymentError(ErrorCode.ERROR_CODE_UNEXPECTED_EXCEPTION, "Unexpected exception is thrown. See stack trace in getErrorInfo().", stringWriter.toString());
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
            PaymentError paymentError = (PaymentError) obj;
            if (this.f39532a == paymentError.f39532a && Objects.equals(this.f39533b, paymentError.f39533b) && Objects.equals(this.f39534c, paymentError.f39534c)) {
                return true;
            }
        }
        return false;
    }

    public ErrorCode getErrorCode() {
        return this.f39532a;
    }

    public String getErrorInfo() {
        return this.f39534c;
    }

    public String getErrorMessage() {
        return this.f39533b;
    }

    public int hashCode() {
        return Objects.hash(this.f39532a, this.f39533b, this.f39534c);
    }

    public void setErrorCode(ErrorCode errorCode) {
        this.f39532a = errorCode;
    }

    public void setErrorInfo(String str) {
        this.f39534c = str;
    }

    public void setErrorMessage(String str) {
        this.f39533b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f39532a.ordinal());
        parcel.writeString(this.f39533b);
        parcel.writeString(this.f39534c);
    }

    public PaymentError(ErrorCode errorCode, String str) {
        this.f39532a = errorCode;
        this.f39533b = str;
    }

    public PaymentError(ErrorCode errorCode, String str, String str2) {
        this.f39532a = errorCode;
        this.f39533b = str;
        this.f39534c = str2;
    }

    private PaymentError(Parcel parcel) {
        this.f39532a = ErrorCode.values()[parcel.readInt()];
        this.f39533b = (String) Optional.ofNullable(parcel.readString()).orElse("");
        this.f39534c = parcel.readString();
    }
}

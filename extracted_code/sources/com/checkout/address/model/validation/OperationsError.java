package com.checkout.address.model.validation;

import I8.a;
import com.talabat.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/checkout/address/model/validation/OperationsError;", "LI8/a;", "RequiredFieldError", "MaxLengthError", "MinLengthError", "InvalidFormatEmailError", "Lcom/checkout/address/model/validation/OperationsError$InvalidFormatEmailError;", "Lcom/checkout/address/model/validation/OperationsError$MaxLengthError;", "Lcom/checkout/address/model/validation/OperationsError$MinLengthError;", "Lcom/checkout/address/model/validation/OperationsError$RequiredFieldError;", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class OperationsError extends a {
    public static final int $stable = a.$stable;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/checkout/address/model/validation/OperationsError$InvalidFormatEmailError;", "Lcom/checkout/address/model/validation/OperationsError;", "LO8/a;", "resourceProvider", "<init>", "(LO8/a;)V", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidFormatEmailError extends OperationsError {
        public static final int $stable = a.$stable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidFormatEmailError(O8.a resourceProvider) {
            super(resourceProvider.a(R.string.cko_form_email_format_invalid), null);
            Intrinsics.d(resourceProvider, "resourceProvider");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/checkout/address/model/validation/OperationsError$MaxLengthError;", "Lcom/checkout/address/model/validation/OperationsError;", "LO8/a;", "resourceProvider", "", "maxLength", "<init>", "(LO8/a;I)V", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MaxLengthError extends OperationsError {
        public static final int $stable = a.$stable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxLengthError(O8.a resourceProvider, int i10) {
            super(resourceProvider.b(R.string.cko_form_exceed_character_limit, String.valueOf(i10)), null);
            Intrinsics.d(resourceProvider, "resourceProvider");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/checkout/address/model/validation/OperationsError$MinLengthError;", "Lcom/checkout/address/model/validation/OperationsError;", "LO8/a;", "resourceProvider", "<init>", "(LO8/a;)V", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MinLengthError extends OperationsError {
        public static final int $stable = a.$stable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MinLengthError(O8.a resourceProvider) {
            super(resourceProvider.a(R.string.cko_form_insufficient_characters), null);
            Intrinsics.d(resourceProvider, "resourceProvider");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/checkout/address/model/validation/OperationsError$RequiredFieldError;", "Lcom/checkout/address/model/validation/OperationsError;", "LO8/a;", "resourceProvider", "<init>", "(LO8/a;)V", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RequiredFieldError extends OperationsError {
        public static final int $stable = a.$stable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequiredFieldError(O8.a resourceProvider) {
            super(resourceProvider.a(R.string.cko_form_required), null);
            Intrinsics.d(resourceProvider, "resourceProvider");
        }
    }

    public OperationsError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super(str);
    }
}

package com.oppwa.mobile.connect.exception;

import java.util.Objects;

/* loaded from: classes4.dex */
public class PaymentException extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private final PaymentError f39535a;

    public PaymentException(PaymentError paymentError) {
        super(paymentError.getErrorCode() + ": " + paymentError.getErrorMessage());
        this.f39535a = paymentError;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f39535a.equals(((PaymentException) obj).f39535a);
    }

    public PaymentError getError() {
        return this.f39535a;
    }

    public int hashCode() {
        return Objects.hash(this.f39535a);
    }

    public PaymentException(PaymentError paymentError, Throwable th2) {
        super(paymentError.getErrorCode() + ": " + paymentError.getErrorMessage(), th2);
        this.f39535a = paymentError;
    }
}

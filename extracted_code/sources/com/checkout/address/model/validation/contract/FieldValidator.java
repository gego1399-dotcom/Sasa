package com.checkout.address.model.validation.contract;

import N8.c;
import O8.a;
import com.checkout.address.model.validation.FieldValidationRequest;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/checkout/address/model/validation/contract/FieldValidator;", "", "LO8/a;", "resourceProvider", "<init>", "(LO8/a;)V", "Lcom/checkout/address/model/validation/FieldValidationRequest;", SentryBaseEvent.JsonKeys.REQUEST, "LN8/c;", "", "validate", "(Lcom/checkout/address/model/validation/FieldValidationRequest;)LN8/c;", "LO8/a;", "getResourceProvider", "()LO8/a;", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class FieldValidator {
    public static final int $stable = 8;
    private final a resourceProvider;

    public FieldValidator(a resourceProvider) {
        Intrinsics.d(resourceProvider, "resourceProvider");
        this.resourceProvider = resourceProvider;
    }

    public final a getResourceProvider() {
        return this.resourceProvider;
    }

    public abstract c validate(FieldValidationRequest request);
}

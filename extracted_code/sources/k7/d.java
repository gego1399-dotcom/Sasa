package k7;

import com.checkout.address.model.validation.FieldValidationRequest;
import com.checkout.address.model.validation.OperationsError;
import com.checkout.address.model.validation.contract.FieldValidator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class d extends FieldValidator {
    @Override // com.checkout.address.model.validation.contract.FieldValidator
    public final N8.c validate(FieldValidationRequest request) {
        Intrinsics.d(request, "request");
        return (!StringsKt.G1(request.getInputValue()) || request.isOptional()) ? new N8.b(Unit.INSTANCE) : new N8.a(new OperationsError.RequiredFieldError(getResourceProvider()));
    }
}

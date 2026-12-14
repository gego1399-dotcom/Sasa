package k7;

import com.checkout.address.model.validation.FieldValidationRequest;
import com.checkout.address.model.validation.OperationsError;
import com.checkout.address.model.validation.contract.FieldValidator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: k7.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4023b extends FieldValidator {
    @Override // com.checkout.address.model.validation.contract.FieldValidator
    public final N8.c validate(FieldValidationRequest request) {
        int intValue;
        Intrinsics.d(request, "request");
        if (StringsKt.G1(request.getInputValue())) {
            return new N8.b(Unit.INSTANCE);
        }
        Integer maxLength = request.getMaxLength();
        if (maxLength != null && request.getInputValue().length() > (intValue = maxLength.intValue())) {
            return new N8.a(new OperationsError.MaxLengthError(getResourceProvider(), intValue));
        }
        Integer minLength = request.getMinLength();
        if (minLength != null) {
            if (request.getInputValue().length() < minLength.intValue()) {
                return new N8.a(new OperationsError.MinLengthError(getResourceProvider()));
            }
        }
        return new N8.b(Unit.INSTANCE);
    }
}

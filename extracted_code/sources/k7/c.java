package k7;

import com.checkout.address.model.validation.FieldValidationRequest;
import com.checkout.address.model.validation.OperationsError;
import com.checkout.address.model.validation.contract.FieldValidator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class c extends FieldValidator {
    @Override // com.checkout.address.model.validation.contract.FieldValidator
    public final N8.c validate(FieldValidationRequest request) {
        Intrinsics.d(request, "request");
        if (StringsKt.G1(request.getInputValue())) {
            return new N8.b(Unit.INSTANCE);
        }
        return !j7.c.f49946a.c(request.getInputValue()) ? new N8.a(new OperationsError.InvalidFormatEmailError(getResourceProvider())) : new N8.b(Unit.INSTANCE);
    }
}

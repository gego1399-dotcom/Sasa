package k7;

import android.util.Patterns;
import com.checkout.address.model.validation.FieldValidationRequest;
import com.checkout.address.model.validation.OperationsError;
import com.checkout.address.model.validation.contract.FieldValidator;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: k7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4022a extends FieldValidator {

    /* renamed from: a, reason: collision with root package name */
    public final Pattern f50543a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4022a(O8.a aVar) {
        super(aVar);
        Pattern EMAIL_ADDRESS = Patterns.EMAIL_ADDRESS;
        Intrinsics.c(EMAIL_ADDRESS, "EMAIL_ADDRESS");
        this.f50543a = EMAIL_ADDRESS;
    }

    @Override // com.checkout.address.model.validation.contract.FieldValidator
    public final N8.c validate(FieldValidationRequest request) {
        Intrinsics.d(request, "request");
        if (!StringsKt.G1(request.getInputValue()) && !this.f50543a.matcher(request.getInputValue()).matches()) {
            return new N8.a(new OperationsError.InvalidFormatEmailError(getResourceProvider()));
        }
        return new N8.b(Unit.INSTANCE);
    }
}

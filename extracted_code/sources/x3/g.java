package X3;

import A.B;
import Rj.InterfaceC0848d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import q1.AbstractC4629a;

/* loaded from: classes3.dex */
public final class g extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18259c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KSerializer f18260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(KSerializer kSerializer, int i10) {
        super(0);
        this.f18259c = i10;
        this.f18260d = kSerializer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18259c) {
            case 0:
                throw new IllegalArgumentException("Cannot generate NavArguments for polymorphic serializer " + this.f18260d + ". Arguments can only be generated from concrete classes or objects.");
            default:
                StringBuilder sb2 = new StringBuilder("Cannot generate route pattern from polymorphic class ");
                InterfaceC0848d f6 = AbstractC4629a.f(this.f18260d.getDescriptor());
                throw new IllegalArgumentException(B.q(sb2, f6 != null ? f6.v() : null, ". Routes can only be generated from concrete classes or objects."));
        }
    }
}

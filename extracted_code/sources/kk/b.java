package Kk;

import B.O0;
import Qk.AbstractC0744z;
import ak.InterfaceC1183b;
import dk.AbstractC3018n;

/* loaded from: classes4.dex */
public final class b extends O0 {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3018n f9273b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(InterfaceC1183b interfaceC1183b, AbstractC0744z abstractC0744z) {
        super(abstractC0744z);
        if (abstractC0744z == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.f9273b = (AbstractC3018n) interfaceC1183b;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.f9273b + "}";
    }
}

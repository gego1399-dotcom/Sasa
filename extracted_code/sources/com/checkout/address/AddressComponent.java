package com.checkout.address;

import A8.d;
import B.F;
import D9.g;
import T0.C0929t0;
import U.l;
import a4.C1123a;
import a7.C1132a;
import android.content.Context;
import android.view.View;
import com.checkout.address.di.AddressButtonComponent;
import com.checkout.components.interfaces.api.StandaloneComponent;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.AddressComponentConfig;
import com.checkout.components.interfaces.model.ComponentName;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/checkout/address/AddressComponent;", "Lcom/checkout/components/interfaces/api/StandaloneComponent;", "Lcom/checkout/components/interfaces/model/AddressComponentConfig;", "config", "Lcom/checkout/address/di/AddressButtonComponent;", "di", "<init>", "(Lcom/checkout/components/interfaces/model/AddressComponentConfig;Lcom/checkout/address/di/AddressButtonComponent;)V", "(Lcom/checkout/components/interfaces/model/AddressComponentConfig;)V", "", "Render", "(Lh0/o;I)V", "Landroid/view/View;", "container", "provideView", "(Landroid/view/View;)Landroid/view/View;", "", "message", "showError", "(Ljava/lang/String;)V", "hideError", "()V", "Lcom/checkout/components/interfaces/model/ComponentName;", "b", "Lcom/checkout/components/interfaces/model/ComponentName;", "getName", "()Lcom/checkout/components/interfaces/model/ComponentName;", "name", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressComponent implements StandaloneComponent {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final AddressButtonComponent f25569a;

    /* renamed from: b, reason: collision with root package name */
    private final ComponentName.Address f25570b;

    /* renamed from: c, reason: collision with root package name */
    private final Lazy f25571c;

    public AddressComponent(AddressComponentConfig config, AddressButtonComponent di2) {
        Intrinsics.d(config, "config");
        Intrinsics.d(di2, "di");
        this.f25569a = di2;
        this.f25570b = config.getName();
        this.f25571c = LazyKt.lazy(new l(10, config, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(AddressComponent addressComponent, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        addressComponent.Render(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final void Render(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-319529753);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            ((C1132a) this.f25571c.getValue()).a(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new g(i10, 3, this);
        }
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final ComponentName getName() {
        return this.f25570b;
    }

    public final void hideError() {
        this.f25569a.errorMessageRepository().update((PrimitiveStateFlowRepository<String>) null);
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, 1427821313, new F(18, this)));
        return c0929t0;
    }

    public final void showError(String message) {
        Intrinsics.d(message, "message");
        this.f25569a.errorMessageRepository().update((PrimitiveStateFlowRepository<String>) message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1132a a(AddressComponentConfig addressComponentConfig, AddressComponent addressComponent) {
        return new C1132a(addressComponentConfig, addressComponent.f25569a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(AddressComponent addressComponent, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(i10 & 1, (i10 & 3) != 2)) {
            addressComponent.Render(c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddressComponent(AddressComponentConfig config) {
        this(config, new d(new C1123a(6)));
        Intrinsics.d(config, "config");
    }
}

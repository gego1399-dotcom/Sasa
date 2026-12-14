package com.checkout.components.paymentmethods;

import A2.k;
import Bj.h;
import Em.X;
import G8.o;
import G8.s;
import T0.C0929t0;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import com.checkout.components.interfaces.component.ApmChangeHandler;
import com.checkout.components.interfaces.component.BasePaymentMethodComponent;
import com.checkout.components.interfaces.error.a;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.UpdateDetails;
import com.checkout.components.paymentmethods.BaseRedirectComponent;
import dl.J;
import dl.W;
import j0.f;
import kl.C4061e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import m7.e;
import o9.AbstractC4494b;
import p0.C4557b;
import t2.C4843a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH$¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010/\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020$008$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/checkout/components/paymentmethods/BaseRedirectComponent;", "Lcom/checkout/components/interfaces/component/BasePaymentMethodComponent;", "LG8/s;", "config", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "paymentMethodName", "<init>", "(LG8/s;Lcom/checkout/components/interfaces/model/PaymentMethodName;)V", "Landroidx/lifecycle/i0;", "createViewModelFactory", "()Landroidx/lifecycle/i0;", "", "isAvailable", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tokenize", "submit", "invokeOnChange", "()V", "isValid", "Lcom/checkout/components/interfaces/model/UpdateDetails;", "updateDetails", "update", "(Lcom/checkout/components/interfaces/model/UpdateDetails;)V", "Landroid/view/View;", "container", "provideView", "(Landroid/view/View;)Landroid/view/View;", "p", "LG8/s;", "getConfig", "()LG8/s;", "q", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "getPaymentMethodName", "()Lcom/checkout/components/interfaces/model/PaymentMethodName;", "Lo9/b;", "t", "Lkotlin/Lazy;", "getViewModel", "()Lo9/b;", "viewModel", "Lcom/checkout/components/interfaces/model/ComponentName;", "c", "Lcom/checkout/components/interfaces/model/ComponentName;", "getName", "()Lcom/checkout/components/interfaces/model/ComponentName;", "name", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "viewModelClass", "", "getViewModelKey", "()Ljava/lang/String;", "viewModelKey", "payment-methods-core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseRedirectComponent extends BasePaymentMethodComponent {
    public static final int $stable = 8;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final s config;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final PaymentMethodName paymentMethodName;

    /* renamed from: r, reason: collision with root package name */
    public final PaymentMethodName f26324r;

    /* renamed from: s, reason: collision with root package name */
    public final Lazy f26325s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public final Lazy viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRedirectComponent(s config, PaymentMethodName paymentMethodName) {
        super(o.f5625j);
        Intrinsics.d(config, "config");
        Intrinsics.d(paymentMethodName, "paymentMethodName");
        this.config = config;
        this.paymentMethodName = paymentMethodName;
        this.f26324r = paymentMethodName;
        final int i10 = 0;
        this.f26325s = LazyKt.lazy(new Function0(this) { // from class: n9.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseRedirectComponent f52227b;

            {
                this.f52227b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        m0 m0Var = this.f52227b.config.f5662s;
                        return m0Var == null ? new m0() : m0Var;
                    default:
                        BaseRedirectComponent baseRedirectComponent = this.f52227b;
                        m0 store = (m0) baseRedirectComponent.f26325s.getValue();
                        i0 factory = baseRedirectComponent.createViewModelFactory();
                        C4843a defaultCreationExtras = C4843a.f55088b;
                        Intrinsics.d(store, "store");
                        Intrinsics.d(factory, "factory");
                        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
                        X x10 = new X(store, factory, defaultCreationExtras);
                        String key = baseRedirectComponent.getViewModelKey();
                        Class<? extends AbstractC4494b> modelClass = baseRedirectComponent.getViewModelClass();
                        Intrinsics.d(key, "key");
                        Intrinsics.d(modelClass, "modelClass");
                        x10.h(k.D(modelClass), key);
                        throw new ClassCastException();
                }
            }
        });
        final int i11 = 1;
        this.viewModel = LazyKt.lazy(new Function0(this) { // from class: n9.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseRedirectComponent f52227b;

            {
                this.f52227b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        m0 m0Var = this.f52227b.config.f5662s;
                        return m0Var == null ? new m0() : m0Var;
                    default:
                        BaseRedirectComponent baseRedirectComponent = this.f52227b;
                        m0 store = (m0) baseRedirectComponent.f26325s.getValue();
                        i0 factory = baseRedirectComponent.createViewModelFactory();
                        C4843a defaultCreationExtras = C4843a.f55088b;
                        Intrinsics.d(store, "store");
                        Intrinsics.d(factory, "factory");
                        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
                        X x10 = new X(store, factory, defaultCreationExtras);
                        String key = baseRedirectComponent.getViewModelKey();
                        Class<? extends AbstractC4494b> modelClass = baseRedirectComponent.getViewModelClass();
                        Intrinsics.d(key, "key");
                        Intrinsics.d(modelClass, "modelClass");
                        x10.h(k.D(modelClass), key);
                        throw new ClassCastException();
                }
            }
        });
    }

    public abstract i0 createViewModelFactory();

    public final s getConfig() {
        return this.config;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public ComponentName getName() {
        return this.f26324r;
    }

    public final PaymentMethodName getPaymentMethodName() {
        return this.paymentMethodName;
    }

    public final AbstractC4494b getViewModel() {
        if (this.viewModel.getValue() == null) {
            return null;
        }
        throw new ClassCastException();
    }

    public abstract Class<? extends AbstractC4494b> getViewModelClass();

    public String getViewModelKey() {
        return f.i(getViewModelClass().getSimpleName(), "-", this.config.f5647b.getId());
    }

    public final void invokeOnChange() {
        ApmChangeHandler apmChangeHandler = this.config.f5661r;
        if (apmChangeHandler != null) {
            apmChangeHandler.onChange(this);
        }
    }

    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    public Object isAvailable(Continuation<? super Boolean> continuation) {
        return Boolean.TRUE;
    }

    @Override // com.checkout.components.interfaces.api.Validatable
    public Object isValid(Continuation<? super Boolean> continuation) {
        getViewModel();
        throw null;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, 2095849543, new e(5, this)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public Object submit(Continuation<? super Unit> continuation) {
        C4061e c4061e = W.f42970a;
        Object C9 = J.C(il.o.f47249a.f44245e, new S7.f(this, null, 16), continuation);
        return C9 == h.getCOROUTINE_SUSPENDED() ? C9 : Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.Tokenizable
    public Object tokenize(Continuation<? super Unit> continuation) {
        s sVar = this.config;
        sVar.f5657l.onError(this, a.d(sVar.f5653h));
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public void update(UpdateDetails updateDetails) {
        Intrinsics.d(updateDetails, "updateDetails");
        s sVar = this.config;
        sVar.f5657l.onError(this, a.d(sVar.f5653h));
    }
}

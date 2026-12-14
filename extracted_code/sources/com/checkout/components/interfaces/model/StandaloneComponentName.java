package com.checkout.components.interfaces.model;

import com.checkout.components.interfaces.api.StandaloneComponent;
import com.checkout.components.interfaces.component.StandaloneComponentOption;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/checkout/components/interfaces/model/StandaloneComponentName;", "Lcom/checkout/components/interfaces/api/StandaloneComponent;", "C", "Lcom/checkout/components/interfaces/model/ComponentName;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getValue", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/checkout/components/interfaces/component/StandaloneComponentOption;", "b", "Lcom/checkout/components/interfaces/component/StandaloneComponentOption;", "getOption", "()Lcom/checkout/components/interfaces/component/StandaloneComponentOption;", "option", "Lcom/checkout/components/interfaces/model/ComponentName$Address;", "Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class StandaloneComponentName<C extends StandaloneComponent> implements ComponentName {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final StandaloneComponentOption option;

    public StandaloneComponentName(String str, StandaloneComponentOption standaloneComponentOption, DefaultConstructorMarker defaultConstructorMarker) {
        this.value = str;
        this.option = standaloneComponentOption;
    }

    public final StandaloneComponentOption getOption() {
        return this.option;
    }

    @Override // com.checkout.components.interfaces.model.ComponentName
    public final String getValue() {
        return this.value;
    }

    public final String toString() {
        return this.value;
    }
}

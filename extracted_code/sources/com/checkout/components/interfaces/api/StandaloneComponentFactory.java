package com.checkout.components.interfaces.api;

import com.checkout.components.interfaces.model.StandaloneComponentName;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H&¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/api/StandaloneComponentFactory;", "", "create", "C", "Lcom/checkout/components/interfaces/api/StandaloneComponent;", "componentName", "Lcom/checkout/components/interfaces/model/StandaloneComponentName;", "(Lcom/checkout/components/interfaces/model/StandaloneComponentName;)Lcom/checkout/components/interfaces/api/StandaloneComponent;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface StandaloneComponentFactory {
    <C extends StandaloneComponent> C create(StandaloneComponentName<? extends C> componentName);
}

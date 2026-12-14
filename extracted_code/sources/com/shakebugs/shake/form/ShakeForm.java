package com.shakebugs.shake.form;

import Ne.a;
import Ne.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/shakebugs/shake/form/ShakeForm;", "", "components", "", "Lcom/shakebugs/shake/form/ShakeFormComponent;", "(Ljava/util/List;)V", "getComponents", "()Ljava/util/List;", "setComponents", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ShakeForm {

    @a
    @c("components")
    private List<ShakeFormComponent> components;

    public ShakeForm(List<ShakeFormComponent> components) {
        Intrinsics.d(components, "components");
        this.components = components;
    }

    public final List<ShakeFormComponent> getComponents() {
        return this.components;
    }

    public final void setComponents(List<ShakeFormComponent> list) {
        Intrinsics.d(list, "<set-?>");
        this.components = list;
    }
}

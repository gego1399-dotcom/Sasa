package com.shakebugs.shake.form;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u001b\u0010\u001cB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u001b\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/shakebugs/shake/form/ShakePicker;", "Lcom/shakebugs/shake/form/ShakeFormComponent;", "", "key", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "", "label", "Ljava/lang/Integer;", "getLabel", "()Ljava/lang/Integer;", "setLabel", "(Ljava/lang/Integer;)V", "labelValue", "getLabelValue", "setLabelValue", "", "Lcom/shakebugs/shake/form/ShakePickerItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Companion", "a", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ShakePicker extends ShakeFormComponent {
    public static final String TYPE = "picker";
    private List<ShakePickerItem> items;
    private String key;
    private Integer label;
    private String labelValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShakePicker(String key, int i10, List<ShakePickerItem> items) {
        super(TYPE, 0, 2, null);
        Intrinsics.d(key, "key");
        Intrinsics.d(items, "items");
        this.key = "";
        this.items = new ArrayList();
        this.key = key;
        this.label = Integer.valueOf(i10);
        this.items = items;
    }

    public final List<ShakePickerItem> getItems() {
        return this.items;
    }

    public final String getKey() {
        return this.key;
    }

    public final Integer getLabel() {
        return this.label;
    }

    public final String getLabelValue() {
        return this.labelValue;
    }

    public final void setItems(List<ShakePickerItem> list) {
        Intrinsics.d(list, "<set-?>");
        this.items = list;
    }

    public final void setKey(String str) {
        Intrinsics.d(str, "<set-?>");
        this.key = str;
    }

    public final void setLabel(Integer num) {
        this.label = num;
    }

    public final void setLabelValue(String str) {
        this.labelValue = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShakePicker(String key, String str, List<ShakePickerItem> items) {
        super(TYPE, 0, 2, null);
        Intrinsics.d(key, "key");
        Intrinsics.d(items, "items");
        this.key = "";
        new ArrayList();
        this.key = key;
        this.labelValue = str;
        this.items = items;
    }
}

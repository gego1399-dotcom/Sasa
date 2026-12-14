package com.shakebugs.shake.form;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/shakebugs/shake/form/ShakeTextInput;", "Lcom/shakebugs/shake/form/ShakeFormComponent;", "", "key", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "", "label", "Ljava/lang/Integer;", "getLabel", "()Ljava/lang/Integer;", "setLabel", "(Ljava/lang/Integer;)V", "labelValue", "getLabelValue", "setLabelValue", "initialValue", "getInitialValue", "setInitialValue", "", "required", "Z", "getRequired", "()Z", "setRequired", "(Z)V", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Companion", "a", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ShakeTextInput extends ShakeFormComponent {
    public static final String TYPE = "text_input";
    private String initialValue;
    private String key;
    private Integer label;
    private String labelValue;
    private boolean required;

    public /* synthetic */ ShakeTextInput(String str, int i10, String str2, boolean z5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? false : z5);
    }

    public final String getInitialValue() {
        return this.initialValue;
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

    public final boolean getRequired() {
        return this.required;
    }

    public final void setInitialValue(String str) {
        Intrinsics.d(str, "<set-?>");
        this.initialValue = str;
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

    public final void setRequired(boolean z5) {
        this.required = z5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShakeTextInput(String key, int i10, String initialValue, boolean z5) {
        super(TYPE, 0, 2, null);
        Intrinsics.d(key, "key");
        Intrinsics.d(initialValue, "initialValue");
        this.initialValue = "";
        this.key = key;
        this.label = Integer.valueOf(i10);
        this.initialValue = initialValue;
        this.required = z5;
    }

    public /* synthetic */ ShakeTextInput(String str, String str2, String str3, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? false : z5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShakeTextInput(String key, String str, String initialValue, boolean z5) {
        super(TYPE, 0, 2, null);
        Intrinsics.d(key, "key");
        Intrinsics.d(initialValue, "initialValue");
        this.key = key;
        this.labelValue = str;
        this.initialValue = initialValue;
        this.required = z5;
    }
}

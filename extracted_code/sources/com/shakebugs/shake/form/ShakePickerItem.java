package com.shakebugs.shake.form;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B1\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bB1\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018¨\u0006 "}, d2 = {"Lcom/shakebugs/shake/form/ShakePickerItem;", "", "key", "", "text", "", "icon", "tag", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/Integer;", "setIcon", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "iconValue", "getIconValue", "()Landroid/graphics/drawable/Drawable;", "setIconValue", "(Landroid/graphics/drawable/Drawable;)V", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getTag", "setTag", "getText", "setText", "textValue", "getTextValue", "setTextValue", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ShakePickerItem {
    private Integer icon;
    private Drawable iconValue;
    private String key;
    private String tag;
    private Integer text;
    private String textValue;

    public /* synthetic */ ShakePickerItem(String str, int i10, Integer num, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : str2);
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final Drawable getIconValue() {
        return this.iconValue;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Integer getText() {
        return this.text;
    }

    public final String getTextValue() {
        return this.textValue;
    }

    public final void setIcon(Integer num) {
        this.icon = num;
    }

    public final void setIconValue(Drawable drawable) {
        this.iconValue = drawable;
    }

    public final void setKey(String str) {
        Intrinsics.d(str, "<set-?>");
        this.key = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setText(Integer num) {
        this.text = num;
    }

    public final void setTextValue(String str) {
        this.textValue = str;
    }

    public ShakePickerItem(String key, int i10, Integer num, String str) {
        Intrinsics.d(key, "key");
        this.key = key;
        this.text = Integer.valueOf(i10);
        this.icon = num;
        this.tag = str;
    }

    public /* synthetic */ ShakePickerItem(String str, String str2, Drawable drawable, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : drawable, (i10 & 8) != 0 ? null : str3);
    }

    public ShakePickerItem(String key, String str, Drawable drawable, String str2) {
        Intrinsics.d(key, "key");
        this.key = key;
        this.textValue = str;
        this.iconValue = drawable;
        this.tag = str2;
    }
}

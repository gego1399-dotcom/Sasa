package com.shakebugs.shake.actions;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0017\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B;\b\u0016\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nB5\b\u0016\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\u0010R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#¨\u0006("}, d2 = {"Lcom/shakebugs/shake/actions/ShakeHomeAction;", "", "()V", "title", "", "subtitle", "icon", "handler", "Lkotlin/Function0;", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "titleValue", "", "subtitleValue", "iconValue", "Landroid/graphics/drawable/Drawable;", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function0;)V", "getHandler", "()Lkotlin/jvm/functions/Function0;", "setHandler", "(Lkotlin/jvm/functions/Function0;)V", "getIcon", "()Ljava/lang/Integer;", "setIcon", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getIconValue", "()Landroid/graphics/drawable/Drawable;", "setIconValue", "(Landroid/graphics/drawable/Drawable;)V", "getSubtitle", "setSubtitle", "getSubtitleValue", "()Ljava/lang/String;", "setSubtitleValue", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getTitleValue", "setTitleValue", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public class ShakeHomeAction {
    private Function0<Unit> handler;
    private Integer icon;
    private Drawable iconValue;
    private Integer subtitle;
    private String subtitleValue;
    private Integer title;
    private String titleValue;

    public ShakeHomeAction() {
    }

    public final Function0<Unit> getHandler() {
        return this.handler;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final Drawable getIconValue() {
        return this.iconValue;
    }

    public final Integer getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleValue() {
        return this.subtitleValue;
    }

    public final Integer getTitle() {
        return this.title;
    }

    public final String getTitleValue() {
        return this.titleValue;
    }

    public final void setHandler(Function0<Unit> function0) {
        this.handler = function0;
    }

    public final void setIcon(Integer num) {
        this.icon = num;
    }

    public final void setIconValue(Drawable drawable) {
        this.iconValue = drawable;
    }

    public final void setSubtitle(Integer num) {
        this.subtitle = num;
    }

    public final void setSubtitleValue(String str) {
        this.subtitleValue = str;
    }

    public final void setTitle(Integer num) {
        this.title = num;
    }

    public final void setTitleValue(String str) {
        this.titleValue = str;
    }

    public /* synthetic */ ShakeHomeAction(Integer num, Integer num2, Integer num3, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (Function0<Unit>) function0);
    }

    public ShakeHomeAction(Integer num, Integer num2, Integer num3, Function0<Unit> function0) {
        this.title = num;
        this.subtitle = num2;
        this.icon = num3;
        this.handler = function0;
    }

    public ShakeHomeAction(String str, String str2, Drawable drawable, Function0<Unit> function0) {
        this.titleValue = str;
        this.subtitleValue = str2;
        this.iconValue = drawable;
        this.handler = function0;
    }
}

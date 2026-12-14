package com.checkout.address.model;

import A.B;
import W9.q;
import Z9.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013¨\u0006*"}, d2 = {"Lcom/checkout/address/model/AddressEditScreenStyle;", "", "LW9/q;", "topAppBarViewStyle", "", "containerColor", "LZ9/a;", "buttonStyle", "", "statePickerFieldDefaultText", "<init>", "(LW9/q;JLZ9/a;Ljava/lang/String;)V", "component1", "()LW9/q;", "component2", "()J", "component3", "()LZ9/a;", "component4", "()Ljava/lang/String;", "copy", "(LW9/q;JLZ9/a;Ljava/lang/String;)Lcom/checkout/address/model/AddressEditScreenStyle;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LW9/q;", "getTopAppBarViewStyle", "b", "J", "getContainerColor", "c", "LZ9/a;", "getButtonStyle", "d", "Ljava/lang/String;", "getStatePickerFieldDefaultText", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AddressEditScreenStyle {
    public static final int $stable = a.f19170j | q.f17850f;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q topAppBarViewStyle;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long containerColor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a buttonStyle;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String statePickerFieldDefaultText;

    public AddressEditScreenStyle() {
        this(null, 0L, null, null, 15, null);
    }

    public static /* synthetic */ AddressEditScreenStyle copy$default(AddressEditScreenStyle addressEditScreenStyle, q qVar, long j10, a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            qVar = addressEditScreenStyle.topAppBarViewStyle;
        }
        if ((i10 & 2) != 0) {
            j10 = addressEditScreenStyle.containerColor;
        }
        if ((i10 & 4) != 0) {
            aVar = addressEditScreenStyle.buttonStyle;
        }
        if ((i10 & 8) != 0) {
            str = addressEditScreenStyle.statePickerFieldDefaultText;
        }
        return addressEditScreenStyle.copy(qVar, j10, aVar, str);
    }

    /* renamed from: component1, reason: from getter */
    public final q getTopAppBarViewStyle() {
        return this.topAppBarViewStyle;
    }

    /* renamed from: component2, reason: from getter */
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* renamed from: component3, reason: from getter */
    public final a getButtonStyle() {
        return this.buttonStyle;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStatePickerFieldDefaultText() {
        return this.statePickerFieldDefaultText;
    }

    public final AddressEditScreenStyle copy(q topAppBarViewStyle, long containerColor, a buttonStyle, String statePickerFieldDefaultText) {
        Intrinsics.d(topAppBarViewStyle, "topAppBarViewStyle");
        Intrinsics.d(buttonStyle, "buttonStyle");
        Intrinsics.d(statePickerFieldDefaultText, "statePickerFieldDefaultText");
        return new AddressEditScreenStyle(topAppBarViewStyle, containerColor, buttonStyle, statePickerFieldDefaultText);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressEditScreenStyle)) {
            return false;
        }
        AddressEditScreenStyle addressEditScreenStyle = (AddressEditScreenStyle) other;
        return Intrinsics.areEqual(this.topAppBarViewStyle, addressEditScreenStyle.topAppBarViewStyle) && this.containerColor == addressEditScreenStyle.containerColor && Intrinsics.areEqual(this.buttonStyle, addressEditScreenStyle.buttonStyle) && Intrinsics.areEqual(this.statePickerFieldDefaultText, addressEditScreenStyle.statePickerFieldDefaultText);
    }

    public final a getButtonStyle() {
        return this.buttonStyle;
    }

    public final long getContainerColor() {
        return this.containerColor;
    }

    public final String getStatePickerFieldDefaultText() {
        return this.statePickerFieldDefaultText;
    }

    public final q getTopAppBarViewStyle() {
        return this.topAppBarViewStyle;
    }

    public final int hashCode() {
        return this.statePickerFieldDefaultText.hashCode() + ((this.buttonStyle.hashCode() + B.f(this.topAppBarViewStyle.hashCode() * 31, 31, this.containerColor)) * 31);
    }

    public final String toString() {
        return "AddressEditScreenStyle(topAppBarViewStyle=" + this.topAppBarViewStyle + ", containerColor=" + this.containerColor + ", buttonStyle=" + this.buttonStyle + ", statePickerFieldDefaultText=" + this.statePickerFieldDefaultText + ")";
    }

    public AddressEditScreenStyle(q topAppBarViewStyle, long j10, a buttonStyle, String statePickerFieldDefaultText) {
        Intrinsics.d(topAppBarViewStyle, "topAppBarViewStyle");
        Intrinsics.d(buttonStyle, "buttonStyle");
        Intrinsics.d(statePickerFieldDefaultText, "statePickerFieldDefaultText");
        this.topAppBarViewStyle = topAppBarViewStyle;
        this.containerColor = j10;
        this.buttonStyle = buttonStyle;
        this.statePickerFieldDefaultText = statePickerFieldDefaultText;
    }

    public /* synthetic */ AddressEditScreenStyle(q qVar, long j10, a aVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new q() : qVar, (i10 & 2) != 0 ? 4294967295L : j10, (i10 & 4) != 0 ? new a(0L, 0L, 0L, 0L, 0L, null, null, 511) : aVar, (i10 & 8) != 0 ? "" : str);
    }
}

package com.checkout.components.interfaces.uicustomisation.font;

import Dj.a;
import P4.y;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/checkout/components/interfaces/uicustomisation/font/FontStyle;", "Landroid/os/Parcelable;", "", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Normal", "Italic", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FontStyle implements Parcelable {
    public static final Parcelable.Creator<FontStyle> CREATOR;
    public static final FontStyle Italic;
    public static final FontStyle Normal;

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ FontStyle[] f26312a;

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ a f26313b;

    static {
        FontStyle fontStyle = new FontStyle("Normal", 0);
        Normal = fontStyle;
        FontStyle fontStyle2 = new FontStyle("Italic", 1);
        Italic = fontStyle2;
        FontStyle[] fontStyleArr = {fontStyle, fontStyle2};
        f26312a = fontStyleArr;
        f26313b = y.P(fontStyleArr);
        CREATOR = new Parcelable.Creator<FontStyle>() { // from class: com.checkout.components.interfaces.uicustomisation.font.FontStyle.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FontStyle createFromParcel(Parcel parcel) {
                Intrinsics.d(parcel, "parcel");
                String readString = parcel.readString();
                Parcelable.Creator<FontStyle> creator = FontStyle.CREATOR;
                return (FontStyle) Enum.valueOf(FontStyle.class, readString);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FontStyle[] newArray(int i10) {
                return new FontStyle[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final FontStyle[] newArray(int i10) {
                return new FontStyle[i10];
            }
        };
    }

    private FontStyle(String str, int i10) {
    }

    public static a getEntries() {
        return f26313b;
    }

    public static FontStyle valueOf(String str) {
        return (FontStyle) Enum.valueOf(FontStyle.class, str);
    }

    public static FontStyle[] values() {
        return (FontStyle[]) f26312a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.d(dest, "dest");
        dest.writeString(name());
    }
}

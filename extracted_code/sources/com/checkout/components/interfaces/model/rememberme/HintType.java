package com.checkout.components.interfaces.model.rememberme;

import Dj.a;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import P4.y;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@InterfaceC0532s(generateAdapter = false)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/checkout/components/interfaces/model/rememberme/HintType;", "", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "EMAIL", "PHONE", "WHATSAPP", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HintType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ HintType[] $VALUES;

    @InterfaceC0529o(name = "email")
    public static final HintType EMAIL;

    @InterfaceC0529o(name = "phone")
    public static final HintType PHONE;

    @InterfaceC0529o(name = "whatsapp")
    public static final HintType WHATSAPP;
    private final String value;

    static {
        HintType hintType = new HintType("EMAIL", 0, "email");
        EMAIL = hintType;
        HintType hintType2 = new HintType("PHONE", 1, "phone");
        PHONE = hintType2;
        HintType hintType3 = new HintType("WHATSAPP", 2, "whatsapp");
        WHATSAPP = hintType3;
        HintType[] hintTypeArr = {hintType, hintType2, hintType3};
        $VALUES = hintTypeArr;
        $ENTRIES = y.P(hintTypeArr);
    }

    private HintType(String str, int i10, String str2) {
        this.value = str2;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static HintType valueOf(String str) {
        return (HintType) Enum.valueOf(HintType.class, str);
    }

    public static HintType[] values() {
        return (HintType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

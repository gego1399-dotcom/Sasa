package com.google.android.gms.location;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f30641a;

    /* renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f30642b;

    static {
        Locale locale = Locale.ROOT;
        f30641a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f30642b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }
}

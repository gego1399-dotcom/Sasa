package com.incognia.internal;

import com.incognia.CardInfo;
import kotlin.Lazy;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public abstract class KC {

    /* renamed from: W, reason: collision with root package name */
    public static final String f35782W;

    /* renamed from: b, reason: collision with root package name */
    public static final String f35783b;

    /* renamed from: f9, reason: collision with root package name */
    public static final String f35784f9;
    public static final String sVU;

    static {
        Lazy lazy = wGk.UDv;
        f35783b = (String) lazy.getValue();
        f35782W = (String) lazy.getValue();
        f35784f9 = (String) lazy.getValue();
        sVU = (String) wGk.YED.getValue();
    }

    public static boolean b(CardInfo cardInfo) {
        if (cardInfo == null) {
            return true;
        }
        String bin = cardInfo.getBin();
        if (bin.length() > 6 || !new Regex(f35783b).c(bin)) {
            return false;
        }
        String lastFourDigits = cardInfo.getLastFourDigits();
        if (lastFourDigits.length() != 4 || !new Regex(f35782W).c(lastFourDigits)) {
            return false;
        }
        String expiryYear = cardInfo.getExpiryYear();
        if (expiryYear != null && (expiryYear.length() != 4 || !new Regex(f35784f9).c(expiryYear))) {
            return false;
        }
        String expiryMonth = cardInfo.getExpiryMonth();
        if (expiryMonth != null) {
            return expiryMonth.length() == 2 && new Regex(sVU).c(expiryMonth);
        }
        return true;
    }
}

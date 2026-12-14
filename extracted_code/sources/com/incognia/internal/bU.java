package com.incognia.internal;

import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class bU {

    /* renamed from: b, reason: collision with root package name */
    public static final String f36970b = ICR.b(new byte[]{-127, 11, -61, -88, 74, 119, 21, -91, 19, 39, -105, 11, -74, -124, 38, 55, -123, 123, -72, -26, 47, -87, -17, -54, 115, -98, 11, 102, -124, -44, -10, -21});

    /* renamed from: W, reason: collision with root package name */
    public static final String f36969W = ICR.b(new byte[]{-8, 21, -73, 5, 74, 97, 125, -46, -46, -112, 22, -55, -119, -13, 52, -73, 44, -53, 22, -88, 124, 43, -90, -39, 126, 110, 4, -2, -44, 41, 122, 113});

    /* renamed from: f9, reason: collision with root package name */
    public static final String f36971f9 = ICR.b(new byte[]{-82, -97, -40, -74, 59, 64, -5, 58, 48, 89, -75, -124, -64, -64, 116, -6, 112, -44, 48, -42, -121, 14, -32, 76, -63, 95, 99, -1, 42, 26, -105, -3});
    public static final String sVU = ICR.b(new byte[]{91, -31, -82, 116, -52, 122, -113, 18, -11, 42, -85, 61, -91, -125, 103, -23, -27, 9, 123, 30, -118, 46, 23, -111, -118, -27, -94, -78, 51, -105, -1, -19});
    public static final String gmP = ICR.b(new byte[]{-12, 97, 22, -80, 65, 66, 110, 0, 10, 110, -90, -99, 82, -23, -80, 55, -116, -28, 13, -19, -23, -6, 24, -24, -99, -26, -46, -82, 112, 126, -46, -107});

    /* renamed from: J, reason: collision with root package name */
    public static final String f36966J = ICR.b(new byte[]{70, 126, 87, 60, -48, -53, -66, 55, -117, 119, -78, 80, -2, 68, -32, 12, 45, 45, 83, -3, 15, -126, -18, 18, -60, -20, -114, 83, -122, 92, 67, 68});
    public static final String PqK = ICR.b(new byte[]{100, -112, -68, 115, -56, 108, -38, -34, -77, 32, -41, 76, -57, -112, -98, -73, 0, 95, 105, -11, -24, -31, -58, 35, -71, 8, 57, 53, 50, -50, -71, 69});

    /* renamed from: V, reason: collision with root package name */
    public static final String f36968V = ICR.b(new byte[]{55, 82, -105, -8, 88, -11, -94, 4, -69, -24, 96, -74, -18, 117, 34, -31, 49, 115, 35, 12, -17, 0, -6, -74, 51, -17, 37, 66, 17, -90, 3, -111});
    public static final String olU = ICR.b(new byte[]{88, -122, -51, 30, -21, 74, -57, 121, 4, 38, -105, 65, 61, 89, 26, Byte.MAX_VALUE, 50, -72, 24, 16, -24, -126, -78, 125, -52, 40, 16, -18, -22, -85, 60, -126});

    /* renamed from: R, reason: collision with root package name */
    public static final String f36967R = ICR.b(new byte[]{109, -37, -70, 10, 6, 30, 71, -90, 55, 15, -28, 82, 38, -96, -119, 68, 82, 123, -24, -77, -81, 59, -98, -48, -72, -113, 113, 84, 12, 75, 123, 66});
    public static final String DOu = ICR.b(new byte[]{-124, -124, -76, 99, 63, 72, 45, 22, -90, -82, -33, -48, -35, -67, -71, 30, -5, 9, 23, 39, -94, 77, 6, -73, -71, 25, 91, 8, -69, 66, 72, -3});
    public static final String IB = ICR.b(new byte[]{-68, -82, 39, -60, 117, -65, -80, -118, 107, -38, -2, 106, -95, 123, 80, 13, 31, -113, 37, -114, 44, 40, 41, 1, 68, -23, -16, -15, 45, -29, 68, 14});
    public static final String Qs = ICR.b(new byte[]{60, 123, 112, 75, -82, -48, -46, -126, -31, -37, -40, -117, 36, -123, -68, 25, -57, 68, 2, -30, -71, -97, -78, -21, 98, -8, -92, 36, 60, -42, 29, -72});

    public static JSONObject b(NnB nnB) {
        JSONObject jSONObject = new JSONObject();
        Double d7 = nnB.f36049b;
        if (d7 != null) {
            jSONObject.put(f36970b, d7.doubleValue());
        }
        Double d8 = nnB.f36048W;
        if (d8 != null) {
            jSONObject.put(f36969W, d8.doubleValue());
        }
        String str = nnB.f36050f9;
        if (str != null) {
            jSONObject.put(f36971f9, str);
        }
        String str2 = nnB.sVU;
        if (str2 != null) {
            jSONObject.put(sVU, str2);
        }
        String str3 = nnB.gmP;
        if (str3 != null) {
            jSONObject.put(gmP, str3);
        }
        String str4 = nnB.f36045J;
        if (str4 != null) {
            jSONObject.put(f36966J, str4);
        }
        String str5 = nnB.PqK;
        if (str5 != null) {
            jSONObject.put(PqK, str5);
        }
        String str6 = nnB.f36047V;
        if (str6 != null) {
            jSONObject.put(f36968V, str6);
        }
        String str7 = nnB.olU;
        if (str7 != null) {
            jSONObject.put(olU, str7);
        }
        String str8 = nnB.f36046R;
        if (str8 != null) {
            jSONObject.put(f36967R, str8);
        }
        String str9 = nnB.DOu;
        if (str9 != null) {
            jSONObject.put(DOu, str9);
        }
        String str10 = nnB.IB;
        if (str10 != null) {
            jSONObject.put(IB, str10);
        }
        Locale locale = nnB.Qs;
        if (locale != null) {
            String str11 = Qs;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(locale.getLanguage());
            String country = locale.getCountry();
            sb2.append((country == null || country.length() == 0) ? "" : "-");
            sb2.append(locale.getCountry());
            jSONObject.put(str11, sb2.toString());
        }
        return jSONObject;
    }
}

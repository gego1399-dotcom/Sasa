package com.incognia.internal;

import android.os.Build;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.wallet.BuildConfig;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class CnH {

    /* renamed from: b, reason: collision with root package name */
    public static final CnH f35271b = new CnH();

    /* renamed from: W, reason: collision with root package name */
    public static final String f35269W = Build.BOARD;

    /* renamed from: f9, reason: collision with root package name */
    public static final String f35272f9 = Build.BOOTLOADER;
    public static final String sVU = Build.BRAND;
    public static final String gmP = Build.DEVICE;

    /* renamed from: J, reason: collision with root package name */
    public static final String f35264J = Build.FINGERPRINT;
    public static final String PqK = Build.HARDWARE;

    /* renamed from: V, reason: collision with root package name */
    public static final String f35268V = Build.HOST;
    public static final String olU = Build.ID;

    /* renamed from: R, reason: collision with root package name */
    public static final String f35267R = Build.MANUFACTURER;
    public static final String DOu = Build.MODEL;
    public static final int IB = Build.VERSION.SDK_INT;
    public static final String Qs = Build.VERSION.INCREMENTAL;

    /* renamed from: E, reason: collision with root package name */
    public static final String f35263E = BuildConfig.PLATFORM_TYPE;

    /* renamed from: n9, reason: collision with root package name */
    public static final String f35273n9 = Build.PRODUCT;

    /* renamed from: Y, reason: collision with root package name */
    public static final String f35270Y = Build.getRadioVersion();

    /* renamed from: P, reason: collision with root package name */
    public static final String f35266P = Build.TAGS;

    /* renamed from: L, reason: collision with root package name */
    public static final long f35265L = Build.TIME;
    public static final String FL = Build.USER;
    public static final String ar = Build.DISPLAY;

    public final List J() {
        if (b(this, 21, 0, 2)) {
            return ArraysKt.o(Build.SUPPORTED_64_BIT_ABIS);
        }
        return null;
    }

    public final List PqK() {
        return b(this, 21, 0, 2) ? ArraysKt.o(Build.SUPPORTED_ABIS) : CollectionsKt.listOf(Build.CPU_ABI, Build.CPU_ABI2);
    }

    public final String W() {
        if (b(this, 0, 25, 1)) {
            return Build.SERIAL;
        }
        return null;
    }

    public final Integer b() {
        if (b(this, 31, 0, 2)) {
            return Integer.valueOf(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
        }
        return null;
    }

    public final String f9() {
        String str;
        if (!b(this, 31, 0, 2)) {
            return null;
        }
        str = Build.SOC_MANUFACTURER;
        return str;
    }

    public final List gmP() {
        if (b(this, 21, 0, 2)) {
            return ArraysKt.o(Build.SUPPORTED_32_BIT_ABIS);
        }
        return null;
    }

    public final String sVU() {
        String str;
        if (!b(this, 31, 0, 2)) {
            return null;
        }
        str = Build.SOC_MODEL;
        return str;
    }

    public static boolean b(CnH cnH, int i10, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = LinearLayoutManager.INVALID_OFFSET;
        }
        if ((i12 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        cnH.getClass();
        int i13 = IB;
        return i10 <= i13 && i13 <= i11;
    }
}

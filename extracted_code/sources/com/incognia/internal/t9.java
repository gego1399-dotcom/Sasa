package com.incognia.internal;

import j0.f;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class t9 {

    /* renamed from: W, reason: collision with root package name */
    public int f38154W;

    /* renamed from: b, reason: collision with root package name */
    public int f38155b;

    /* renamed from: f9, reason: collision with root package name */
    public final byte[] f38156f9 = new byte[64];
    public final int[] sVU = new int[8];
    public final int[] gmP = new int[16];

    /* renamed from: J, reason: collision with root package name */
    public final int[] f38153J = new int[64];

    public t9() {
        W();
    }

    public static int b(int i10, int i11) {
        return (i10 << (32 - i11)) | (i10 >>> i11);
    }

    public static int f9(int i10) {
        return (i10 >>> 3) ^ (b(i10, 7) ^ b(i10, 18));
    }

    public static int sVU(int i10) {
        return (i10 >>> 10) ^ (b(i10, 17) ^ b(i10, 19));
    }

    public final void W() {
        Arrays.fill(this.f38156f9, (byte) 0);
        this.f38155b = 0;
        this.f38154W = 0;
        int[] iArr = this.sVU;
        iArr[0] = 1779033703;
        iArr[1] = -1150833019;
        iArr[2] = 1013904242;
        iArr[3] = -1521486534;
        iArr[4] = 1359893119;
        iArr[5] = -1694144372;
        iArr[6] = 528734635;
        iArr[7] = 1541459225;
    }

    public final void b(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("Input data buffer is null");
        }
        b(bArr.length, bArr);
    }

    public final void f9() {
        iLM.b(this.gmP, this.f38156f9);
        int[] iArr = this.sVU;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int W5 = W(i14) + ((i14 & (i15 ^ i16)) ^ i16) + 1116352408 + this.gmP[0] + iArr[7];
        int i17 = i13 + W5;
        int b7 = b(i10) + ((i10 & i11) | (i12 & (i10 | i11))) + W5;
        int W10 = W(i17) + ((i17 & (i14 ^ i15)) ^ i15) + 1899447441 + this.gmP[1] + i16;
        int i18 = i12 + W10;
        int b8 = b(b7) + ((b7 & i10) | (i11 & (b7 | i10))) + W10;
        int W11 = ((W(i18) + (((i17 ^ i14) & i18) ^ i14)) - 1245643825) + this.gmP[2] + i15;
        int i19 = i11 + W11;
        int b10 = b(b8) + ((b8 & b7) | (i10 & (b8 | b7))) + W11;
        int W12 = ((W(i19) + (((i18 ^ i17) & i19) ^ i17)) - 373957723) + this.gmP[3] + i14;
        int i20 = i10 + W12;
        int b11 = b(b10) + ((b10 & b8) | (b7 & (b10 | b8))) + W12;
        int W13 = W(i20) + (((i19 ^ i18) & i20) ^ i18) + 961987163 + this.gmP[4] + i17;
        int i21 = b7 + W13;
        int b12 = b(b11) + ((b11 & b10) | (b8 & (b11 | b10))) + W13;
        int W14 = W(i21) + (((i20 ^ i19) & i21) ^ i19) + 1508970993 + this.gmP[5] + i18;
        int i22 = b8 + W14;
        int b13 = b(b12) + ((b12 & b11) | (b10 & (b12 | b11))) + W14;
        int W15 = ((W(i22) + (((i21 ^ i20) & i22) ^ i20)) - 1841331548) + this.gmP[6] + i19;
        int i23 = b10 + W15;
        int b14 = b(b13) + ((b13 & b12) | (b11 & (b13 | b12))) + W15;
        int W16 = ((W(i23) + (((i22 ^ i21) & i23) ^ i21)) - 1424204075) + this.gmP[7] + i20;
        int i24 = b11 + W16;
        int b15 = b(b14) + ((b14 & b13) | (b12 & (b14 | b13))) + W16;
        int W17 = ((W(i24) + (((i23 ^ i22) & i24) ^ i22)) - 670586216) + this.gmP[8] + i21;
        int i25 = b12 + W17;
        int b16 = b(b15) + ((b15 & b14) | (b13 & (b15 | b14))) + W17;
        int W18 = W(i25) + (((i24 ^ i23) & i25) ^ i23) + 310598401 + this.gmP[9] + i22;
        int i26 = b13 + W18;
        int b17 = b(b16) + ((b16 & b15) | (b14 & (b16 | b15))) + W18;
        int W19 = W(i26) + (((i25 ^ i24) & i26) ^ i24) + 607225278 + this.gmP[10] + i23;
        int i27 = b14 + W19;
        int b18 = b(b17) + ((b17 & b16) | (b15 & (b17 | b16))) + W19;
        int W20 = W(i27) + (((i26 ^ i25) & i27) ^ i25) + 1426881987 + this.gmP[11] + i24;
        int i28 = b15 + W20;
        int b19 = b(b18) + ((b18 & b17) | (b16 & (b18 | b17))) + W20;
        int W21 = W(i28) + (((i27 ^ i26) & i28) ^ i26) + 1925078388 + this.gmP[12] + i25;
        int i29 = b16 + W21;
        int b20 = b(b19) + ((b19 & b18) | (b17 & (b19 | b18))) + W21;
        int W22 = ((W(i29) + (((i28 ^ i27) & i29) ^ i27)) - 2132889090) + this.gmP[13] + i26;
        int i30 = b17 + W22;
        int b21 = b(b20) + ((b20 & b19) | (b18 & (b20 | b19))) + W22;
        int W23 = ((W(i30) + (((i29 ^ i28) & i30) ^ i28)) - 1680079193) + this.gmP[14] + i27;
        int i31 = b18 + W23;
        int b22 = b(b21) + ((b21 & b20) | (b19 & (b21 | b20))) + W23;
        int W24 = ((W(i31) + (((i30 ^ i29) & i31) ^ i29)) - 1046744716) + this.gmP[15] + i28;
        int i32 = b19 + W24;
        int b23 = b(b22) + ((b22 & b21) | (b20 & (b22 | b21))) + W24;
        int[] iArr2 = this.f38153J;
        int[] iArr3 = this.gmP;
        int f92 = f9(iArr3[1]) + iArr3[0];
        int[] iArr4 = this.gmP;
        iArr2[0] = sVU(iArr4[14]) + f92 + iArr4[9];
        int W25 = ((W(i32) + (((i31 ^ i30) & i32) ^ i30)) - 459576895) + this.f38153J[0] + i29;
        int i33 = b20 + W25;
        int b24 = b(b23) + ((b23 & b22) | ((b23 | b22) & b21)) + W25;
        int[] iArr5 = this.f38153J;
        int[] iArr6 = this.gmP;
        int f93 = f9(iArr6[2]) + iArr6[1];
        int[] iArr7 = this.gmP;
        iArr5[1] = sVU(iArr7[15]) + f93 + iArr7[10];
        int W26 = ((W(i33) + (((i32 ^ i31) & i33) ^ i31)) - 272742522) + this.f38153J[1] + i30;
        int i34 = b21 + W26;
        int b25 = b(b24) + ((b24 & b23) | ((b24 | b23) & b22)) + W26;
        int[] iArr8 = this.f38153J;
        int[] iArr9 = this.gmP;
        iArr8[2] = sVU(this.f38153J[0]) + f9(iArr9[3]) + iArr9[2] + this.gmP[11];
        int W27 = W(i34) + (((i33 ^ i32) & i34) ^ i32) + 264347078 + this.f38153J[2] + i31;
        int i35 = b22 + W27;
        int b26 = b(b25) + ((b25 & b24) | ((b25 | b24) & b23)) + W27;
        int[] iArr10 = this.f38153J;
        int[] iArr11 = this.gmP;
        iArr10[3] = sVU(this.f38153J[1]) + f9(iArr11[4]) + iArr11[3] + this.gmP[12];
        int W28 = W(i35) + (((i34 ^ i33) & i35) ^ i33) + 604807628 + this.f38153J[3] + i32;
        int i36 = b23 + W28;
        int b27 = b(b26) + ((b26 & b25) | ((b26 | b25) & b24)) + W28;
        int[] iArr12 = this.f38153J;
        int[] iArr13 = this.gmP;
        iArr12[4] = sVU(this.f38153J[2]) + f9(iArr13[5]) + iArr13[4] + this.gmP[13];
        int W29 = W(i36) + (((i35 ^ i34) & i36) ^ i34) + 770255983 + this.f38153J[4] + i33;
        int i37 = b24 + W29;
        int b28 = b(b27) + ((b27 & b26) | ((b27 | b26) & b25)) + W29;
        int[] iArr14 = this.f38153J;
        int[] iArr15 = this.gmP;
        iArr14[5] = sVU(this.f38153J[3]) + f9(iArr15[6]) + iArr15[5] + this.gmP[14];
        int W30 = W(i37) + (((i36 ^ i35) & i37) ^ i35) + 1249150122 + this.f38153J[5] + i34;
        int i38 = b25 + W30;
        int b29 = b(b28) + ((b28 & b27) | ((b28 | b27) & b26)) + W30;
        int[] iArr16 = this.f38153J;
        int[] iArr17 = this.gmP;
        iArr16[6] = sVU(this.f38153J[4]) + f9(iArr17[7]) + iArr17[6] + this.gmP[15];
        int W31 = W(i38) + (((i37 ^ i36) & i38) ^ i36) + 1555081692 + this.f38153J[6] + i35;
        int i39 = b26 + W31;
        int b30 = b(b29) + ((b29 & b28) | ((b29 | b28) & b27)) + W31;
        int[] iArr18 = this.f38153J;
        int[] iArr19 = this.gmP;
        int f94 = f9(iArr19[8]) + iArr19[7];
        int[] iArr20 = this.f38153J;
        iArr18[7] = sVU(iArr20[5]) + f94 + iArr20[0];
        int W32 = W(i39) + (((i38 ^ i37) & i39) ^ i37) + 1996064986 + this.f38153J[7] + i36;
        int i40 = b27 + W32;
        int b31 = b(b30) + ((b30 & b29) | ((b30 | b29) & b28)) + W32;
        int[] iArr21 = this.f38153J;
        int[] iArr22 = this.gmP;
        int f95 = f9(iArr22[9]) + iArr22[8];
        int[] iArr23 = this.f38153J;
        iArr21[8] = sVU(iArr23[6]) + f95 + iArr23[1];
        int W33 = ((W(i40) + (((i39 ^ i38) & i40) ^ i38)) - 1740746414) + this.f38153J[8] + i37;
        int i41 = b28 + W33;
        int b32 = b(b31) + ((b31 & b30) | ((b31 | b30) & b29)) + W33;
        int[] iArr24 = this.f38153J;
        int[] iArr25 = this.gmP;
        int f96 = f9(iArr25[10]) + iArr25[9];
        int[] iArr26 = this.f38153J;
        iArr24[9] = sVU(iArr26[7]) + f96 + iArr26[2];
        int W34 = ((W(i41) + (((i40 ^ i39) & i41) ^ i39)) - 1473132947) + this.f38153J[9] + i38;
        int i42 = b29 + W34;
        int b33 = b(b32) + ((b32 & b31) | ((b32 | b31) & b30)) + W34;
        int[] iArr27 = this.f38153J;
        int[] iArr28 = this.gmP;
        int f97 = f9(iArr28[11]) + iArr28[10];
        int[] iArr29 = this.f38153J;
        iArr27[10] = sVU(iArr29[8]) + f97 + iArr29[3];
        int W35 = ((W(i42) + (((i41 ^ i40) & i42) ^ i40)) - 1341970488) + this.f38153J[10] + i39;
        int i43 = b30 + W35;
        int b34 = b(b33) + ((b33 & b32) | ((b33 | b32) & b31)) + W35;
        int[] iArr30 = this.f38153J;
        int[] iArr31 = this.gmP;
        int f98 = f9(iArr31[12]) + iArr31[11];
        int[] iArr32 = this.f38153J;
        iArr30[11] = sVU(iArr32[9]) + f98 + iArr32[4];
        int W36 = ((W(i43) + (((i42 ^ i41) & i43) ^ i41)) - 1084653625) + this.f38153J[11] + i40;
        int i44 = b31 + W36;
        int b35 = b(b34) + ((b34 & b33) | ((b34 | b33) & b32)) + W36;
        int[] iArr33 = this.f38153J;
        int[] iArr34 = this.gmP;
        int f99 = f9(iArr34[13]) + iArr34[12];
        int[] iArr35 = this.f38153J;
        iArr33[12] = sVU(iArr35[10]) + f99 + iArr35[5];
        int W37 = ((W(i44) + (((i43 ^ i42) & i44) ^ i42)) - 958395405) + this.f38153J[12] + i41;
        int i45 = b32 + W37;
        int b36 = b(b35) + ((b35 & b34) | ((b35 | b34) & b33)) + W37;
        int[] iArr36 = this.f38153J;
        int[] iArr37 = this.gmP;
        int f910 = f9(iArr37[14]) + iArr37[13];
        int[] iArr38 = this.f38153J;
        iArr36[13] = sVU(iArr38[11]) + f910 + iArr38[6];
        int W38 = ((W(i45) + (((i44 ^ i43) & i45) ^ i43)) - 710438585) + this.f38153J[13] + i42;
        int i46 = b33 + W38;
        int b37 = b(b36) + ((b36 & b35) | ((b36 | b35) & b34)) + W38;
        int[] iArr39 = this.f38153J;
        int[] iArr40 = this.gmP;
        int f911 = f9(iArr40[15]) + iArr40[14];
        int[] iArr41 = this.f38153J;
        iArr39[14] = sVU(iArr41[12]) + f911 + iArr41[7];
        int W39 = W(i46) + (((i45 ^ i44) & i46) ^ i44) + 113926993 + this.f38153J[14] + i43;
        int i47 = b34 + W39;
        int b38 = b(b37) + ((b37 & b36) | ((b37 | b36) & b35)) + W39;
        int[] iArr42 = this.f38153J;
        int f912 = f9(iArr42[0]) + this.gmP[15];
        int[] iArr43 = this.f38153J;
        iArr42[15] = sVU(iArr43[13]) + f912 + iArr43[8];
        int W40 = W(i47) + (((i46 ^ i45) & i47) ^ i45) + 338241895 + this.f38153J[15] + i44;
        int i48 = b35 + W40;
        int b39 = b(b38) + ((b38 & b37) | ((b38 | b37) & b36)) + W40;
        int[] iArr44 = this.f38153J;
        int f913 = f9(iArr44[1]) + iArr44[0];
        int[] iArr45 = this.f38153J;
        iArr44[0] = sVU(iArr45[14]) + f913 + iArr45[9];
        int W41 = W(i48) + (((i47 ^ i46) & i48) ^ i46) + 666307205 + this.f38153J[0] + i45;
        int i49 = b36 + W41;
        int b40 = b(b39) + ((b39 & b38) | ((b39 | b38) & b37)) + W41;
        int[] iArr46 = this.f38153J;
        int f914 = f9(iArr46[2]) + iArr46[1];
        int[] iArr47 = this.f38153J;
        iArr46[1] = sVU(iArr47[15]) + f914 + iArr47[10];
        int W42 = W(i49) + (((i48 ^ i47) & i49) ^ i47) + 773529912 + this.f38153J[1] + i46;
        int i50 = b37 + W42;
        int b41 = b(b40) + ((b40 & b39) | ((b40 | b39) & b38)) + W42;
        int[] iArr48 = this.f38153J;
        int f915 = f9(iArr48[3]) + iArr48[2];
        int[] iArr49 = this.f38153J;
        iArr48[2] = sVU(iArr49[0]) + f915 + iArr49[11];
        int W43 = W(i50) + (((i49 ^ i48) & i50) ^ i48) + 1294757372 + this.f38153J[2] + i47;
        int i51 = b38 + W43;
        int b42 = b(b41) + ((b41 & b40) | ((b41 | b40) & b39)) + W43;
        int[] iArr50 = this.f38153J;
        int f916 = f9(iArr50[4]) + iArr50[3];
        int[] iArr51 = this.f38153J;
        iArr50[3] = sVU(iArr51[1]) + f916 + iArr51[12];
        int W44 = W(i51) + (((i50 ^ i49) & i51) ^ i49) + 1396182291 + this.f38153J[3] + i48;
        int i52 = b39 + W44;
        int b43 = b(b42) + ((b42 & b41) | ((b42 | b41) & b40)) + W44;
        int[] iArr52 = this.f38153J;
        int f917 = f9(iArr52[5]) + iArr52[4];
        int[] iArr53 = this.f38153J;
        iArr52[4] = sVU(iArr53[2]) + f917 + iArr53[13];
        int W45 = W(i52) + (((i51 ^ i50) & i52) ^ i50) + 1695183700 + this.f38153J[4] + i49;
        int i53 = b40 + W45;
        int b44 = b(b43) + ((b43 & b42) | ((b43 | b42) & b41)) + W45;
        int[] iArr54 = this.f38153J;
        int f918 = f9(iArr54[6]) + iArr54[5];
        int[] iArr55 = this.f38153J;
        iArr54[5] = sVU(iArr55[3]) + f918 + iArr55[14];
        int W46 = W(i53) + (((i52 ^ i51) & i53) ^ i51) + 1986661051 + this.f38153J[5] + i50;
        int i54 = b41 + W46;
        int b45 = b(b44) + ((b44 & b43) | ((b44 | b43) & b42)) + W46;
        int[] iArr56 = this.f38153J;
        int f919 = f9(iArr56[7]) + iArr56[6];
        int[] iArr57 = this.f38153J;
        iArr56[6] = sVU(iArr57[4]) + f919 + iArr57[15];
        int W47 = ((W(i54) + (((i53 ^ i52) & i54) ^ i52)) - 2117940946) + this.f38153J[6] + i51;
        int i55 = b42 + W47;
        int b46 = b(b45) + ((b45 & b44) | ((b45 | b44) & b43)) + W47;
        int[] iArr58 = this.f38153J;
        int f920 = f9(iArr58[8]) + iArr58[7];
        int[] iArr59 = this.f38153J;
        iArr58[7] = sVU(iArr59[5]) + f920 + iArr59[0];
        int W48 = ((W(i55) + (((i54 ^ i53) & i55) ^ i53)) - 1838011259) + this.f38153J[7] + i52;
        int i56 = b43 + W48;
        int b47 = b(b46) + ((b46 & b45) | ((b46 | b45) & b44)) + W48;
        int[] iArr60 = this.f38153J;
        int f921 = f9(iArr60[9]) + iArr60[8];
        int[] iArr61 = this.f38153J;
        iArr60[8] = sVU(iArr61[6]) + f921 + iArr61[1];
        int W49 = ((W(i56) + (((i55 ^ i54) & i56) ^ i54)) - 1564481375) + this.f38153J[8] + i53;
        int i57 = b44 + W49;
        int b48 = b(b47) + ((b47 & b46) | ((b47 | b46) & b45)) + W49;
        int[] iArr62 = this.f38153J;
        int f922 = f9(iArr62[10]) + iArr62[9];
        int[] iArr63 = this.f38153J;
        iArr62[9] = sVU(iArr63[7]) + f922 + iArr63[2];
        int W50 = ((W(i57) + (((i56 ^ i55) & i57) ^ i55)) - 1474664885) + this.f38153J[9] + i54;
        int i58 = b45 + W50;
        int b49 = b(b48) + ((b48 & b47) | ((b48 | b47) & b46)) + W50;
        int[] iArr64 = this.f38153J;
        int f923 = f9(iArr64[11]) + iArr64[10];
        int[] iArr65 = this.f38153J;
        iArr64[10] = sVU(iArr65[8]) + f923 + iArr65[3];
        int W51 = ((W(i58) + (((i57 ^ i56) & i58) ^ i56)) - 1035236496) + this.f38153J[10] + i55;
        int i59 = b46 + W51;
        int b50 = b(b49) + ((b49 & b48) | ((b49 | b48) & b47)) + W51;
        int[] iArr66 = this.f38153J;
        int f924 = f9(iArr66[12]) + iArr66[11];
        int[] iArr67 = this.f38153J;
        iArr66[11] = sVU(iArr67[9]) + f924 + iArr67[4];
        int W52 = ((W(i59) + (((i58 ^ i57) & i59) ^ i57)) - 949202525) + this.f38153J[11] + i56;
        int i60 = b47 + W52;
        int b51 = b(b50) + ((b50 & b49) | ((b50 | b49) & b48)) + W52;
        int[] iArr68 = this.f38153J;
        int f925 = f9(iArr68[13]) + iArr68[12];
        int[] iArr69 = this.f38153J;
        iArr68[12] = sVU(iArr69[10]) + f925 + iArr69[5];
        int W53 = ((W(i60) + (((i59 ^ i58) & i60) ^ i58)) - 778901479) + this.f38153J[12] + i57;
        int i61 = b48 + W53;
        int b52 = b(b51) + ((b51 & b50) | ((b51 | b50) & b49)) + W53;
        int[] iArr70 = this.f38153J;
        int f926 = f9(iArr70[14]) + iArr70[13];
        int[] iArr71 = this.f38153J;
        iArr70[13] = sVU(iArr71[11]) + f926 + iArr71[6];
        int W54 = ((W(i61) + (((i60 ^ i59) & i61) ^ i59)) - 694614492) + this.f38153J[13] + i58;
        int i62 = b49 + W54;
        int b53 = b(b52) + ((b52 & b51) | ((b52 | b51) & b50)) + W54;
        int[] iArr72 = this.f38153J;
        int f927 = f9(iArr72[15]) + iArr72[14];
        int[] iArr73 = this.f38153J;
        iArr72[14] = sVU(iArr73[12]) + f927 + iArr73[7];
        int W55 = ((W(i62) + (((i61 ^ i60) & i62) ^ i60)) - 200395387) + this.f38153J[14] + i59;
        int i63 = b50 + W55;
        int b54 = b(b53) + ((b53 & b52) | ((b53 | b52) & b51)) + W55;
        int[] iArr74 = this.f38153J;
        int f928 = f9(iArr74[0]) + iArr74[15];
        int[] iArr75 = this.f38153J;
        iArr74[15] = sVU(iArr75[13]) + f928 + iArr75[8];
        int W56 = W(i63) + (((i62 ^ i61) & i63) ^ i61) + 275423344 + this.f38153J[15] + i60;
        int i64 = b51 + W56;
        int b55 = b(b54) + ((b54 & b53) | ((b54 | b53) & b52)) + W56;
        int[] iArr76 = this.f38153J;
        int f929 = f9(iArr76[1]) + iArr76[0];
        int[] iArr77 = this.f38153J;
        iArr76[0] = sVU(iArr77[14]) + f929 + iArr77[9];
        int W57 = W(i64) + (((i63 ^ i62) & i64) ^ i62) + 430227734 + this.f38153J[0] + i61;
        int i65 = b52 + W57;
        int b56 = b(b55) + ((b55 & b54) | ((b55 | b54) & b53)) + W57;
        int[] iArr78 = this.f38153J;
        int f930 = f9(iArr78[2]) + iArr78[1];
        int[] iArr79 = this.f38153J;
        iArr78[1] = sVU(iArr79[15]) + f930 + iArr79[10];
        int W58 = W(i65) + (((i64 ^ i63) & i65) ^ i63) + 506948616 + this.f38153J[1] + i62;
        int i66 = b53 + W58;
        int b57 = b(b56) + ((b56 & b55) | ((b56 | b55) & b54)) + W58;
        int[] iArr80 = this.f38153J;
        int f931 = f9(iArr80[3]) + iArr80[2];
        int[] iArr81 = this.f38153J;
        iArr80[2] = sVU(iArr81[0]) + f931 + iArr81[11];
        int W59 = W(i66) + (((i65 ^ i64) & i66) ^ i64) + 659060556 + this.f38153J[2] + i63;
        int i67 = b54 + W59;
        int b58 = b(b57) + ((b57 & b56) | ((b57 | b56) & b55)) + W59;
        int[] iArr82 = this.f38153J;
        int f932 = f9(iArr82[4]) + iArr82[3];
        int[] iArr83 = this.f38153J;
        iArr82[3] = sVU(iArr83[1]) + f932 + iArr83[12];
        int W60 = W(i67) + (((i66 ^ i65) & i67) ^ i65) + 883997877 + this.f38153J[3] + i64;
        int i68 = b55 + W60;
        int b59 = b(b58) + ((b58 & b57) | ((b58 | b57) & b56)) + W60;
        int[] iArr84 = this.f38153J;
        int f933 = f9(iArr84[5]) + iArr84[4];
        int[] iArr85 = this.f38153J;
        iArr84[4] = sVU(iArr85[2]) + f933 + iArr85[13];
        int W61 = W(i68) + (((i67 ^ i66) & i68) ^ i66) + 958139571 + this.f38153J[4] + i65;
        int i69 = b56 + W61;
        int b60 = b(b59) + ((b59 & b58) | ((b59 | b58) & b57)) + W61;
        int[] iArr86 = this.f38153J;
        int f934 = f9(iArr86[6]) + iArr86[5];
        int[] iArr87 = this.f38153J;
        iArr86[5] = sVU(iArr87[3]) + f934 + iArr87[14];
        int W62 = W(i69) + (((i68 ^ i67) & i69) ^ i67) + 1322822218 + this.f38153J[5] + i66;
        int i70 = b57 + W62;
        int b61 = b(b60) + ((b60 & b59) | ((b60 | b59) & b58)) + W62;
        int[] iArr88 = this.f38153J;
        int f935 = f9(iArr88[7]) + iArr88[6];
        int[] iArr89 = this.f38153J;
        iArr88[6] = sVU(iArr89[4]) + f935 + iArr89[15];
        int W63 = W(i70) + (((i69 ^ i68) & i70) ^ i68) + 1537002063 + this.f38153J[6] + i67;
        int i71 = b58 + W63;
        int b62 = b(b61) + ((b61 & b60) | ((b61 | b60) & b59)) + W63;
        int[] iArr90 = this.f38153J;
        int f936 = f9(iArr90[8]) + iArr90[7];
        int[] iArr91 = this.f38153J;
        iArr90[7] = sVU(iArr91[5]) + f936 + iArr91[0];
        int W64 = W(i71) + (((i70 ^ i69) & i71) ^ i69) + 1747873779 + this.f38153J[7] + i68;
        int i72 = b59 + W64;
        int b63 = b(b62) + ((b62 & b61) | ((b62 | b61) & b60)) + W64;
        int[] iArr92 = this.f38153J;
        int f937 = f9(iArr92[9]) + iArr92[8];
        int[] iArr93 = this.f38153J;
        iArr92[8] = sVU(iArr93[6]) + f937 + iArr93[1];
        int W65 = W(i72) + (((i71 ^ i70) & i72) ^ i70) + 1955562222 + this.f38153J[8] + i69;
        int i73 = b60 + W65;
        int b64 = b(b63) + ((b63 & b62) | ((b63 | b62) & b61)) + W65;
        int[] iArr94 = this.f38153J;
        int f938 = f9(iArr94[10]) + iArr94[9];
        int[] iArr95 = this.f38153J;
        iArr94[9] = sVU(iArr95[7]) + f938 + iArr95[2];
        int W66 = W(i73) + (((i72 ^ i71) & i73) ^ i71) + 2024104815 + this.f38153J[9] + i70;
        int i74 = b61 + W66;
        int b65 = b(b64) + ((b64 & b63) | ((b64 | b63) & b62)) + W66;
        int[] iArr96 = this.f38153J;
        int f939 = f9(iArr96[11]) + iArr96[10];
        int[] iArr97 = this.f38153J;
        iArr96[10] = sVU(iArr97[8]) + f939 + iArr97[3];
        int W67 = ((W(i74) + (((i73 ^ i72) & i74) ^ i72)) - 2067236844) + this.f38153J[10] + i71;
        int i75 = b62 + W67;
        int b66 = b(b65) + ((b65 & b64) | ((b65 | b64) & b63)) + W67;
        int[] iArr98 = this.f38153J;
        int f940 = f9(iArr98[12]) + iArr98[11];
        int[] iArr99 = this.f38153J;
        iArr98[11] = sVU(iArr99[9]) + f940 + iArr99[4];
        int W68 = ((W(i75) + (((i74 ^ i73) & i75) ^ i73)) - 1933114872) + this.f38153J[11] + i72;
        int i76 = b63 + W68;
        int b67 = b(b66) + ((b66 & b65) | ((b66 | b65) & b64)) + W68;
        int[] iArr100 = this.f38153J;
        int f941 = f9(iArr100[13]) + iArr100[12];
        int[] iArr101 = this.f38153J;
        iArr100[12] = sVU(iArr101[10]) + f941 + iArr101[5];
        int W69 = ((W(i76) + (((i75 ^ i74) & i76) ^ i74)) - 1866530822) + this.f38153J[12] + i73;
        int i77 = b64 + W69;
        int b68 = b(b67) + ((b67 & b66) | ((b67 | b66) & b65)) + W69;
        int[] iArr102 = this.f38153J;
        int f942 = f9(iArr102[14]) + iArr102[13];
        int[] iArr103 = this.f38153J;
        iArr102[13] = sVU(iArr103[11]) + f942 + iArr103[6];
        int W70 = ((W(i77) + (((i76 ^ i75) & i77) ^ i75)) - 1538233109) + this.f38153J[13] + i74;
        int i78 = b65 + W70;
        int b69 = b(b68) + ((b68 & b67) | ((b68 | b67) & b66)) + W70;
        int[] iArr104 = this.f38153J;
        int f943 = f9(iArr104[15]) + iArr104[14];
        int[] iArr105 = this.f38153J;
        iArr104[14] = sVU(iArr105[12]) + f943 + iArr105[7];
        int W71 = ((W(i78) + (((i77 ^ i76) & i78) ^ i76)) - 1090935817) + this.f38153J[14] + i75;
        int i79 = b66 + W71;
        int b70 = b(b69) + ((b69 & b68) | ((b69 | b68) & b67)) + W71;
        int[] iArr106 = this.f38153J;
        int f944 = f9(iArr106[0]) + iArr106[15];
        int[] iArr107 = this.f38153J;
        iArr106[15] = sVU(iArr107[13]) + f944 + iArr107[8];
        int W72 = ((W(i79) + (((i78 ^ i77) & i79) ^ i77)) - 965641998) + this.f38153J[15] + i76;
        int i80 = b67 + W72;
        int b71 = b(b70) + ((b70 & b69) | ((b70 | b69) & b68)) + W72;
        int[] iArr108 = this.sVU;
        iArr108[0] = iArr108[0] + b71;
        iArr108[1] = iArr108[1] + b70;
        iArr108[2] = iArr108[2] + b69;
        iArr108[3] = iArr108[3] + b68;
        iArr108[4] = iArr108[4] + i80;
        iArr108[5] = iArr108[5] + i79;
        iArr108[6] = iArr108[6] + i78;
        iArr108[7] = iArr108[7] + i77;
        Arrays.fill(this.gmP, 0);
        Arrays.fill(this.f38153J, 0);
    }

    public final void b(int i10, byte[] bArr) {
        if (bArr != null) {
            if (i10 > bArr.length) {
                throw new IllegalArgumentException(Rh.C.k(bArr.length, " bytes long)", f.l(i10, "reading ", " bytes of input starting at offset 0 will overrun end of input buffer (")));
            }
            if (i10 >= 0) {
                this.f38154W += i10;
                int i11 = 0;
                while (true) {
                    int i12 = this.f38155b;
                    int i13 = i12 + i10;
                    byte[] bArr2 = this.f38156f9;
                    if (i13 >= bArr2.length) {
                        int length = bArr2.length - i12;
                        System.arraycopy(bArr, i11, bArr2, i12, length);
                        f9();
                        i10 -= length;
                        i11 += length;
                        this.f38155b = 0;
                    } else {
                        System.arraycopy(bArr, i11, bArr2, i12, i10);
                        this.f38155b += i10;
                        return;
                    }
                }
            } else {
                throw new IllegalArgumentException("input length is negative (0)");
            }
        } else {
            throw new NullPointerException("Input data buffer is null");
        }
    }

    public static int W(int i10) {
        return b(i10, 25) ^ (b(i10, 6) ^ b(i10, 11));
    }

    public final byte[] b() {
        byte[] bArr = new byte[32];
        byte[] bArr2 = this.f38156f9;
        int i10 = this.f38155b;
        int i11 = i10 + 1;
        this.f38155b = i11;
        bArr2[i10] = Byte.MIN_VALUE;
        if (i10 + 9 > bArr2.length) {
            Arrays.fill(bArr2, i11, 64, (byte) 0);
            f9();
            this.f38155b = 0;
        }
        byte[] bArr3 = this.f38156f9;
        Arrays.fill(bArr3, this.f38155b, bArr3.length - 8, (byte) 0);
        long j10 = this.f38154W * 8;
        for (int i12 = 0; i12 < 8; i12++) {
            this.f38156f9[(r6.length - i12) - 1] = (byte) j10;
            j10 >>>= 8;
        }
        f9();
        int i13 = 0;
        for (int i14 : this.sVU) {
            bArr[i13] = (byte) (i14 >>> 24);
            bArr[i13 + 1] = (byte) (i14 >>> 16);
            int i15 = i13 + 3;
            bArr[i13 + 2] = (byte) (i14 >>> 8);
            i13 += 4;
            bArr[i15] = (byte) i14;
        }
        W();
        return bArr;
    }

    public static int b(int i10) {
        return b(i10, 22) ^ (b(i10, 2) ^ b(i10, 13));
    }
}

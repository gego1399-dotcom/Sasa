package com.checkout.components.wallet.common;

import G8.q;
import G8.r;
import ff.EnumC3307a;
import ff.EnumC3308b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LG8/q;", "Lff/a;", "toButtonTheme", "(LG8/q;)Lff/a;", "LG8/r;", "Lff/b;", "toButtonType", "(LG8/r;)Lff/b;", "wallet_standardRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ButtonOptionsMapperKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[q.values().length];
            try {
                q qVar = q.f5642a;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                q qVar2 = q.f5642a;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[r.values().length];
            try {
                r rVar = r.f5644a;
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                r rVar2 = r.f5644a;
                iArr2[2] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                r rVar3 = r.f5644a;
                iArr2[3] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                r rVar4 = r.f5644a;
                iArr2[4] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                r rVar5 = r.f5644a;
                iArr2[5] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                r rVar6 = r.f5644a;
                iArr2[6] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                r rVar7 = r.f5644a;
                iArr2[7] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                r rVar8 = r.f5644a;
                iArr2[1] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final EnumC3307a toButtonTheme(q qVar) {
        Intrinsics.d(qVar, "<this>");
        int i10 = WhenMappings.$EnumSwitchMapping$0[qVar.ordinal()];
        if (i10 == 1) {
            return EnumC3307a.Light;
        }
        if (i10 == 2) {
            return EnumC3307a.Dark;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final EnumC3308b toButtonType(r rVar) {
        Intrinsics.d(rVar, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[rVar.ordinal()]) {
            case 1:
                return EnumC3308b.Book;
            case 2:
                return EnumC3308b.Checkout;
            case 3:
                return EnumC3308b.Donate;
            case 4:
                return EnumC3308b.Order;
            case 5:
                return EnumC3308b.Pay;
            case 6:
                return EnumC3308b.Plain;
            case 7:
                return EnumC3308b.Subscribe;
            case 8:
                return EnumC3308b.Buy;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

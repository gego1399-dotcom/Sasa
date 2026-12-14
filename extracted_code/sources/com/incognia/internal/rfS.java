package com.incognia.internal;

import android.util.Log;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class rfS {

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f38031b = {"finance", "food", "mobility"};

    public static boolean b(String str) {
        boolean z5;
        String str2;
        ow owVar = (ow) DDS.f35308b.get();
        if (Intrinsics.areEqual(owVar, GLs.f35553b) ? true : Intrinsics.areEqual(owVar, zfv.f38761b)) {
            z5 = true;
        } else {
            if (!(Intrinsics.areEqual(owVar, f0.f37187b) ? true : Intrinsics.areEqual(owVar, RXl.f36344b) ? true : Intrinsics.areEqual(owVar, d3Z.f37071b))) {
                throw new NoWhenBranchMatchedException();
            }
            z5 = false;
        }
        if (!z5 && str != null) {
            if (Intrinsics.areEqual(owVar, f0.f37187b)) {
                str2 = "the Incognia SDK is not initialized";
            } else {
                str2 = Intrinsics.areEqual(owVar, RXl.f36344b) ? true : Intrinsics.areEqual(owVar, d3Z.f37071b) ? "the Incognia SDK is in an error state" : null;
            }
            if (str2 != null && eSs.f37155b.get()) {
                Log.w("Incognia", str + " won't be executed because " + str2);
            }
        }
        return z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.rfS.b(java.lang.String, java.lang.String):void");
    }
}

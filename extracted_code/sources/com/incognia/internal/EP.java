package com.incognia.internal;

import android.os.Looper;
import android.util.Log;
import com.incognia.RequestTokenStatus;
import com.incognia.RequestTokenWithStatus;
import dg.RunnableC2974e;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class EP {
    public static RequestTokenWithStatus b(String str, long j10, boolean z5) {
        if (!z5) {
            str = null;
        }
        try {
            if (Looper.getMainLooper().equals(Looper.myLooper())) {
                if (eSs.f37155b.get()) {
                    Log.e("Incognia", "You must not call this method from the main thread. Consider moving it to another thread or using the corresponding asynchronous method.");
                }
                return new RequestTokenWithStatus("AQEpJH0JsVaN_UZoh3MqdSwQHDqys1kr-rTqiQT9drBV0G63-eslAD17y-w8BHxb0l0Pizwukfibel9Wl_Q3J_I7MBf48I6PfgGxVAGmtYwbtQYkg9UTmnINRJJZIVgLxCVB6dLfPQL8VQE4XHhEs6YZCouKimFDTqVU6N3gc3B0SRmU3fRo_eHoee9HXF453T5DjaeNdJ5ymqiI7lRW1HZGrdbFQFUHjxTsMt7LIyQCcppFVgr1fETK2IsFHkbX6dgp46SnFLqRxW3a2yiXAgXdx_Qtk18DJSZWIgOwa4tzmHhgmr-q7FTfzHZc4gcmRQTJXzRANenQQDootdfPEY1CHhsAGxltpFMhmTcIcwHwsNAG_uK-u3zqtt_KrnEP0ECV8yOKsA1Da5kLAG2zHuMPOSfhS2g8Ni0hRUFZVesXX6ttc7CvOoFntWlGU3e0mvUtLBSgn_-F0cEG-agLCvA", RequestTokenStatus.TOKEN_CALL_SYNC_ON_MAIN_THREAD);
            }
            if (rfS.b(str)) {
                eSs.f37155b.get();
                return b(j10);
            }
            ow owVar = (ow) DDS.f35308b.get();
            return Intrinsics.areEqual(owVar, RXl.f36344b) ? true : Intrinsics.areEqual(owVar, d3Z.f37071b) ? new RequestTokenWithStatus("AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g", RequestTokenStatus.INTERNAL_ERROR) : Intrinsics.areEqual(owVar, f0.f37187b) ? new RequestTokenWithStatus("AZ92B1-cMXHtqzVE49Hp2UeYiSNNShBCODw0wwl62JCTPebIs-SSeBS7GzaYtlequkPKS-b1J8VzCz4UFSBkwMuNPr1yfwrifeHe2saKv6sO3HUBmth37t4AJ4rmIArTjI1ZYBHlP8614JukKE5djOQga4OrCdLOn38TIJ_aWC49XXqSaQvlFmkf92XccjQ1qZya7ow_xV9y4elxFoGVJDUtn7WAHNwm2WGi0dWDyXyz1S558qrzkykkkxyZ0CWIlIlNAo4IOxI06cvjCihlHByT-4xNr85qr3Kwz_s6SMZrGmlOLVt1TV6T8JLtpONyr62htaqInPf7M9WvtE2U6Eo4y4MDIE51lzZQM0QQV86gY3Fwhje9ZYWFmxA6SIxZ0r3jBf1MMeKcdqjccjBDf_i0jvBERsaItILWDBANhqnS9p7FuTPpvHp7cKKVPEmwCw", RequestTokenStatus.SDK_NOT_INITIALIZED) : new RequestTokenWithStatus("AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g", RequestTokenStatus.INTERNAL_ERROR);
        } catch (Throwable unused) {
            b((String) null);
            return new RequestTokenWithStatus("AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g", RequestTokenStatus.INTERNAL_ERROR);
        }
    }

    public static void b(String str, long j10, boolean z5, Function1 function1) {
        if (!z5) {
            str = null;
        }
        try {
            boolean z6 = true;
            if (!rfS.b(str)) {
                ow owVar = (ow) DDS.f35308b.get();
                if (!Intrinsics.areEqual(owVar, RXl.f36344b)) {
                    z6 = Intrinsics.areEqual(owVar, d3Z.f37071b);
                }
                if (z6) {
                    function1.invoke(new RequestTokenWithStatus("AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g", RequestTokenStatus.INTERNAL_ERROR));
                    return;
                } else if (Intrinsics.areEqual(owVar, f0.f37187b)) {
                    function1.invoke(new RequestTokenWithStatus("AZ92B1-cMXHtqzVE49Hp2UeYiSNNShBCODw0wwl62JCTPebIs-SSeBS7GzaYtlequkPKS-b1J8VzCz4UFSBkwMuNPr1yfwrifeHe2saKv6sO3HUBmth37t4AJ4rmIArTjI1ZYBHlP8614JukKE5djOQga4OrCdLOn38TIJ_aWC49XXqSaQvlFmkf92XccjQ1qZya7ow_xV9y4elxFoGVJDUtn7WAHNwm2WGi0dWDyXyz1S558qrzkykkkxyZ0CWIlIlNAo4IOxI06cvjCihlHByT-4xNr85qr3Kwz_s6SMZrGmlOLVt1TV6T8JLtpONyr62htaqInPf7M9WvtE2U6Eo4y4MDIE51lzZQM0QQV86gY3Fwhje9ZYWFmxA6SIxZ0r3jBf1MMeKcdqjccjBDf_i0jvBERsaItILWDBANhqnS9p7FuTPpvHp7cKKVPEmwCw", RequestTokenStatus.SDK_NOT_INITIALIZED));
                    return;
                } else {
                    function1.invoke(new RequestTokenWithStatus("AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g", RequestTokenStatus.INTERNAL_ERROR));
                    return;
                }
            }
            eSs.f37155b.get();
            AtomicReference atomicReference = new AtomicReference(null);
            if (j10 > 0) {
                atomicReference.set(new ZJ(new RunnableC2974e(0, function1)));
                new pl2(Pgh.f36235b, true).b(j10, (d7p) atomicReference.get());
            }
            ((Q6I) X8.W()).vZZ.b(new CRN(new WLO(atomicReference, function1)));
        } catch (Throwable unused) {
            b((String) null);
            function1.invoke(new RequestTokenWithStatus("AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g", RequestTokenStatus.INTERNAL_ERROR));
        }
    }

    public static void b(String str) {
        if (str == null) {
            str = "An unexpected error occurred during the request token generation.";
        }
        if (eSs.f37155b.get()) {
            Log.e("Incognia", "Error while generating request token. Reason: ".concat(str));
        }
    }

    public static final void b(Function1 function1) {
        b("Request token generation timed out.");
        function1.invoke(new RequestTokenWithStatus("AQwUZ-iksTYVRW03UG4jbk9C40roF_HuD-nDIH5e1t7Hq92fcsXSskPYQzhyv6GjOuelwXcC_T5enZYy43clKa9wAOE797TWKcjUoCC5r-kceTFDOrKIwkoCs6SFb1CQdeX1LhlJoO0bV1oZBUkh0G0IjIBpEteFNWCgewy6i0HRneZXifJ5TR0nEY0z9bevxNIo_q29b3fq12_sjJpRdc1mYg3YTtMG5nBfmJrS594XpRm3s5Y_rMZj6c5sQD23uq0w2-h8mEgsudgf3bC5_-ez0LsjRe0sd1OEqO2gkTKRiy-EUhrNyunaExg20DNpwjK667Iw2eXLPzOSuSxldY5LfMVMRjU18uSME6ndD7uIsPw6Fna2nIi_pwLt-CWAZ6v1aYqAjwfSYlE0ufzEaMTluO0pb99G12RWYVh2QVtjricLdoIaKNr_7bXpa5wCrQ", RequestTokenStatus.TIMEOUT));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.incognia.RequestTokenWithStatus b(com.incognia.internal.syj r8) {
        /*
            java.lang.String r0 = com.incognia.internal.O69.f36077b
            r0 = 0
            com.incognia.internal.eu r1 = com.incognia.internal.X8.W()     // Catch: java.lang.Throwable -> L10
            com.incognia.internal.Q6I r1 = (com.incognia.internal.Q6I) r1     // Catch: java.lang.Throwable -> L10
            com.incognia.internal.vM r1 = r1.f36273i     // Catch: java.lang.Throwable -> L10
            com.incognia.internal.Cs5 r8 = r1.b(r8)     // Catch: java.lang.Throwable -> L10
            goto L11
        L10:
            r8 = r0
        L11:
            if (r8 == 0) goto L9b
            com.incognia.internal.qhx r1 = com.incognia.internal.qhx.f37952b
            int r2 = r8.f35278f9
            java.lang.Integer r3 = r8.sVU
            monitor-enter(r1)
            com.incognia.internal.ORV r4 = com.incognia.internal.qhx.b()     // Catch: java.lang.Throwable -> L43
            java.util.List r4 = r4.f36098b     // Catch: java.lang.Throwable -> L43
            java.util.ArrayList r4 = kotlin.collections.CollectionsKt.I0(r4)     // Catch: java.lang.Throwable -> L43
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L43
            r4.add(r2)     // Catch: java.lang.Throwable -> L43
            com.incognia.internal.ORV r2 = com.incognia.internal.qhx.b()     // Catch: java.lang.Throwable -> L43
            java.util.List r2 = r2.f36097W     // Catch: java.lang.Throwable -> L43
            java.util.ArrayList r2 = kotlin.collections.CollectionsKt.I0(r2)     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L45
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L43
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L43
            r2.add(r3)     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            r8 = move-exception
            goto L99
        L45:
            com.incognia.internal.ORV r3 = new com.incognia.internal.ORV     // Catch: java.lang.Throwable -> L43
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> L43
            com.incognia.internal.kT r2 = com.incognia.internal.QHn.f36286b     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = com.incognia.internal.qhx.f37951W     // Catch: java.lang.Throwable -> L43
            com.incognia.internal.g6x r5 = com.incognia.internal.g6x.f37252b     // Catch: java.lang.Throwable -> L43
            r2.b(r4, r3, r5)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            com.incognia.internal.X8.W()     // Catch: java.lang.Throwable -> L92
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L92
            com.incognia.internal.Cu r3 = com.incognia.internal.O69.f36076W     // Catch: java.lang.Throwable -> L92
            java.util.concurrent.atomic.AtomicLong r4 = com.incognia.internal.O69.f36078f9     // Catch: java.lang.Throwable -> L92
            long r5 = r4.getAndIncrement()     // Catch: java.lang.Throwable -> L92
            r3.getClass()     // Catch: java.lang.Throwable -> L92
            org.json.JSONObject r3 = r8.f35277b     // Catch: java.lang.Throwable -> L92
            java.lang.String r7 = com.incognia.internal.Cu.f35282b     // Catch: java.lang.Throwable -> L92
            com.incognia.internal.Lmj r8 = r8.f35276W     // Catch: java.lang.Throwable -> L92
            int r8 = r8.f35865b     // Catch: java.lang.Throwable -> L92
            r3.put(r7, r8)     // Catch: java.lang.Throwable -> L92
            java.lang.String r8 = com.incognia.internal.Cu.f35281W     // Catch: java.lang.Throwable -> L92
            r3.put(r8, r5)     // Catch: java.lang.Throwable -> L92
            java.lang.String r8 = com.incognia.internal.Cu.f35283f9     // Catch: java.lang.Throwable -> L92
            r3.put(r8, r1)     // Catch: java.lang.Throwable -> L92
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Throwable -> L92
            long r1 = r4.get()     // Catch: java.lang.Throwable -> L92
            com.incognia.internal.kT r3 = com.incognia.internal.QHn.f36287f9     // Catch: java.lang.Throwable -> L92
            java.lang.String r4 = com.incognia.internal.O69.f36077b     // Catch: java.lang.Throwable -> L92
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L92
            r3.b(r4, r1)     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = com.incognia.internal.ICR.f9(r8)     // Catch: java.lang.Throwable -> L92
        L92:
            if (r0 == 0) goto L9b
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r0)
            goto Laa
        L99:
            monitor-exit(r1)
            throw r8
        L9b:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            com.incognia.internal.oMh r8 = new com.incognia.internal.oMh
            r8.<init>()
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)
        Laa:
            java.lang.Throwable r0 = kotlin.Result.m69exceptionOrNullimpl(r8)
            if (r0 != 0) goto Lba
            java.lang.String r8 = (java.lang.String) r8
            com.incognia.RequestTokenWithStatus r0 = new com.incognia.RequestTokenWithStatus
            com.incognia.RequestTokenStatus r1 = com.incognia.RequestTokenStatus.SUCCESS
            r0.<init>(r8, r1)
            goto Lc3
        Lba:
            com.incognia.RequestTokenWithStatus r0 = new com.incognia.RequestTokenWithStatus
            com.incognia.RequestTokenStatus r8 = com.incognia.RequestTokenStatus.INTERNAL_ERROR
            java.lang.String r1 = "AcD6PmlVdDAQr3cBMrWbEw8oQPYHX3RZrLLGheI9I7LMwL_Xav24TCOH9NLmh7YzfufrrrSLB-k2JE4aXGodTH_YofIai1wyuJzIsHB4U5LrEb8G4nvkilmktCg8QR-_4sB3cnIe4c3pVQXamwwhwyTsvA27KH2pvqtC3QQaqu6Tti3KGJbKebvVw9RQRwOoMsfH_xyKE6Ukoewt0RKQkhzkxooi3esUukMF9-CwsIEbv3p_2CJrsov7pD1ZClWRPMIba3Wg8pBKisa3mziukjfi7vRdDE24d10NLkcIve6X3NUqqaf4lJc_3leDSamRxU_JMquzIone4E-zvFTjDayk_WqW3ldspVbd1_rLQzHjCalUp94wt_qMy9Kb-4L8OF7wczhMcprY6qQxExm2Ra7KFh3NSH7WLoE_mOHUrGxEcvQDBHqzFpIRQqO7xmK09g"
            r0.<init>(r1, r8)
        Lc3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.EP.b(com.incognia.internal.syj):com.incognia.RequestTokenWithStatus");
    }

    public static RequestTokenWithStatus b(long j10) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((Q6I) X8.W()).vZZ.b(new CRN(new Kpk(objectRef, countDownLatch)));
        countDownLatch.await(j10, TimeUnit.MILLISECONDS);
        RequestTokenWithStatus requestTokenWithStatus = (RequestTokenWithStatus) objectRef.f50892a;
        if (requestTokenWithStatus != null) {
            return requestTokenWithStatus;
        }
        b("Request token generation timed out.");
        return new RequestTokenWithStatus("AQwUZ-iksTYVRW03UG4jbk9C40roF_HuD-nDIH5e1t7Hq92fcsXSskPYQzhyv6GjOuelwXcC_T5enZYy43clKa9wAOE797TWKcjUoCC5r-kceTFDOrKIwkoCs6SFb1CQdeX1LhlJoO0bV1oZBUkh0G0IjIBpEteFNWCgewy6i0HRneZXifJ5TR0nEY0z9bevxNIo_q29b3fq12_sjJpRdc1mYg3YTtMG5nBfmJrS594XpRm3s5Y_rMZj6c5sQD23uq0w2-h8mEgsudgf3bC5_-ez0LsjRe0sd1OEqO2gkTKRiy-EUhrNyunaExg20DNpwjK667Iw2eXLPzOSuSxldY5LfMVMRjU18uSME6ndD7uIsPw6Fna2nIi_pwLt-CWAZ6v1aYqAjwfSYlE0ufzEaMTluO0pb99G12RWYVh2QVtjricLdoIaKNr_7bXpa5wCrQ", RequestTokenStatus.TIMEOUT);
    }
}

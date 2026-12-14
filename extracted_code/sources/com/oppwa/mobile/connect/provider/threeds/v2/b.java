package com.oppwa.mobile.connect.provider.threeds.v2;

import A.B;
import com.nsoftware.ipworks3ds.sdk.ChallengeStatusReceiver;
import com.nsoftware.ipworks3ds.sdk.event.CompletionEvent;
import com.nsoftware.ipworks3ds.sdk.event.ErrorMessage;
import com.nsoftware.ipworks3ds.sdk.event.ProtocolErrorEvent;
import com.nsoftware.ipworks3ds.sdk.event.RuntimeErrorEvent;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Optional;
import java.util.function.Function;

/* loaded from: classes4.dex */
class b extends a implements ChallengeStatusReceiver {
    /* JADX INFO: Access modifiers changed from: private */
    public String a(ErrorMessage errorMessage) {
        return a(errorMessage.getErrorCode(), errorMessage.getErrorDescription(), errorMessage.getErrorDetails());
    }

    public void cancelled() {
        Logger.info("ThreeDS2", "Challenge cancelled.");
        a(PaymentError.getThreeDS2ChallengeCanceledError());
    }

    public void completed(CompletionEvent completionEvent) {
        Logger.info("ThreeDS2", "Challenge completed.");
        a((PaymentError) null);
    }

    public void protocolError(ProtocolErrorEvent protocolErrorEvent) {
        Logger.error("ThreeDS2", "Challenge protocol error.");
        a(PaymentError.getThreeDS2Error((String) Optional.ofNullable(protocolErrorEvent.getErrorMessage()).map(new Function() { // from class: com.oppwa.mobile.connect.provider.threeds.v2.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String a2;
                a2 = b.this.a((ErrorMessage) obj);
                return a2;
            }
        }).orElse("Protocol error.")));
    }

    public void runtimeError(RuntimeErrorEvent runtimeErrorEvent) {
        Logger.error("ThreeDS2", "Challenge runtime error.");
        a(PaymentError.getThreeDS2Error((String) Optional.ofNullable(runtimeErrorEvent).map(new Function() { // from class: com.oppwa.mobile.connect.provider.threeds.v2.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String a2;
                a2 = b.this.a((RuntimeErrorEvent) obj);
                return a2;
            }
        }).orElse("Runtime error.")));
    }

    public void timedout() {
        Logger.info("ThreeDS2", "Challenge timed out.");
        a(PaymentError.getThreeDS2TimedOutError(a("000", "Transaction closed due to internal timeout expiration", null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(RuntimeErrorEvent runtimeErrorEvent) {
        return a(runtimeErrorEvent.getErrorCode(), runtimeErrorEvent.getErrorMessage(), null);
    }

    private String a(String str, String str2, String str3) {
        return str + ": " + str2 + ((String) Optional.ofNullable(str3).map(new Function() { // from class: com.oppwa.mobile.connect.provider.threeds.v2.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String a2;
                a2 = b.this.a((String) obj);
                return a2;
            }
        }).orElse(""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return B.m(" (", str, ")");
    }
}

package com.incognia.internal;

import android.security.keystore.KeyPermanentlyInvalidatedException;
import dg.C2972c;
import dg.C2988t;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class P48 implements Gg, tcn {
    public static final String PqK = (String) wGk.f38486Y.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f36177V = (String) wGk.f38447Nh.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final MkB f36179W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36180b;

    /* renamed from: f9, reason: collision with root package name */
    public final ccL f36181f9;
    public final K sVU;
    public D5f gmP = aNe.f36890b;

    /* renamed from: J, reason: collision with root package name */
    public boolean f36178J = W();

    public P48(pl2 pl2Var, MkB mkB, W6 w6, ccL ccl, K k10) {
        this.f36180b = pl2Var;
        this.f36179W = mkB;
        this.f36181f9 = ccl;
        this.sVU = k10;
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.gmP = tOI.f38169b;
        if (CnH.b(CnH.f35271b, 24, 0, 2) && this.f36178J && R() == null) {
            MkB.b(this.f36179W, f36177V);
        }
    }

    @Override // com.incognia.internal.tcn
    public final void PqK() {
        njO.b(this, new C2988t(this, 0));
    }

    public final SecretKey R() {
        try {
            KeyStore keyStore = this.f36179W.f35956b;
            if (keyStore != null) {
                keyStore.load(null);
            }
        } catch (Throwable unused) {
        }
        MkB mkB = this.f36179W;
        String str = f36177V;
        try {
            KeyStore keyStore2 = mkB.f35956b;
            return (SecretKey) (keyStore2 != null ? keyStore2.getKey(str, null) : null);
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // com.incognia.internal.tcn
    public final void V() {
        DF7.b(this);
    }

    public final void W(boolean z5) {
        if (z5) {
            kT kTVar = QHn.f36287f9;
            String str = PqK;
            NL nl2 = NL.f35988b;
            kTVar.b(str, new s0(((s0) kTVar.b(nl2, str)) != null ? 1 + ((s0) kTVar.b(nl2, str)).f38043b : 1, System.currentTimeMillis()), xKv.f38618b);
            return;
        }
        kT kTVar2 = QHn.f36287f9;
        String str2 = PqK;
        if (((s0) kTVar2.b(NL.f35988b, str2)) == null) {
            kTVar2.b(str2, new s0(0, System.currentTimeMillis()), xKv.f38618b);
        }
    }

    @Override // com.incognia.internal.sX
    public final void b(S0A s0a) {
        DF7.W(this);
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.gmP = b66.f36939b;
        if (CnH.b(CnH.f35271b, 24, 0, 2) && this.f36178J) {
            njO.b(this, new C2988t(this, 1));
        }
    }

    @Override // com.incognia.internal.tcn
    public final boolean gmP() {
        return this.f36178J;
    }

    @Override // com.incognia.internal.tcn
    public final void olU() {
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.gmP;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f36180b;
    }

    @Override // com.incognia.internal.tcn
    public final void b(boolean z5) {
        this.f36178J = z5;
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.gmP = L4.f35829b;
        cj0.invoke();
    }

    public static final void b(P48 p48) {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            p48.b((Function1) null);
        }
    }

    public final void b(Jup jup) {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            if (njO.b(this, new C2972c(6, this, jup))) {
                return;
            }
            Result.Companion companion = Result.INSTANCE;
            jup.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(PqK)))).getValue());
            Unit unit = Unit.INSTANCE;
            return;
        }
        jup.b(Result.m65boximpl(Result.m66constructorimpl(null)).getValue());
        Unit unit2 = Unit.INSTANCE;
    }

    @Override // com.incognia.internal.tcn
    public final boolean W() {
        if (Intrinsics.areEqual(this.sVU.b(), r.f37977b)) {
            return false;
        }
        return this.f36181f9.W(PqK);
    }

    public static final void b(P48 p48, Function1 function1) {
        p48.b(function1);
    }

    public static final void W(P48 p48) {
        p48.b((Function1) null);
    }

    public final void b(Function1 function1) {
        try {
            if (R() == null) {
                MkB.b(this.f36179W, f36177V);
            }
            Cipher.getInstance("AES/CBC/PKCS7Padding").init(1, R());
            W(false);
            if (function1 != null) {
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl((s0) QHn.f36287f9.b(NL.f35988b, PqK))));
            }
        } catch (Throwable th2) {
            if (!(th2 instanceof KeyPermanentlyInvalidatedException)) {
                if (function1 != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(th2))));
                    return;
                }
                return;
            }
            W(true);
            MkB.b(this.f36179W, f36177V);
            if (function1 != null) {
                Result.Companion companion3 = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl((s0) QHn.f36287f9.b(NL.f35988b, PqK))));
            }
        }
    }
}

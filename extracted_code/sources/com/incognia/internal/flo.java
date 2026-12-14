package com.incognia.internal;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class flo implements P0 {

    /* renamed from: f9, reason: collision with root package name */
    public static final String f37225f9 = (String) wGk.mU4.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37226W = LazyKt.lazy(aKD.f36887b);

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f37227b;

    public flo(Ssq ssq) {
        this.f37227b = ssq;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37226W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Ssq ssq;
        String str;
        String str2;
        int b7;
        r3 r3Var;
        List list;
        PackageInfo b8;
        try {
            Result.Companion companion = Result.INSTANCE;
            ssq = this.f37227b;
            str = f37225f9;
            ssq.getClass();
            str2 = null;
            try {
                b7 = OFM.f36083b.b();
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if ((Intrinsics.areEqual(str, ssq.olU) || ssq.f36422f9) && (b8 = Uck.b(ssq.f36420W, str, b7)) != null) {
            ssq.sVU.getClass();
            r3Var = H2T.b(b8, null);
            if (r3Var != null && (list = r3Var.PqK) != null) {
                byte[] byteArray = ((Signature) list.get(0)).toByteArray();
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(byteArray);
                str2 = cT.f9(2, messageDigest.digest());
            }
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.k8u.getValue(), str2, new Hnm(new ZAg(str2))));
            Bo7.b(m66constructorimpl, wa2);
            Unit unit = Unit.INSTANCE;
        }
        r3Var = null;
        if (r3Var != null) {
            byte[] byteArray2 = ((Signature) list.get(0)).toByteArray();
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-1");
            messageDigest2.update(byteArray2);
            str2 = cT.f9(2, messageDigest2.digest());
        }
        m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.k8u.getValue(), str2, new Hnm(new ZAg(str2))));
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}

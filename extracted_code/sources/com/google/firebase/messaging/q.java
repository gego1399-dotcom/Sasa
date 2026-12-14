package com.google.firebase.messaging;

import android.os.Bundle;
import androidx.appcompat.widget.C1243n0;
import com.google.firebase.FirebaseApp;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import tc.C4881q;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseApp f33140a;

    /* renamed from: b, reason: collision with root package name */
    public final s f33141b;

    /* renamed from: c, reason: collision with root package name */
    public final Eb.a f33142c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC5344b f33143d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC5344b f33144e;

    /* renamed from: f, reason: collision with root package name */
    public final ze.d f33145f;

    public q(FirebaseApp firebaseApp, s sVar, InterfaceC5344b interfaceC5344b, InterfaceC5344b interfaceC5344b2, ze.d dVar) {
        firebaseApp.a();
        Eb.a aVar = new Eb.a(firebaseApp.f32990a);
        this.f33140a = firebaseApp;
        this.f33141b = sVar;
        this.f33142c = aVar;
        this.f33143d = interfaceC5344b;
        this.f33144e = interfaceC5344b2;
        this.f33145f = dVar;
    }

    public final C4881q a(C4881q c4881q) {
        return c4881q.g(new V2.w(0), new C1243n0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0143 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r7, java.lang.String r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.q.b(java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    public final C4881q c(String str, String str2, Bundle bundle) {
        int i10;
        try {
            b(str, str2, bundle);
            Eb.a aVar = this.f33142c;
            Eb.p pVar = Eb.p.f4204a;
            E3.g gVar = aVar.f4164c;
            if (gVar.d() < 12000000) {
                return gVar.e() != 0 ? aVar.a(bundle).h(pVar, new io.sentry.internal.debugmeta.b(5, aVar, bundle)) : androidx.room.I.X0(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            Eb.n b7 = Eb.n.b(aVar.f4163b);
            synchronized (b7) {
                i10 = b7.f4199a;
                b7.f4199a = i10 + 1;
            }
            return b7.c(new Eb.l(i10, 1, bundle, 1)).g(pVar, Eb.c.f4170b);
        } catch (InterruptedException | ExecutionException e10) {
            return androidx.room.I.X0(e10);
        }
    }
}

package Zc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import ed.C3199b;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class f extends Yb.h {

    /* renamed from: b, reason: collision with root package name */
    public final ed.x f19246b;

    /* renamed from: q, reason: collision with root package name */
    public final C4874j f19247q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f19248r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, C4874j c4874j) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback", 5);
        this.f19248r = gVar;
        this.f19246b = new ed.x("OnRequestIntegrityTokenCallback");
        this.f19247q = c4874j;
    }

    @Override // Yb.h
    public final boolean E0(int i10, Parcel parcel) {
        if (i10 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) ed.o.a(parcel);
        ed.o.b(parcel);
        g gVar = this.f19248r;
        C3199b c3199b = gVar.f19253e;
        C4874j c4874j = this.f19247q;
        c3199b.c(c4874j);
        this.f19246b.b("onRequestIntegrityToken", new Object[0]);
        Fb.c h6 = gVar.f19252d.h(bundle);
        if (h6 != null) {
            c4874j.c(h6);
            return true;
        }
        String string = bundle.getString("token");
        if (string == null) {
            c4874j.c(new a(-100, null));
            return true;
        }
        bundle.getLong("request.token.sid");
        j0.f.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("IntegrityDialogWrapper");
        c4874j.d(new j(string));
        return true;
    }
}

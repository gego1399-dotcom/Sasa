package Zc;

import android.content.Context;
import android.os.Bundle;
import ed.C3199b;
import java.util.ArrayList;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final ed.x f19279a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19280b;

    /* renamed from: c, reason: collision with root package name */
    public final C4874j f19281c;

    /* renamed from: d, reason: collision with root package name */
    public final V2.f f19282d;

    /* renamed from: e, reason: collision with root package name */
    public final C3199b f19283e;

    public r(Context context, ed.x xVar, V2.f fVar) {
        C4874j c4874j = new C4874j();
        this.f19281c = c4874j;
        this.f19280b = context.getPackageName();
        this.f19279a = xVar;
        this.f19282d = fVar;
        C3199b c3199b = new C3199b(context, xVar, "ExpressIntegrityService", s.f19284a, new V2.f(25));
        this.f19283e = c3199b;
        c3199b.a().post(new m(this, c4874j, context));
    }

    public static Bundle a(r rVar, x xVar, long j10, long j11) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", rVar.f19280b);
        bundle.putLong("cloud.prj", j10);
        bundle.putString("nonce", xVar.f19291a);
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(xVar.f19292b));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ed.p(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(Ol.d.d(arrayList)));
        return bundle;
    }

    public static Bundle b(r rVar, long j10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", rVar.f19280b);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ed.p(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(Ol.d.d(arrayList)));
        return bundle;
    }

    public static boolean c(r rVar) {
        return rVar.f19281c.f55147a.m() && ((Integer) rVar.f19281c.f55147a.j()).intValue() < 83420000;
    }

    public static boolean d(r rVar) {
        return rVar.f19281c.f55147a.m() && ((Integer) rVar.f19281c.f55147a.j()).intValue() == 0;
    }
}

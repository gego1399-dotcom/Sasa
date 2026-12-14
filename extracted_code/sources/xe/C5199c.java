package xe;

import Id.o;
import Rd.A0;
import android.content.Context;
import androidx.room.I;
import java.util.Set;
import java.util.concurrent.Executor;
import tc.C4881q;
import ye.InterfaceC5344b;

/* renamed from: xe.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5199c implements InterfaceC5201e, f {

    /* renamed from: a, reason: collision with root package name */
    public final o f57512a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f57513b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC5344b f57514c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f57515d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f57516e;

    public C5199c(Context context, String str, Set set, InterfaceC5344b interfaceC5344b, Executor executor) {
        this.f57512a = new o(new Dd.c(context, str));
        this.f57515d = set;
        this.f57516e = executor;
        this.f57514c = interfaceC5344b;
        this.f57513b = context;
    }

    public final C4881q a() {
        if (!A0.B(this.f57513b)) {
            return I.Y0("");
        }
        return I.O(this.f57516e, new CallableC5198b(this, 0));
    }

    public final void b() {
        if (this.f57515d.size() <= 0) {
            I.Y0(null);
        } else if (!A0.B(this.f57513b)) {
            I.Y0(null);
        } else {
            I.O(this.f57516e, new CallableC5198b(this, 1));
        }
    }
}

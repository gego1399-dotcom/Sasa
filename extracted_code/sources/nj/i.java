package nj;

import java.util.logging.Level;
import java.util.logging.Logger;
import mj.InterfaceC4326a;

/* loaded from: classes4.dex */
public final class i implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n[] f53137a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f53138b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53139c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f53140d;

    public i(n[] nVarArr, e eVar, String str, k kVar) {
        this.f53137a = nVarArr;
        this.f53138b = eVar;
        this.f53139c = str;
        this.f53140d = kVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        Object obj = objArr[0];
        C4435a c4435a = obj instanceof Exception ? new C4435a("probe error", (Exception) obj) : obj instanceof String ? new C4435a("probe error: ".concat((String) obj)) : new C4435a("probe error");
        String str = this.f53137a[0].f53181c;
        this.f53138b.call(new Object[0]);
        Logger logger = k.f53142B;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("probe transport \"%s\" failed because of error: %s", this.f53139c, obj));
        }
        this.f53140d.a("upgradeError", c4435a);
    }
}

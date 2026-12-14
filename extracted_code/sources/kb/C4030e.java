package kb;

import Bd.o;
import Rh.J;
import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* renamed from: kb.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4030e {

    /* renamed from: a, reason: collision with root package name */
    public final J f50643a;

    /* renamed from: b, reason: collision with root package name */
    public final o f50644b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f50645c;

    public C4030e(Context context, o oVar) {
        J j10 = new J(context);
        this.f50645c = new HashMap();
        this.f50643a = j10;
        this.f50644b = oVar;
    }

    public final synchronized InterfaceC4031f a(String str) {
        if (this.f50645c.containsKey(str)) {
            return (InterfaceC4031f) this.f50645c.get(str);
        }
        CctBackendFactory b0 = this.f50643a.b0(str);
        if (b0 == null) {
            return null;
        }
        o oVar = this.f50644b;
        InterfaceC4031f create = b0.create(new C4028c((Context) oVar.f1973b, (tb.a) oVar.f1974c, (tb.a) oVar.f1975d, str));
        this.f50645c.put(str, create);
        return create;
    }
}

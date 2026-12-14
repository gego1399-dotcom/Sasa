package F2;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class o implements InterfaceC0374g {

    /* renamed from: b, reason: collision with root package name */
    public String f4865b;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4868e;

    /* renamed from: a, reason: collision with root package name */
    public final Ae.d f4864a = new Ae.d(5);

    /* renamed from: c, reason: collision with root package name */
    public final int f4866c = JosStatusCodes.RTN_CODE_COMMON_ERROR;

    /* renamed from: d, reason: collision with root package name */
    public final int f4867d = JosStatusCodes.RTN_CODE_COMMON_ERROR;

    @Override // F2.InterfaceC0374g
    public final InterfaceC0375h a() {
        return new r(this.f4865b, this.f4866c, this.f4867d, this.f4868e, this.f4864a);
    }

    public final void b(HashMap hashMap) {
        Ae.d dVar = this.f4864a;
        synchronized (dVar) {
            dVar.f804b = null;
            ((HashMap) dVar.f803a).clear();
            ((HashMap) dVar.f803a).putAll(hashMap);
        }
    }
}

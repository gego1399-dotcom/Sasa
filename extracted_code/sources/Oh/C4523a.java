package oh;

import Em.X;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import za.f;

/* renamed from: oh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4523a extends f {

    /* renamed from: c, reason: collision with root package name */
    public final Map f53530c;

    /* renamed from: d, reason: collision with root package name */
    public final X f53531d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f53532e;

    public C4523a(Map map, boolean z5) {
        super(25);
        this.f53531d = new X(12);
        this.f53530c = map;
        this.f53532e = z5;
    }

    @Override // za.f
    public final Object V(String str) {
        return this.f53530c.get(str);
    }

    @Override // za.f
    public final String X() {
        return (String) this.f53530c.get("method");
    }

    public final void X0(ArrayList arrayList) {
        if (this.f53532e) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        X x10 = this.f53531d;
        hashMap2.put("code", (String) x10.f4419c);
        hashMap2.put("message", (String) x10.f4420d);
        hashMap2.put("data", x10.f4421e);
        hashMap.put(UiComponentContainer.RESULT_ERROR, hashMap2);
        arrayList.add(hashMap);
    }

    @Override // za.f
    public final boolean Y() {
        return this.f53532e;
    }

    public final void Y0(ArrayList arrayList) {
        if (this.f53532e) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("result", this.f53531d.f4418b);
        arrayList.add(hashMap);
    }

    @Override // za.f
    public final d a0() {
        return this.f53531d;
    }

    @Override // za.f
    public final boolean e0() {
        return this.f53530c.containsKey("transactionId");
    }
}

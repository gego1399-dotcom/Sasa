package Aj;

import java.io.Serializable;

/* loaded from: classes4.dex */
public final class d implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final k[] f836a;

    public d(k[] kVarArr) {
        this.f836a = kVarArr;
    }

    private final Object readResolve() {
        k[] kVarArr = this.f836a;
        k kVar = l.f841a;
        for (k kVar2 : kVarArr) {
            kVar = kVar.plus(kVar2);
        }
        return kVar;
    }
}

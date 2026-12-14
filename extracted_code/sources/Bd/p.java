package Bd;

import A0.C0065i;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public final class p extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0065i f1976a;

    public p(C0065i c0065i) {
        this.f1976a = c0065i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        C0065i c0065i = this.f1976a;
        try {
            Mac mac = (Mac) l.f1969f.a((String) c0065i.f305c);
            mac.init((SecretKeySpec) c0065i.f306d);
            return mac;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }
}

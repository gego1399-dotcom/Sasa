package Ye;

import com.google.android.recaptcha.internal.H6;
import com.google.android.recaptcha.internal.I6;
import com.google.android.recaptcha.internal.J6;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f18753a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f18754b;

    public /* synthetic */ f(J6 j62) {
        this.f18753a = new HashMap(j62.f31797a);
        this.f18754b = new HashMap(j62.f31798b);
    }

    public void a(lc.f fVar) {
        HashMap hashMap = this.f18754b;
        Object obj = hashMap.get(fVar);
        hashMap.remove(fVar);
        this.f18753a.remove(obj);
    }

    public void b(H6 h6) {
        I6 i62 = new I6(h6.f31767a, h6.f31768b);
        HashMap hashMap = this.f18753a;
        if (!hashMap.containsKey(i62)) {
            hashMap.put(i62, h6);
            return;
        }
        H6 h62 = (H6) hashMap.get(i62);
        if (!h62.equals(h6) || !h6.equals(h62)) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(i62.toString()));
        }
    }

    public f(int i10) {
        switch (i10) {
            case 1:
                this.f18753a = new HashMap();
                this.f18754b = new HashMap();
                break;
            default:
                this.f18753a = new HashMap();
                this.f18754b = new HashMap();
                break;
        }
    }
}

package pd;

import A0.C0065i;
import Ad.B;
import Ad.C0080b;
import Ad.C0086h;
import Ad.C0090l;
import Ad.C0101x;
import Ad.F;
import Ad.J;
import Ad.O;
import Ad.Q;
import Ad.m0;
import Ad.p0;
import Ad.r;
import Ad.u0;
import Bd.n;
import Bd.o;
import Bd.q;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import od.AbstractC4503h;
import od.InterfaceC4504i;
import rd.C4719a;
import vd.k;

/* renamed from: pd.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4583d extends k {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f53961b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4583d(int i10, Class cls) {
        super(cls);
        this.f53961b = i10;
    }

    @Override // vd.k
    public final Object a(AbstractC2606a abstractC2606a) {
        switch (this.f53961b) {
            case 0:
                C0086h c0086h = (C0086h) abstractC2606a;
                k[] kVarArr = {new g(n.class)};
                HashMap hashMap = new HashMap();
                for (k kVar : kVarArr) {
                    Class cls = kVar.f56805a;
                    if (hashMap.containsKey(cls)) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    hashMap.put(cls, kVar);
                }
                if (kVarArr.length > 0) {
                    Class cls2 = kVarArr[0].f56805a;
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                C0090l q5 = c0086h.q();
                k kVar2 = (k) unmodifiableMap.get(n.class);
                if (kVar2 == null) {
                    throw new IllegalArgumentException("Requested primitive class " + n.class.getCanonicalName() + " not supported.");
                }
                n nVar = (n) kVar2.a(q5);
                k[] kVarArr2 = {new C4583d(10, InterfaceC4504i.class)};
                HashMap hashMap2 = new HashMap();
                for (k kVar3 : kVarArr2) {
                    Class cls3 = kVar3.f56805a;
                    if (hashMap2.containsKey(cls3)) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    hashMap2.put(cls3, kVar3);
                }
                if (kVarArr2.length > 0) {
                    Class cls4 = kVarArr2[0].f56805a;
                }
                Map unmodifiableMap2 = Collections.unmodifiableMap(hashMap2);
                Q r5 = c0086h.r();
                k kVar4 = (k) unmodifiableMap2.get(InterfaceC4504i.class);
                if (kVar4 != null) {
                    return new Bd.k(nVar, (InterfaceC4504i) kVar4.a(r5), c0086h.r().s().q());
                }
                throw new IllegalArgumentException("Requested primitive class " + InterfaceC4504i.class.getCanonicalName() + " not supported.");
            case 1:
                r rVar = (r) abstractC2606a;
                return new Bd.c(rVar.r().o(), rVar.q().w());
            case 2:
                return new Bd.d(((C0101x) abstractC2606a).o().w());
            case 3:
                return new C4719a(((B) abstractC2606a).p().w());
            case 4:
                return new Bd.j(0, ((J) abstractC2606a).p().w());
            case 5:
                String o3 = ((m0) abstractC2606a).p().o();
                return AbstractC4503h.a(o3).b(o3);
            case 6:
                p0 p0Var = (p0) abstractC2606a;
                String p10 = p0Var.p().p();
                return new j(p0Var.p().o(), AbstractC4503h.a(p10).b(p10));
            case 7:
                return new Bd.j(1, ((u0) abstractC2606a).p().w());
            case 8:
                return new Bd.e(((F) abstractC2606a).o().w());
            case 9:
                C0080b c0080b = (C0080b) abstractC2606a;
                return new q(new o(c0080b.q().w()), c0080b.r().o());
            default:
                Q q10 = (Q) abstractC2606a;
                O p11 = q10.s().p();
                SecretKeySpec secretKeySpec = new SecretKeySpec(q10.r().w(), "HMAC");
                int q11 = q10.s().q();
                int ordinal = p11.ordinal();
                if (ordinal == 1) {
                    return new q(new C0065i("HMACSHA1", secretKeySpec), q11);
                }
                if (ordinal == 2) {
                    return new q(new C0065i("HMACSHA384", secretKeySpec), q11);
                }
                if (ordinal == 3) {
                    return new q(new C0065i("HMACSHA256", secretKeySpec), q11);
                }
                if (ordinal == 4) {
                    return new q(new C0065i("HMACSHA512", secretKeySpec), q11);
                }
                if (ordinal == 5) {
                    return new q(new C0065i("HMACSHA224", secretKeySpec), q11);
                }
                throw new GeneralSecurityException("unknown hash");
        }
    }
}

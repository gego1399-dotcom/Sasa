package pd;

import Ad.B;
import Ad.C0086h;
import Ad.C0101x;
import Ad.J;
import Ad.m0;
import Ad.p0;
import Ad.r;
import Ad.s0;
import Ad.u0;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import od.AbstractC4508m;
import od.InterfaceC4496a;
import sd.AbstractC4800a;
import vd.k;
import wd.AbstractC5104e;

/* renamed from: pd.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4580a {
    static {
        Class<InterfaceC4496a> cls = InterfaceC4496a.class;
        int i10 = 1;
        k[] kVarArr = {new C4583d(0, cls)};
        HashMap hashMap = new HashMap();
        k kVar = kVarArr[0];
        Class cls2 = kVar.f56805a;
        if (hashMap.containsKey(cls2)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
        }
        hashMap.put(cls2, kVar);
        Class cls3 = kVarArr[0].f56805a;
        Collections.unmodifiableMap(hashMap);
        k[] kVarArr2 = {new C4583d(2, cls)};
        HashMap hashMap2 = new HashMap();
        k kVar2 = kVarArr2[0];
        Class cls4 = kVar2.f56805a;
        if (hashMap2.containsKey(cls4)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls4.getCanonicalName());
        }
        hashMap2.put(cls4, kVar2);
        Class cls5 = kVarArr2[0].f56805a;
        Collections.unmodifiableMap(hashMap2);
        k[] kVarArr3 = {new C4583d(3, cls)};
        HashMap hashMap3 = new HashMap();
        k kVar3 = kVarArr3[0];
        Class cls6 = kVar3.f56805a;
        if (hashMap3.containsKey(cls6)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls6.getCanonicalName());
        }
        hashMap3.put(cls6, kVar3);
        Class cls7 = kVarArr3[0].f56805a;
        Collections.unmodifiableMap(hashMap3);
        k[] kVarArr4 = {new C4583d(i10, cls)};
        HashMap hashMap4 = new HashMap();
        k kVar4 = kVarArr4[0];
        Class cls8 = kVar4.f56805a;
        if (hashMap4.containsKey(cls8)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls8.getCanonicalName());
        }
        hashMap4.put(cls8, kVar4);
        Class cls9 = kVarArr4[0].f56805a;
        Collections.unmodifiableMap(hashMap4);
        k[] kVarArr5 = {new C4583d(5, cls)};
        HashMap hashMap5 = new HashMap();
        k kVar5 = kVarArr5[0];
        Class cls10 = kVar5.f56805a;
        if (hashMap5.containsKey(cls10)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls10.getCanonicalName());
        }
        hashMap5.put(cls10, kVar5);
        Class cls11 = kVarArr5[0].f56805a;
        Collections.unmodifiableMap(hashMap5);
        k[] kVarArr6 = {new C4583d(6, cls)};
        HashMap hashMap6 = new HashMap();
        k kVar6 = kVarArr6[0];
        Class cls12 = kVar6.f56805a;
        if (hashMap6.containsKey(cls12)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls12.getCanonicalName());
        }
        hashMap6.put(cls12, kVar6);
        Class cls13 = kVarArr6[0].f56805a;
        Collections.unmodifiableMap(hashMap6);
        k[] kVarArr7 = {new C4583d(4, cls)};
        HashMap hashMap7 = new HashMap();
        k kVar7 = kVarArr7[0];
        Class cls14 = kVar7.f56805a;
        if (hashMap7.containsKey(cls14)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls14.getCanonicalName());
        }
        hashMap7.put(cls14, kVar7);
        Class cls15 = kVarArr7[0].f56805a;
        Collections.unmodifiableMap(hashMap7);
        k[] kVarArr8 = {new C4583d(7, cls)};
        HashMap hashMap8 = new HashMap();
        k kVar8 = kVarArr8[0];
        Class cls16 = kVar8.f56805a;
        if (hashMap8.containsKey(cls16)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls16.getCanonicalName());
        }
        hashMap8.put(cls16, kVar8);
        Class cls17 = kVarArr8[0].f56805a;
        Collections.unmodifiableMap(hashMap8);
        int i11 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        AbstractC4508m.g(new C4582c());
        AbstractC5104e.a();
        int i10 = 0;
        Class<InterfaceC4496a> cls = InterfaceC4496a.class;
        int i11 = 1;
        AbstractC4508m.e(new f(C0086h.class, new k[]{new C4583d(i10, cls)}, i10), true);
        int i12 = 2;
        AbstractC4508m.e(new f(C0101x.class, new k[]{new C4583d(i12, cls)}, i12), true);
        if (AbstractC4800a.a()) {
            return;
        }
        AbstractC4508m.e(new f(r.class, new k[]{new C4583d(i11, cls)}, i11), true);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            int i13 = 3;
            AbstractC4508m.e(new f(B.class, new k[]{new C4583d(i13, cls)}, i13), true);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        int i14 = 4;
        AbstractC4508m.e(new f(J.class, new k[]{new C4583d(i14, cls)}, i14), true);
        int i15 = 5;
        AbstractC4508m.e(new f(m0.class, new k[]{new C4583d(i15, cls)}, i15), true);
        int i16 = 6;
        AbstractC4508m.e(new f(p0.class, new k[]{new C4583d(i16, cls)}, i16), true);
        int i17 = 7;
        AbstractC4508m.e(new f(u0.class, new k[]{new C4583d(i17, cls)}, i17), true);
    }
}

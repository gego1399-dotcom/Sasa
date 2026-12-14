package r0;

import Rj.InterfaceC0848d;
import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.Profile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import nc.C4417u;
import ug.A0;
import ug.C4947t;
import ug.S;
import wf.AbstractC5109a;
import wl.AbstractC5155i0;
import wl.C5135H;
import wl.C5136I;
import wl.C5146e;
import wl.Q;
import wl.Y;
import wl.q0;
import wl.r0;
import wl.z0;
import ya.B;

/* loaded from: classes3.dex */
public abstract class m {
    public static SecretKeySpec a(nh.i iVar) {
        String str = (String) iVar.f53071g;
        int i10 = iVar.f53066b;
        int i11 = iVar.f53067c;
        String str2 = (String) iVar.f53070f;
        String str3 = iVar.f53065a;
        String str4 = (String) iVar.f53068d;
        String str5 = (String) iVar.f53069e;
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str2) || str3.length() != str4.length() || str4.length() != str5.length() || str5.length() != i11 * 2 || i10 < 0 || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("invalid data for generating the key.");
        }
        byte[] a2 = AbstractC5109a.a(str3);
        byte[] a10 = AbstractC5109a.a(str4);
        byte[] a11 = AbstractC5109a.a(str5);
        b(a2, -4);
        byte[] d7 = d(a2, a10);
        b(d7, 6);
        return new SecretKeySpec(SecretKeyFactory.getInstance(str).generateSecret(new PBEKeySpec(AbstractC5109a.b(d(d7, a11)).toCharArray(), AbstractC5109a.a(str2), i10, i11 * 8)).getEncoded(), "AES");
    }

    public static void b(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (i10 < 0) {
                bArr[i11] = (byte) (bArr[i11] << (-i10));
            } else {
                bArr[i11] = (byte) (bArr[i11] >> i10);
            }
        }
    }

    public static byte[] c(SecretKeySpec secretKeySpec, byte[] bArr) {
        if (secretKeySpec == null) {
            throw new NullPointerException("key or cipherText must not be null.");
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 1, 17);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(copyOfRange));
        return cipher.doFinal(bArr, copyOfRange.length + 1, (bArr.length - copyOfRange.length) - 1);
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("left and right must be the same length.");
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }

    public static final int e(long[] jArr, long j10) {
        int length = jArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            long j11 = jArr[i11];
            if (j10 > j11) {
                i10 = i11 + 1;
            } else {
                if (j10 >= j11) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static void f() {
        Date date = AccessToken.f26711l;
        AccessToken y6 = Vb.c.y();
        if (y6 == null) {
            return;
        }
        if (!Vb.c.J()) {
            m();
        } else {
            P4.y.b0(new tj.c(22), y6.f26716e);
        }
    }

    public static Profile g() {
        return B.f58369d.d().f58373c;
    }

    public static final KSerializer h(InterfaceC0848d interfaceC0848d, ArrayList serializers, Function0 function0) {
        KSerializer c5146e;
        KSerializer r0Var;
        Intrinsics.d(interfaceC0848d, "<this>");
        Intrinsics.d(serializers, "serializers");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        if (Intrinsics.areEqual(interfaceC0848d, xVar.b(Collection.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(List.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(List.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(ArrayList.class))) {
            c5146e = new C5146e((KSerializer) serializers.get(0));
        } else if (Intrinsics.areEqual(interfaceC0848d, xVar.b(HashSet.class))) {
            c5146e = new C5136I((KSerializer) serializers.get(0), 0);
        } else if (Intrinsics.areEqual(interfaceC0848d, xVar.b(Set.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(Set.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(LinkedHashSet.class))) {
            c5146e = new C5136I((KSerializer) serializers.get(0), 1);
        } else if (Intrinsics.areEqual(interfaceC0848d, xVar.b(HashMap.class))) {
            c5146e = new C5135H((KSerializer) serializers.get(0), (KSerializer) serializers.get(1));
        } else if (Intrinsics.areEqual(interfaceC0848d, xVar.b(Map.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(Map.class)) || Intrinsics.areEqual(interfaceC0848d, xVar.b(LinkedHashMap.class))) {
            c5146e = new Q((KSerializer) serializers.get(0), (KSerializer) serializers.get(1));
        } else {
            if (Intrinsics.areEqual(interfaceC0848d, xVar.b(Map.Entry.class))) {
                KSerializer keySerializer = (KSerializer) serializers.get(0);
                KSerializer valueSerializer = (KSerializer) serializers.get(1);
                Intrinsics.d(keySerializer, "keySerializer");
                Intrinsics.d(valueSerializer, "valueSerializer");
                r0Var = new Y(keySerializer, valueSerializer, 0);
            } else if (Intrinsics.areEqual(interfaceC0848d, xVar.b(Pair.class))) {
                KSerializer keySerializer2 = (KSerializer) serializers.get(0);
                KSerializer valueSerializer2 = (KSerializer) serializers.get(1);
                Intrinsics.d(keySerializer2, "keySerializer");
                Intrinsics.d(valueSerializer2, "valueSerializer");
                r0Var = new Y(keySerializer2, valueSerializer2, 1);
            } else if (Intrinsics.areEqual(interfaceC0848d, xVar.b(Triple.class))) {
                KSerializer aSerializer = (KSerializer) serializers.get(0);
                KSerializer bSerializer = (KSerializer) serializers.get(1);
                KSerializer cSerializer = (KSerializer) serializers.get(2);
                Intrinsics.d(aSerializer, "aSerializer");
                Intrinsics.d(bSerializer, "bSerializer");
                Intrinsics.d(cSerializer, "cSerializer");
                c5146e = new z0(aSerializer, bSerializer, cSerializer);
            } else if (A2.k.A(interfaceC0848d).isArray()) {
                Object invoke = function0.invoke();
                Intrinsics.b(invoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                KSerializer elementSerializer = (KSerializer) serializers.get(0);
                Intrinsics.d(elementSerializer, "elementSerializer");
                r0Var = new r0((InterfaceC0848d) invoke, elementSerializer);
            } else {
                c5146e = null;
            }
            c5146e = r0Var;
        }
        if (c5146e != null) {
            return c5146e;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) serializers.toArray(new KSerializer[0]);
        return AbstractC5155i0.d(interfaceC0848d, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    public static final KSerializer i(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        KSerializer j10 = j(interfaceC0848d);
        if (j10 != null) {
            return j10;
        }
        AbstractC5155i0.i(interfaceC0848d);
        throw null;
    }

    public static final KSerializer j(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        KSerializer d7 = AbstractC5155i0.d(interfaceC0848d, new KSerializer[0]);
        return d7 == null ? (KSerializer) q0.f57241a.get(interfaceC0848d) : d7;
    }

    public static final KSerializer k(C4417u c4417u, Rj.y type) {
        Intrinsics.d(c4417u, "<this>");
        Intrinsics.d(type, "type");
        return r.j(c4417u, type, false);
    }

    public static final ArrayList l(C4417u c4417u, List typeArguments, boolean z5) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Intrinsics.d(c4417u, "<this>");
        Intrinsics.d(typeArguments, "typeArguments");
        if (!z5) {
            List list = typeArguments;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                KSerializer k10 = k(c4417u, (Rj.y) it.next());
                if (k10 == null) {
                    return null;
                }
                arrayList.add(k10);
            }
            return arrayList;
        }
        List<Rj.y> list2 = typeArguments;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        for (Rj.y type : list2) {
            Intrinsics.d(type, "type");
            KSerializer j10 = r.j(c4417u, type, true);
            if (j10 == null) {
                AbstractC5155i0.i(AbstractC5155i0.h(type));
                throw null;
            }
            arrayList2.add(j10);
        }
        return arrayList2;
    }

    public static void m() {
        B.f58369d.d().a(null, true);
    }

    public static final List n(A0 a02, List serviceUuids) {
        Intrinsics.d(a02, "<this>");
        Intrinsics.d(serviceUuids, "serviceUuids");
        ArrayList arrayList = new ArrayList();
        Iterator it = serviceUuids.iterator();
        while (it.hasNext()) {
            UUID uuid = (UUID) it.next();
            try {
                arrayList.add(new ScanFilter.Builder().setServiceUuid(new ParcelUuid(uuid)).build());
                Log.e("UniversalBlePlugin", "scanFilters: " + uuid);
            } catch (Exception e10) {
                Log.e("UniversalBlePlugin", e10.toString());
                throw S.a(ug.Q.f55582o, "Invalid serviceId: " + uuid, e10.toString());
            }
        }
        for (C4947t c4947t : a02.f55504c) {
            try {
                long j10 = c4947t.f55761a;
                byte[] bArr = c4947t.f55762b;
                if (bArr == null) {
                    bArr = new byte[0];
                }
                byte[] bArr2 = c4947t.f55763c;
                if (bArr2 == null) {
                    arrayList.add(new ScanFilter.Builder().setManufacturerData((int) j10, bArr).build());
                } else {
                    arrayList.add(new ScanFilter.Builder().setManufacturerData((int) j10, bArr, bArr2).build());
                }
            } catch (Exception e11) {
                Log.e("UniversalBlePlugin", e11.toString());
                throw S.a(ug.Q.f55573d, "Invalid manufacturerData: " + c4947t.f55761a + ' ' + c4947t.f55762b + ' ' + c4947t.f55763c, e11.toString());
            }
        }
        return CollectionsKt.G0(arrayList);
    }

    public static final boolean o(A0 a02) {
        Intrinsics.d(a02, "<this>");
        return !a02.f55503b.isEmpty();
    }
}

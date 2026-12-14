package f2;

import Vl.C1018i;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC1290y;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C1273g;
import androidx.datastore.preferences.protobuf.C1279m;
import b2.C1439b;
import b2.d0;
import e2.C3172c;
import g0.AbstractC3328c;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3259i implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C3259i f44415a = new C3259i();

    @Override // b2.d0
    public final Object a() {
        return new C3252b(true);
    }

    @Override // b2.d0
    public final Object b(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            e2.e o3 = e2.e.o(fileInputStream);
            C3252b c3252b = new C3252b(false);
            AbstractC3256f[] pairs = (AbstractC3256f[]) Arrays.copyOf(new AbstractC3256f[0], 0);
            Intrinsics.d(pairs, "pairs");
            c3252b.d();
            if (pairs.length > 0) {
                AbstractC3256f abstractC3256f = pairs[0];
                throw null;
            }
            Map m = o3.m();
            Intrinsics.c(m, "preferencesProto.preferencesMap");
            for (Map.Entry entry : m.entrySet()) {
                String name = (String) entry.getKey();
                e2.i value = (e2.i) entry.getValue();
                Intrinsics.c(name, "name");
                Intrinsics.c(value, "value");
                int C9 = value.C();
                switch (C9 == 0 ? -1 : AbstractC3258h.f44414a[AbstractC3328c.d(C9)]) {
                    case -1:
                        throw new C1439b("Value case is null.", null);
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        c3252b.g(za.f.w(name), Boolean.valueOf(value.t()));
                        break;
                    case 2:
                        c3252b.g(za.f.R(name), Float.valueOf(value.x()));
                        break;
                    case 3:
                        c3252b.g(za.f.C(name), Double.valueOf(value.w()));
                        break;
                    case 4:
                        c3252b.g(za.f.j0(name), Integer.valueOf(value.y()));
                        break;
                    case 5:
                        c3252b.g(za.f.m0(name), Long.valueOf(value.z()));
                        break;
                    case 6:
                        C3255e y02 = za.f.y0(name);
                        String A9 = value.A();
                        Intrinsics.c(A9, "value.string");
                        c3252b.g(y02, A9);
                        break;
                    case 7:
                        C3255e z02 = za.f.z0(name);
                        A n = value.B().n();
                        Intrinsics.c(n, "value.stringSet.stringsList");
                        c3252b.g(z02, CollectionsKt.K0(n));
                        break;
                    case 8:
                        C3255e c3255e = new C3255e(name);
                        C1273g u = value.u();
                        int size = u.size();
                        if (size == 0) {
                            bArr = B.f21201b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            u.s(size, bArr2);
                            bArr = bArr2;
                        }
                        Intrinsics.c(bArr, "value.bytes.toByteArray()");
                        c3252b.g(c3255e, bArr);
                        break;
                    case 9:
                        throw new C1439b("Value not set.", null);
                }
            }
            return new C3252b(y.A(c3252b.a()), true);
        } catch (C e10) {
            throw new C1439b("Unable to parse preferences proto.", e10);
        }
    }

    @Override // b2.d0
    public final Unit c(Object obj, C1018i c1018i) {
        AbstractC1290y a2;
        Map a10 = ((AbstractC3257g) obj).a();
        C3172c n = e2.e.n();
        for (Map.Entry entry : a10.entrySet()) {
            C3255e c3255e = (C3255e) entry.getKey();
            Object value = entry.getValue();
            String str = c3255e.f44413a;
            if (value instanceof Boolean) {
                e2.h D10 = e2.i.D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                D10.c();
                e2.i.q((e2.i) D10.f21338b, booleanValue);
                a2 = D10.a();
            } else if (value instanceof Float) {
                e2.h D11 = e2.i.D();
                float floatValue = ((Number) value).floatValue();
                D11.c();
                e2.i.r((e2.i) D11.f21338b, floatValue);
                a2 = D11.a();
            } else if (value instanceof Double) {
                e2.h D12 = e2.i.D();
                double doubleValue = ((Number) value).doubleValue();
                D12.c();
                e2.i.o((e2.i) D12.f21338b, doubleValue);
                a2 = D12.a();
            } else if (value instanceof Integer) {
                e2.h D13 = e2.i.D();
                int intValue = ((Number) value).intValue();
                D13.c();
                e2.i.s((e2.i) D13.f21338b, intValue);
                a2 = D13.a();
            } else if (value instanceof Long) {
                e2.h D14 = e2.i.D();
                long longValue = ((Number) value).longValue();
                D14.c();
                e2.i.l((e2.i) D14.f21338b, longValue);
                a2 = D14.a();
            } else if (value instanceof String) {
                e2.h D15 = e2.i.D();
                D15.c();
                e2.i.m((e2.i) D15.f21338b, (String) value);
                a2 = D15.a();
            } else if (value instanceof Set) {
                e2.h D16 = e2.i.D();
                e2.f o3 = e2.g.o();
                o3.c();
                e2.g.l((e2.g) o3.f21338b, (Set) value);
                D16.c();
                e2.i.n((e2.i) D16.f21338b, (e2.g) o3.a());
                a2 = D16.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                e2.h D17 = e2.i.D();
                byte[] bArr = (byte[]) value;
                C1273g r5 = C1273g.r(0, bArr.length, bArr);
                D17.c();
                e2.i.p((e2.i) D17.f21338b, r5);
                a2 = D17.a();
            }
            n.getClass();
            str.getClass();
            n.c();
            e2.e.l((e2.e) n.f21338b).put(str, (e2.i) a2);
        }
        e2.e eVar = (e2.e) n.a();
        int a11 = eVar.a(null);
        Logger logger = C1279m.f21299h;
        if (a11 > 4096) {
            a11 = 4096;
        }
        C1279m c1279m = new C1279m(c1018i, a11);
        eVar.b(c1279m);
        if (c1279m.f21304f > 0) {
            c1279m.h1();
        }
        return Unit.INSTANCE;
    }
}

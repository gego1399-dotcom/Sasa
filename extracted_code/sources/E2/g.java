package e2;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC1268b;
import androidx.datastore.preferences.protobuf.AbstractC1288w;
import androidx.datastore.preferences.protobuf.AbstractC1290y;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C1273g;
import androidx.datastore.preferences.protobuf.C1289x;
import androidx.datastore.preferences.protobuf.E;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.Y;
import androidx.datastore.preferences.protobuf.Z;
import g0.AbstractC3328c;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class g extends AbstractC1290y {
    private static final g DEFAULT_INSTANCE;
    private static volatile V PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private A strings_ = Y.f21246d;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC1290y.j(g.class, gVar);
    }

    public static void l(g gVar, Iterable iterable) {
        A a2 = gVar.strings_;
        if (!((AbstractC1268b) a2).f21253a) {
            int size = a2.size();
            gVar.strings_ = ((Y) a2).r(size == 0 ? 10 : size * 2);
        }
        List list = gVar.strings_;
        Charset charset = B.f21200a;
        if (iterable instanceof E) {
            List e10 = ((E) iterable).e();
            if (list != null) {
                throw new ClassCastException();
            }
            list.size();
            Iterator it = e10.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof C1273g) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                C1273g.r(0, bArr.length, bArr);
                throw null;
            }
            return;
        }
        if (iterable instanceof W) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size2 = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                    list.remove(size3);
                }
                throw new NullPointerException(str);
            }
            list.add(obj);
        }
    }

    public static g m() {
        return DEFAULT_INSTANCE;
    }

    public static f o() {
        return (f) ((AbstractC1288w) DEFAULT_INSTANCE.c(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1290y
    public final Object c(int i10) {
        V v10;
        switch (AbstractC3328c.d(i10)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new Z(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new g();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                V v11 = PARSER;
                if (v11 != null) {
                    return v11;
                }
                synchronized (g.class) {
                    try {
                        v10 = PARSER;
                        if (v10 == null) {
                            v10 = new C1289x();
                            PARSER = v10;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return v10;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final A n() {
        return this.strings_;
    }
}

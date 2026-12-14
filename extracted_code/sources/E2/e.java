package e2;

import androidx.datastore.preferences.protobuf.AbstractC1288w;
import androidx.datastore.preferences.protobuf.AbstractC1290y;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C1276j;
import androidx.datastore.preferences.protobuf.C1277k;
import androidx.datastore.preferences.protobuf.C1282p;
import androidx.datastore.preferences.protobuf.C1289x;
import androidx.datastore.preferences.protobuf.L;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.Z;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.e0;
import g0.AbstractC3328c;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class e extends AbstractC1290y {
    private static final e DEFAULT_INSTANCE;
    private static volatile V PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private L preferences_ = L.f21220b;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC1290y.j(e.class, eVar);
    }

    public static L l(e eVar) {
        L l10 = eVar.preferences_;
        if (!l10.f21221a) {
            eVar.preferences_ = l10.b();
        }
        return eVar.preferences_;
    }

    public static C3172c n() {
        return (C3172c) ((AbstractC1288w) DEFAULT_INSTANCE.c(5));
    }

    public static e o(FileInputStream fileInputStream) {
        e eVar = DEFAULT_INSTANCE;
        C1276j c1276j = new C1276j(fileInputStream);
        C1282p a2 = C1282p.a();
        AbstractC1290y i10 = eVar.i();
        try {
            X x10 = X.f21243c;
            x10.getClass();
            a0 a10 = x10.a(i10.getClass());
            C1277k c1277k = (C1277k) c1276j.f1953b;
            if (c1277k == null) {
                c1277k = new C1277k(c1276j);
            }
            a10.f(i10, c1277k, a2);
            a10.a(i10);
            if (AbstractC1290y.f(i10, true)) {
                return (e) i10;
            }
            throw new C(new e0().getMessage());
        } catch (C e10) {
            if (e10.f21202a) {
                throw new C(e10.getMessage(), e10);
            }
            throw e10;
        } catch (e0 e11) {
            throw new C(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof C) {
                throw ((C) e12.getCause());
            }
            throw new C(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C) {
                throw ((C) e13.getCause());
            }
            throw e13;
        }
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
                return new Z(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC3173d.f43911a});
            case 3:
                return new e();
            case 4:
                return new C3172c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                V v11 = PARSER;
                if (v11 != null) {
                    return v11;
                }
                synchronized (e.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}

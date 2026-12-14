package Bd;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import sd.AbstractC4800a;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f1965b = Logger.getLogger(l.class.getName());

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f1966c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f1967d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f1968e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f1969f;

    /* renamed from: a, reason: collision with root package name */
    public final m f1970a;

    static {
        if (AbstractC4800a.a()) {
            f1966c = b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt");
            f1967d = false;
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            f1966c = b("GmsCore_OpenSSL", "AndroidOpenSSL");
            f1967d = true;
        } else {
            f1966c = new ArrayList();
            f1967d = true;
        }
        int i10 = 1;
        f1968e = new l(new io.sentry.hints.j(i10));
        f1969f = new l(new io.sentry.util.g(i10));
    }

    public l(m mVar) {
        this.f1970a = mVar;
    }

    public static ArrayList b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            } else {
                f1965b.info("Provider " + str + " not available");
            }
        }
        return arrayList;
    }

    public final Object a(String str) {
        Iterator it = f1966c.iterator();
        Exception exc = null;
        while (true) {
            boolean hasNext = it.hasNext();
            m mVar = this.f1970a;
            if (!hasNext) {
                if (f1967d) {
                    return mVar.c(str, null);
                }
                throw new GeneralSecurityException("No good Provider found.", exc);
            }
            try {
                return mVar.c(str, (Provider) it.next());
            } catch (Exception e10) {
                if (exc == null) {
                    exc = e10;
                }
            }
        }
    }
}

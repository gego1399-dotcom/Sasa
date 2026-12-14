package od;

import Rh.C;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import ud.C4921a;

/* renamed from: od.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4503h {

    /* renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f53463a = new CopyOnWriteArrayList();

    public static C4921a a(String str) {
        boolean startsWith;
        Iterator it = f53463a.iterator();
        while (it.hasNext()) {
            C4921a c4921a = (C4921a) it.next();
            synchronized (c4921a) {
                startsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (startsWith) {
                return c4921a;
            }
        }
        throw new GeneralSecurityException(C.p("No KMS client does support: ", str));
    }
}

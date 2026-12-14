package z2;

import java.util.HashSet;

/* renamed from: z2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5399z {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f58977a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static String f58978b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (AbstractC5399z.class) {
            if (f58977a.add(str)) {
                f58978b += ", " + str;
            }
        }
    }
}

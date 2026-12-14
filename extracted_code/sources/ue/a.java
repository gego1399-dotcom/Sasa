package Ue;

import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public final class a implements Re.b {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f16230a = Logger.getLogger(a.class.getName());

    public final InputStream a(String str) {
        InputStream resourceAsStream = a.class.getResourceAsStream(str);
        if (resourceAsStream == null) {
            f16230a.log(Level.WARNING, "File " + str + " not found");
        }
        return resourceAsStream;
    }
}

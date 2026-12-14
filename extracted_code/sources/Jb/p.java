package jb;

import A.B;
import Em.X;
import android.content.Context;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static volatile j f50013e;

    /* renamed from: a, reason: collision with root package name */
    public final tb.a f50014a;

    /* renamed from: b, reason: collision with root package name */
    public final tb.a f50015b;

    /* renamed from: c, reason: collision with root package name */
    public final pb.b f50016c;

    /* renamed from: d, reason: collision with root package name */
    public final Wd.d f50017d;

    public p(tb.a aVar, tb.a aVar2, pb.b bVar, Wd.d dVar, X x10) {
        this.f50014a = aVar;
        this.f50015b = aVar2;
        this.f50016c = bVar;
        this.f50017d = dVar;
        ((Executor) x10.f4418b).execute(new A2.a(21, x10));
    }

    public static p a() {
        j jVar = f50013e;
        if (jVar != null) {
            return (p) jVar.f50005f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f50013e == null) {
            synchronized (p.class) {
                try {
                    if (f50013e == null) {
                        Eg.b bVar = new Eg.b();
                        context.getClass();
                        bVar.f4282a = context;
                        f50013e = bVar.d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final o c(k kVar) {
        byte[] bytes;
        Set unmodifiableSet = kVar != null ? Collections.unmodifiableSet(hb.a.f46199d) : Collections.singleton(new gb.c("proto"));
        Bd.o a2 = i.a();
        kVar.getClass();
        a2.f1973b = "cct";
        hb.a aVar = (hb.a) kVar;
        String str = aVar.f46202a;
        String str2 = aVar.f46203b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = B.B("1$", str, "\\", str2).getBytes(Charset.forName(Constants.ENCODING));
        }
        a2.f1974c = bytes;
        return new o(unmodifiableSet, a2.y(), this);
    }
}

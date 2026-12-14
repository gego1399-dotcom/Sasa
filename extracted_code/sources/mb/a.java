package mb;

import com.google.firebase.messaging.C2637g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jb.n;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f51750e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final g f51751a;

    /* renamed from: b, reason: collision with root package name */
    public final List f51752b;

    /* renamed from: c, reason: collision with root package name */
    public final b f51753c;

    /* renamed from: d, reason: collision with root package name */
    public final String f51754d;

    static {
        Collections.unmodifiableList(new ArrayList());
    }

    public a(g gVar, List list, b bVar, String str) {
        this.f51751a = gVar;
        this.f51752b = list;
        this.f51753c = bVar;
        this.f51754d = str;
    }

    public final byte[] a() {
        C2637g c2637g = n.f50009a;
        c2637g.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c2637g.g(byteArrayOutputStream, this);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}

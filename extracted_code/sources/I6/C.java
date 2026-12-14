package I6;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class C implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f7513b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", RemoteMessageConst.Notification.CONTENT, "android.resource")));

    /* renamed from: a, reason: collision with root package name */
    public final Object f7514a;

    public C(B b7) {
        this.f7514a = b7;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        com.bumptech.glide.load.data.e aVar;
        Uri uri = (Uri) obj;
        X6.b bVar = new X6.b(uri);
        B b7 = (B) this.f7514a;
        switch (b7.f7511a) {
            case 0:
                aVar = new com.bumptech.glide.load.data.a(b7.f7512b, uri, 0);
                break;
            case 1:
                aVar = new com.bumptech.glide.load.data.a(b7.f7512b, uri, 1);
                break;
            default:
                aVar = new com.bumptech.glide.load.data.m(1, uri, b7.f7512b);
                break;
        }
        return new p(bVar, aVar);
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        return f7513b.contains(((Uri) obj).getScheme());
    }
}

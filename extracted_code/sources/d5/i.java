package d5;

import Vl.A;
import Vl.p;
import android.webkit.MimeTypeMap;
import b5.C1473i;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;

/* loaded from: classes3.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    public final File f41828a;

    public i(File file) {
        this.f41828a = file;
    }

    @Override // d5.h
    public final Object a(Continuation continuation) {
        String str = A.f17101b;
        File file = this.f41828a;
        return new n(new C1473i(V2.f.l(file), p.f17179a, null, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilesKt.a0(file)), 3);
    }
}

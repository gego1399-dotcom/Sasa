package I6;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* loaded from: classes3.dex */
public final class y implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7575a;

    /* renamed from: b, reason: collision with root package name */
    public final q f7576b;

    public /* synthetic */ y(q qVar, int i10) {
        this.f7575a = i10;
        this.f7576b = qVar;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        Uri fromFile;
        switch (this.f7575a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    fromFile = null;
                } else if (str.charAt(0) == '/') {
                    fromFile = Uri.fromFile(new File(str));
                } else {
                    Uri parse = Uri.parse(str);
                    fromFile = parse.getScheme() == null ? Uri.fromFile(new File(str)) : parse;
                }
                if (fromFile == null) {
                    return null;
                }
                q qVar = this.f7576b;
                if (qVar.b(fromFile)) {
                    return qVar.a(fromFile, i10, i11, iVar);
                }
                return null;
            default:
                return this.f7576b.a(new g((URL) obj), i10, i11, iVar);
        }
    }

    @Override // I6.q
    public final /* bridge */ /* synthetic */ boolean b(Object obj) {
        switch (this.f7575a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }
}

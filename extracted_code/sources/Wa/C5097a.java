package wa;

import Kj.n;
import android.util.Log;

/* renamed from: wa.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C5097a implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56980a;

    public /* synthetic */ C5097a(int i10) {
        this.f56980a = i10;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int w6;
        String str = (String) obj;
        String str2 = (String) obj2;
        Throwable th2 = (Throwable) obj3;
        switch (this.f56980a) {
            case 0:
                w6 = Log.w(str, str2, th2);
                break;
            case 1:
                w6 = Log.i(str, str2, th2);
                break;
            default:
                w6 = Log.e(str, str2, th2);
                break;
        }
        return Integer.valueOf(w6);
    }
}

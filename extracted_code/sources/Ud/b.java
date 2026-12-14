package Ud;

import io.sentry.AbstractC3877p;
import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16221b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f16220a = i10;
        this.f16221b = obj;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f16220a) {
            case 0:
                return str.startsWith((String) this.f16221b);
            default:
                return ((AbstractC3877p) this.f16221b).a(str);
        }
    }
}

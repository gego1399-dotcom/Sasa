package Za;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes3.dex */
public final class b implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19231a;

    public b(String str) {
        this.f19231a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.f19231a);
    }
}
